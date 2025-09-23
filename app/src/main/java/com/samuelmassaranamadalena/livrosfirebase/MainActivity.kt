package com.samuelmassaranamadalena.livrosfirebase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.samuelmassaranamadalena.livrosfirebase.ui.theme.LivrosFirebaseTheme
import com.samuelmassaranamadalena.livrosfirebase.view.cadastroU
import com.samuelmassaranamadalena.livrosfirebase.view.detalharLivros
import com.samuelmassaranamadalena.livrosfirebase.view.salvarLivros
import com.samuelmassaranamadalena.livrosfirebase.view.listarLivros
import com.samuelmassaranamadalena.livrosfirebase.view.loginU

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LivrosFirebaseTheme {
                var navController = rememberNavController()

                NavHost(navController, startDestination = "login"){
                    composable(route = "login"){
                        loginU(navController)
                    }

                    composable(route = "cadastroU"){
                        cadastroU(navController)
                    }

                    composable(route = "cadastroL"){
                        salvarLivros(navController)
                    }
                    composable(route = "lista"){
                        listarLivros(navController)
                    }
                    composable(route = "detalhes/{Titulo}/{Autor}/{Genero}"){valores ->
                        val titulo = valores.arguments?.getString("Titulo")
                        val autor = valores.arguments?.getString("Autor")
                        val genero = valores.arguments?.getString("Genero")
                        detalharLivros(navController, titulo, autor, genero)
                    }
                }
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//
//                }
            }
        }
    }
}
