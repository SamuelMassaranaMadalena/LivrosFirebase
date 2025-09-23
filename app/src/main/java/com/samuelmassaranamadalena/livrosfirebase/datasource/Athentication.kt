package com.samuelmassaranamadalena.livrosfirebase.datasource

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

class Athentication {
    private val auth = Firebase.auth
    public val user = auth.currentUser

    public fun login(email:String,  senha: String, onResult: (String) -> Unit){
        auth.signInWithEmailAndPassword(email,senha)
            .addOnCompleteListener { livro ->
                if(livro.isSuccessful){
                    Log.d("Auth", "Login sucesso")
                    onResult("ok")
                }else{
                    Log.d("Auth", "Login error")
                    onResult(livro.exception.toString())
                    Log.d("Auth", livro.exception?.message.toString())
                }
            }
    }

    public fun cadastro(email: String, senha: String, onResult: (String) -> Unit){
        auth.createUserWithEmailAndPassword(email,senha)
            .addOnCompleteListener { livro ->
                if(livro.isSuccessful){
                    Log.d("Auth", "cadastro feito")
                    onResult("ok")
                }else{
                    Log.d("Auth", "cadastro error")
                    onResult(livro.exception.toString())
                    Log.d("Auth", livro.exception?.message.toString())
                }
            }
    }

    public fun verificaLogin(): Boolean{
        if (auth.currentUser != null){
            return true
        }else{
            return false
        }
    }

    public fun logout(){
        auth.signOut()
    }
}