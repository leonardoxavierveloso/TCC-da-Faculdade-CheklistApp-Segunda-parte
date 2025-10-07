package com.example.loginfix

import android.R
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


private val ListaComprasActivity.btnSair: Any
    get() {
        TODO()
    }
private val ListaComprasActivity.btnAdicionar: Any
    get() {
        TODO()
    }
private var Any.text: String
    get() {
        TODO()
    }
    set(value) {}
private val ListaComprasActivity.txtUsuario: Any
    get() {
        TODO()
    }

class ListaComprasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)



        val nomeUsuario = intent.getStringExtra("NOME_USUARIO") ?: "Usuário"
        txtUsuario.text = "Olá, $nomeUsuario"

        btnAdicionar.setOnClickListener {
            Toast.makeText(this, "Adicionar nova lista", Toast.LENGTH_SHORT).show()
        }

        btnSair.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}

private fun Any.setOnClickListener(function: () -> Unit) {
    TODO("Not yet implemented")
}
