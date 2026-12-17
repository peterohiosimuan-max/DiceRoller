package com.example.diceroller

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val dau = findViewById<TextView>(R.id.dau)
        val resultat = findViewById<TextView>(R.id.resultat)
        val boto = findViewById<Button>(R.id.botoLlancar)

        boto.setOnClickListener {
            val numero = Random.nextInt(1, 7) // nombre aleatori entre 1 i 6
            dau.text = numero.toString()
            resultat.text = if (numero == 6) "Un 6! Sort! 🍀" else "Ha sortit un $numero"
        }
    }
}
