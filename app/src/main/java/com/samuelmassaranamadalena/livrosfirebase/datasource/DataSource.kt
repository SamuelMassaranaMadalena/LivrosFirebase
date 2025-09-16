package com.samuelmassaranamadalena.livrosfirebase.datasource

import com.google.firebase.firestore.FirebaseFirestore

class DataSource {
    private val db = FirebaseFirestore.getInstance()

    fun SalvarLivros(titulo: String,nome: String, genero: String,onSuccess : ()->Unit, onFailure : (Any)->Unit){
        val livroMap = hashMapOf(
            "nome do livro" to titulo,
            "autor" to nome,
            "genero" to genero
        )

        db.collection("Livro")
            .document(titulo)
            .set(livroMap)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                erro -> onFailure(erro)
            }
    }

    fun  ListarLivros(onResult: (List<Map<String, Any>>) -> Unit, onFailure: (Exception) -> Unit){
        db.collection("Livro")
            .get()
            .addOnSuccessListener { result ->
                val lista = result.mapNotNull { it.data }
                onResult(lista)
            }
            .addOnFailureListener{e->
                onFailure(e)
            }
    }

    fun deletarLivros (livro: String){
        db.collection("Livro").document(livro).delete()
    }
}