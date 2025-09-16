package com.samuelmassaranamadalena.livrosfirebase.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.samuelmassaranamadalena.livrosfirebase.datasource.DataSource
import kotlinx.coroutines.launch
import kotlinx.coroutines.selects.select

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun salvarLivros(navController: NavController){
    var scope = rememberCoroutineScope()

    var DrawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    ModalNavigationDrawer(
        drawerState = DrawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text("Menu", modifier = Modifier.fillMaxWidth().padding(start = 20.dp, top = 10.dp, bottom = 5.dp), fontSize = 24.sp)
                HorizontalDivider()
                NavigationDrawerItem(
                    label = {Text("Cadastro", modifier = Modifier.fillMaxWidth().padding(start = 20.dp, top = 10.dp, bottom = 5.dp), fontSize = 20.sp)},
                    selected = false,
                    onClick ={navController.navigate("cadastro")}
                )
                NavigationDrawerItem(
                    label = { Text("Lista", modifier = Modifier.fillMaxWidth().padding(start = 20.dp, top = 10.dp, bottom = 5.dp), fontSize = 20.sp)},
                    selected = false,
                    onClick = {navController.navigate("lista")}
                )
            }
        }
    ) {
        var titulo by remember { mutableStateOf("") }
        var autor by remember { mutableStateOf("") }
        var genero by remember { mutableStateOf("")}
        var mensagem by remember { mutableStateOf("") }

        val dataSource = DataSource()

        Scaffold (
            topBar = {TopAppBar(
                title = { Text("Cadastrar Livros")},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF111184),
                    titleContentColor = Color.White
                ),
                navigationIcon = {
                    IconButton(
                        onClick ={
                            scope.launch {
                                DrawerState.apply {
                                    if(isClosed) open() else close()
                                }
                            }
                        }
                    ){ Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color.Black, modifier = Modifier.size(30.dp))}
                }
            )}
        ) { innerpadding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(innerpadding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                OutlinedTextField(
                    value = titulo,
                    onValueChange = { novoLivro ->
                        titulo = novoLivro
                    },
                    label = {Text("Digite o nome do Livro")}
                )
                OutlinedTextField(
                    value = autor,
                    onValueChange = { novoautor ->
                        autor = novoautor
                    },
                    label = {Text("Digite o autor do Livro")}
                )
                OutlinedTextField(
                    value = genero,
                    onValueChange = { novogenero ->
                        genero = novogenero
                    },
                    label = {Text("Digite o genero do Livro")}
                )
                Button(onClick = {
                    if(titulo.isNotBlank() && autor.isNotBlank() && genero.isNotBlank()){
                        dataSource.SalvarLivros(
                            titulo,
                            autor,
                            genero,
                            onSuccess = { "Livro Cadastrada" },
                            onFailure = { "Erro ao cadastrar o Livro" },
                        )
                        titulo = ""
                        autor = ""
                        genero = ""
                    }
                }) { Text("Cadastrar Livro") }
                Spacer(modifier = Modifier.size(30.dp))
                Text(text = mensagem)
            }
        }
    }
}