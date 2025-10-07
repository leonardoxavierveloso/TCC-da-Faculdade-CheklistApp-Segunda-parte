package com.example.loginfix

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.loginfix.id


private val Any.loginButton: Int
    get() {
        TODO()
    }
private val Any.passwordEditText: Int
    get() {
        TODO()
    }
private val Any.emailEditText: Int
    get() {
        TODO()
    }
private val R.Companion.Companion.id: Any
    get() {
        TODO()
    }

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        val emailEditText = findViewById<EditText>(R.id.emailEditText)
        val passwordEditText = findViewById<EditText>(R.id.passwordEditText)
        val loginButton = findViewById<Button>(R.id.loginButton)

        loginButton.setOnClickListener {
            val email = emailEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()

            if (validateLoginInput(email, password)) {
                performLogin(email, password)
            }
        }
    }

    private fun validateLoginInput(email: String, password: String): Boolean {
        if (email.isEmpty()) {
            showToast("Por favor, insira seu email")
            return false
        }
        if (password.isEmpty()) {
            showToast("Por favor, insira sua senha")
            return false
        }
        return true
    }

    private fun performLogin(email: String, password: String) {
        showToast("✅ Login realizado com sucesso!")

        val intent = Intent(this, ListaComprasActivity::class.java)
        intent.putExtra("NOME_USUARIO", "Leonardo")
        startActivity(intent)
        finish()
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}

class R(activityMain: Any) {
    companion object {
        val layout: Any
            get() {
                TODO()
            }

        annotation class Companion
    }

}
