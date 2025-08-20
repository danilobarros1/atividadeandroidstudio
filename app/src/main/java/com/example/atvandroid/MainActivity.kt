package com.example.atvandroid


import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referência ao botão
        val botao = findViewById<Button>(R.id.btnMostrarMensagem)

        // Ação de clique
        botao.setOnClickListener {
            Toast.makeText(this, "Olá, você clicou no botão!", Toast.LENGTH_SHORT).show()
        }
    }
}