package com.samuelmassaranamadalena.livrosfirebase.view
import androidx.compose.foundation.background

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.DrawerState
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.samuelmassaranamadalena.livrosfirebase.datasource.DataSource
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun listarLivros(navController: NavController){
    val dataSource = DataSource()
    var listaLivros by remember { mutableStateOf(listOf<Map<String, Any>>()) }
    var mensagem by remember { mutableStateOf("") }

    var scope = rememberCoroutineScope()

    //Carregar lista ao abrir a tela
    LaunchedEffect(Unit) {
        dataSource.ListarLivros(
            onResult = { livros -> listaLivros = livros },
            onFailure = { e -> mensagem = "Erro: ${e.message}" }
        )
    }
    var drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text("Menu", modifier = Modifier.fillMaxWidth().padding(start = 20.dp, top = 10.dp, bottom = 5.dp), fontSize = 24.sp)
                HorizontalDivider()
                NavigationDrawerItem(
                    label = { Text("Cadastro", modifier = Modifier.fillMaxWidth().padding(start = 20.dp, top = 10.dp, bottom = 5.dp), fontSize = 20.sp)},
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
    ){
        Scaffold (modifier = Modifier.fillMaxSize(),
            topBar ={
                TopAppBar(
                    title = { Text("Listagem de Livros")},
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFF3C3CE8),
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
        ){ innerPadding ->
            Column (modifier = Modifier.fillMaxSize().padding(innerPadding)){
                LazyColumn (modifier = Modifier.fillMaxSize()){
                    items(listaLivros) { livro ->
                        val l = livro["nome do livro"] as? String ?: "Não tem nome"
                        val a = livro["autor"] as? String ?: "Não tem autor"
                        val g = livro["genero"] as? String ?: "Não tem genero"
                        var escolhas: String

                        Column (modifier = Modifier.clickable {
                            navController.navigate("detalhes/$l/$a/$g")
                        }){
                            Row(
                                modifier = Modifier.padding(
                                    start = 20.dp,
                                    top = 5.dp,
                                    end = 7.dp
                                )
                            ) {
                                Text("$l", fontWeight = FontWeight.Bold)
                                Icon(Icons.Default.Delete,
                                    tint = Color.Red,
                                    contentDescription = "Deletar",
                                    modifier = Modifier.clickable {
                                        dataSource.deletarLivros(l)
                                            .toString(); navController.navigate("lista")
                                    })
                            }
                            Row(
                                modifier = Modifier.padding(
                                    start = 35.dp,
                                    top = 0.dp,
                                    end = 10.dp,
                                    bottom = 10.dp
                                )
                            ) { Text("$a") }
                            Row(modifier = Modifier.padding(start = 35.dp,top = 0.dp,end = 10.dp,bottom = 10.dp)) {
                                Text("$g")
                            }
                            HorizontalDivider()
                        }
                    }
                }
                Text(text = mensagem, modifier = Modifier.padding(8.dp))
            }
        }
    }
}