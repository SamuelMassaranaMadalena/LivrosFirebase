package com.samuelmassaranamadalena.livrosfirebase.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.samuelmassaranamadalena.livrosfirebase.datasource.Athentication
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun detalharLivros(navController: NavController, titulo:String?, autor:String?, genero:String?){
    var drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    var scope = rememberCoroutineScope()
    
    val auth = Athentication()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text("Menu", modifier = Modifier.fillMaxWidth().padding(start = 20.dp, top = 10.dp, bottom = 5.dp), fontSize = 24.sp, fontWeight = FontWeight.Bold)
                HorizontalDivider()
                NavigationDrawerItem(
                    label = { Text("Cadastrar Livros", modifier = Modifier.fillMaxWidth().padding(start = 20.dp, top = 10.dp, bottom = 5.dp), fontSize = 20.sp) },
                    selected = false,
                    icon = { Icon(Icons.Default.AddCircle, contentDescription = "", tint = Color.Gray)} ,
                    onClick ={navController.navigate("cadastroL")}
                )
                NavigationDrawerItem(
                    label = { Text("Lista", modifier = Modifier.fillMaxWidth().padding(start = 20.dp, top = 10.dp, bottom = 5.dp), fontSize = 20.sp) },
                    selected = false,
                    icon = { Icon(Icons.Default.Search, contentDescription = "", tint = Color.Gray)} ,
                    onClick = {navController.navigate("lista")}
                )
                HorizontalDivider()
                Text("Usuário",  modifier = Modifier.fillMaxWidth().padding(start = 20.dp, top = 10.dp, bottom = 5.dp), fontSize = 24.sp,fontWeight = FontWeight.Bold)
                NavigationDrawerItem(
                    label = { Text(auth.user?.email.toString(), fontSize = 18.sp) },
                    selected = false,
                    icon = { Icon(Icons.Default.AccountCircle, contentDescription = "", tint = Color.Gray)} ,
                    onClick = { }
                )
                NavigationDrawerItem(
                    label = { Text( "Logout", color = Color.Red) },
                    selected = false,
                    icon = { Icon(Icons.Default.Close, contentDescription = "", tint = Color.Red)} ,
                    onClick = {
                        auth.logout()
                        navController.navigate("Login")
                    }
                )
            }
        }
    ){
        Scaffold (modifier = Modifier.fillMaxSize(),
            topBar ={
                TopAppBar(
                    title = { Text("Detalhes do Livro", color = Color(0xFFFDFDFD))},
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0XFF4191E1),
                        titleContentColor = Color.White
                    ),
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    drawerState.apply {
                                        if(isClosed) open() else close()
                                    }
                                }
                            }
                        ){
                            Icon(
                                Icons.Default.Menu,
                                tint = Color.Gray,
                                contentDescription = "Menu"
                            )
                        }
                    }
                )
            }
        ){ innerpadding ->
            Column(modifier = Modifier.fillMaxSize().padding(innerpadding)) {
                Row(modifier = Modifier.fillMaxWidth()) {
                    Text(text = "Titulo", modifier = Modifier.padding(start = 35.dp, end = 10.dp, top = 10.dp, bottom = 5.dp), fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Text(text = "$titulo", modifier = Modifier.padding(start = 35.dp, end = 10.dp, top = 10.dp, bottom = 5.dp), fontWeight = FontWeight.Bold)
                }
                Row(modifier = Modifier.fillMaxWidth()) {
                    Text(text = "Autor" ,modifier = Modifier.padding(start = 35.dp, end = 10.dp, top = 10.dp, bottom = 5.dp), fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Text(text = "$autor" ,modifier = Modifier.padding(start = 35.dp, end = 10.dp, top = 10.dp, bottom = 5.dp), fontWeight = FontWeight.Bold)
                }
                Row(modifier = Modifier.fillMaxWidth()) {
                    Text(text = "Genero" ,modifier = Modifier.padding(start = 35.dp, end = 10.dp, top = 10.dp, bottom = 5.dp), fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Text(text = "$genero" ,modifier = Modifier.padding(start = 35.dp, end = 10.dp, top = 10.dp, bottom = 5.dp), fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}