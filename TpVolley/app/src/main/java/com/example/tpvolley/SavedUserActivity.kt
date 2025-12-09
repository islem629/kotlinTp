package com.example.tpvolley

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class SavedUserActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_saved_user)

        val name = findViewById<TextView>(R.id.savedName)
        val username = findViewById<TextView>(R.id.savedUsername)
        val email = findViewById<TextView>(R.id.savedEmail)

        val sp = getSharedPreferences("user_pref", MODE_PRIVATE)

        name.text = sp.getString("name", "No saved user")
        username.text = sp.getString("username", "")
        email.text = sp.getString("email", "")
        val btnBack = findViewById<Button>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()   // closes the current activity and returns to MainActivity
        }

    }
}