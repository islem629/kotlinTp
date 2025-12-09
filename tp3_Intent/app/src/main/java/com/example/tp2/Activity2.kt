package com.example.tp2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Activity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_2)

        val tvData = findViewById<TextView>(R.id.tvData)
        val btnShare = findViewById<Button>(R.id.btnShare)

        val nom = intent.getStringExtra("nom")
        val email = intent.getStringExtra("email")
        val classe = intent.getStringExtra("classe")

        val infos = "Nom: $nom\nEmail: $email\nClasse: $classe"
        tvData.text = infos

        btnShare.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.type = "text/plain"
            shareIntent.putExtra(Intent.EXTRA_TEXT, infos)
            startActivity(Intent.createChooser(shareIntent, "Partager avec"))
        }
    }
}
