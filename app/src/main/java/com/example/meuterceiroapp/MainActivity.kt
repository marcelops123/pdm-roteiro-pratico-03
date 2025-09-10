
package com.example.meuterceiroapp

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val textoPrincipal: TextView = findViewById(R.id.textViewHello)
        val textoSaida: TextView = findViewById(R.id.textViewExit)
        val avatarImage: ImageView = findViewById(R.id.imageView)
        val meuBotao: Button = findViewById(R.id.buttonClique)
        val nameEditText: EditText = findViewById(R.id.editTextText)


        textoPrincipal.text = "Digite seu nome"

        meuBotao.setOnClickListener{
            avatarImage.setImageResource(R.drawable.download);
            textoSaida.text = "Olá, ${nameEditText.text.toString()}!"
        }




    }
}
