package com.example.meuapp // substitua pelo seu package name

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class AdicionarItemActivity : AppCompatActivity() {

    private lateinit var etNomeItem: TextInputEditText
    private lateinit var etTipoQuantidade: TextInputEditText
    private lateinit var etQuantidade: TextInputEditText
    private lateinit var btnAdicionar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_adicionar_item)

        // Inicializar os componentes
        initViews()

        // Configurar o clique do botão
        setupButton()
    }

    private fun initViews() {
        etNomeItem = findViewById(R.id.etNomeItem)
        etTipoQuantidade = findViewById(R.id.etTipoQuantidade)
        etQuantidade = findViewById(R.id.etQuantidade)
        btnAdicionar = findViewById(R.id.btnAdicionar)
    }

    private fun setupButton() {
        btnAdicionar.setOnClickListener {
            adicionarProduto()
        }
    }

    private fun adicionarProduto() {
        val nome = etNomeItem.text.toString().trim()
        val tipoQuantidade = etTipoQuantidade.text.toString().trim()
        val quantidade = etQuantidade.text.toString().trim()

        // Validar os campos
        if (nome.isEmpty() || tipoQuantidade.isEmpty() || quantidade.isEmpty()) {
            Toast.makeText(this, "Por favor, preencha todos os campos", Toast.LENGTH_SHORT).show()
            return
        }

        // Aqui você pode processar os dados
        // Por exemplo: salvar no banco de dados, enviar para API, etc.

        val mensagem = "Produto adicionado:\n" +
                "Nome: $nome\n" +
                "Tipo: $tipoQuantidade\n" +
                "Quantidade: $quantidade"

        Toast.makeText(this, mensagem, Toast.LENGTH_LONG).show()

        // Limpar os campos após adicionar
        limparCampos()
    }

    private fun limparCampos() {
        etNomeItem.text?.clear()
        etTipoQuantidade.text?.clear()
        etQuantidade.text?.clear()
        etNomeItem.requestFocus() // Volta o foco para o primeiro campo
    }
}