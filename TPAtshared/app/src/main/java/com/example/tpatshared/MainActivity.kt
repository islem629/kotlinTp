package com.example.tpatshared

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate

class MainActivity : AppCompatActivity() {

    private lateinit var etNom: EditText
    private lateinit var etAge: EditText
    private lateinit var cbRemember: CheckBox
    private lateinit var btnSave: Button
    private lateinit var btnTheme: Button

    private lateinit var myPrefs: SharedPreference

    companion object {
        const val KEY_NOM = "KEY_NOM"
        const val KEY_AGE = "KEY_AGE"
        const val KEY_REMEMBER = "KEY_REMEMBER"
        const val KEY_DARK_MODE = "KEY_DARK_MODE"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize SharedPreference before setContentView
        myPrefs = SharedPreference(this)

        // Apply saved theme
        val isDarkMode = myPrefs.getValueBoolien(KEY_DARK_MODE, false)
        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }

        setContentView(R.layout.activity_main)

        etNom = findViewById(R.id.etNom)
        etAge = findViewById(R.id.etAge)
        cbRemember = findViewById(R.id.cbRemember)
        btnSave = findViewById(R.id.btnSave)
        btnTheme = findViewById(R.id.btnTheme)
        loadData()
        // Change button text depending on mode
        updateThemeButtonText(isDarkMode)

        btnSave.setOnClickListener { saveData() }

        btnTheme.setOnClickListener {
            val currentMode = myPrefs.getValueBoolien(KEY_DARK_MODE, false)
            val newMode = !currentMode

            // Apply immediately
            if (newMode) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }

            // Save preference
            myPrefs.save(KEY_DARK_MODE, newMode)
            updateThemeButtonText(newMode)
        }
    }
    private fun saveData() {
        val nom = etNom.text.toString()
        val ageText = etAge.text.toString()
        val remember = cbRemember.isChecked

        if (nom.isBlank() || ageText.isBlank()) {
            Toast.makeText(this, "Nom et âge obligatoires", Toast.LENGTH_SHORT).show()
            return
        }

        val age = ageText.toInt()

        if (remember) {
            // ✅ Save only if checkbox is checked
            myPrefs.save(KEY_NOM, nom)
            myPrefs.save(KEY_AGE, age)
            myPrefs.save(KEY_REMEMBER, true)
            Toast.makeText(this, "Données sauvegardées avec succès", Toast.LENGTH_SHORT).show()
        } else {

            myPrefs.save(KEY_REMEMBER, false)
            myPrefs.removeValue(KEY_NOM)
            myPrefs.removeValue(KEY_AGE)
            Toast.makeText(this, "Les données ne seront pas enregistrées", Toast.LENGTH_SHORT).show()
        }
    }
    private fun loadData() {
        val remember = myPrefs.getValueBoolien(KEY_REMEMBER, false)
        cbRemember.isChecked = remember

        if (remember) {
            val nom = myPrefs.getValueString(KEY_NOM)
            val age = myPrefs.getValueInt(KEY_AGE)
            if (nom != null) etNom.setText(nom)
            if (age != 0) etAge.setText(age.toString())
        } else {
            etNom.setText("")
            etAge.setText("")
        }
    }





    private fun updateThemeButtonText(isDarkMode: Boolean) {
        if (isDarkMode) {
            btnTheme.text = "☀️"
        } else {
            btnTheme.text = "🌙"
        }
    }
}
