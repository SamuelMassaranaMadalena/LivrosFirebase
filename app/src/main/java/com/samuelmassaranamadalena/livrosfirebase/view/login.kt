package com.samuelmassaranamadalena.livrosfirebase.view

import android.graphics.Color.WHITE
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Button
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.samuelmassaranamadalena.livrosfirebase.datasource.Athentication
import com.samuelmassaranamadalena.livrosfirebase.ui.theme.Purple40
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun loginU(navController: NavController){
    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var mensagem by remember { mutableStateOf("") }

    var auth = Athentication()
    if (auth.verificaLogin()){
        navController.navigate("lista")
    }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text("Menu",  modifier = Modifier.padding(16.dp), fontWeight = FontWeight.Bold)
                NavigationDrawerItem(
                    label = { Text(text = "Login do Usuário") },
                    selected = false,
                    onClick = { navController.navigate("login") }
                )
                NavigationDrawerItem(
                    label = { Text(text = "Cadastro do Usuário") },
                    selected = false,
                    onClick = { navController.navigate("cadastroU")}
                )
            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text("Login do Usuário", color = Color.White, fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    drawerState.apply {
                                        if (isClosed) open() else close()
                                    }
                                }
                            },
                        ) {
                            Icon(Icons.Default.Menu, contentDescription = "Icone do Menu", tint = Color.White, modifier = Modifier.size(36.dp))
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Purple40,
                    )
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier.padding(innerPadding).fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                OutlinedTextField(
                    value = email,
                    onValueChange = { novoEmail ->
                        email = novoEmail
                    },
                    label = {
                        Text("Digite seu email.")
                    }
                )
                OutlinedTextField(
                    value = senha,
                    onValueChange = { novaSenha ->
                        senha = novaSenha
                    },
                    label = {
                        Text("Digite sua senha.")
                    }
                )
                Text(mensagem, modifier = Modifier.padding(5.dp), color = Color.Red)
                Button(
                    onClick = {
                        if(email.isNotBlank() and senha.isNotBlank()) {
                            auth.login(email, senha){ resultado ->
                                if (resultado == "ok") {
                                    navController.navigate("lista")
                                } else {
                                    mensagem = resultado
                                }
                            }
                        }else{
                            mensagem = "Email ou Senha não informado"
                        }
                    }
                ) {
                    Text("Login")
                }
                Spacer(modifier = Modifier.size(10.dp))
                Text("Cadastre-se aqui!",
                    modifier = Modifier.clickable {
                        navController.navigate("cadastroU")
                    },
                    color = Color.DarkGray,
                    textDecoration = TextDecoration.Underline
                )
            }
        }
    }
}