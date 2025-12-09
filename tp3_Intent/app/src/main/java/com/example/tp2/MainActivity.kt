package com.example.tp2

import android.app.DatePickerDialog
import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputLayout
import java.util.*

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputNom = findViewById<TextInputLayout>(R.id.input_layout_nom)
        val inputDate = findViewById<TextInputLayout>(R.id.input_layout_date)
        val inputEmail = findViewById<TextInputLayout>(R.id.input_layout_email)
        val inputClasse = findViewById<TextInputLayout>(R.id.input_layout_classe)

        val etNom = findViewById<EditText>(R.id.etNom)
        val etDate = findViewById<EditText>(R.id.etDateNaissance)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val spinnerClasse = findViewById<Spinner>(R.id.spinnerClasse)
        val btnValider = findViewById<Button>(R.id.btnValider)

        // Remplir le spinner avec la liste des classes
        val adapter = ArrayAdapter.createFromResource(
            this,
            R.array.classe,
            android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerClasse.adapter = adapter

        // DatePickerDialog pour la date de naissance
        etDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val dpd = DatePickerDialog(this, { _, y, m, d ->
                etDate.setText("$d/${m + 1}/$y")
            }, year, month, day)
            dpd.show()
        }

        btnValider.setOnClickListener {
            val nom = etNom.text.toString().trim()
            val date = etDate.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val classe = spinnerClasse.selectedItem.toString()

            var isValid = true

            // Reset errors
            inputNom.error = null
            inputDate.error = null
            inputEmail.error = null
            inputClasse.error = null

            // Validation
            if (nom.isEmpty()) {
                inputNom.error = "Veuillez entrer votre nom"
                isValid = false
            }
            if (date.isEmpty()) {
                inputDate.error = "Veuillez sélectionner une date"
                isValid = false
            }
            if (email.isEmpty()) {
                inputEmail.error = "Veuillez entrer un email"
                isValid = false
            }
            if (spinnerClasse.selectedItem == null) {
                inputClasse.error = "Veuillez choisir une classe"
                isValid = false
            }

            if (isValid) {
                val builder = AlertDialog.Builder(this)
                builder.setTitle("Confirmation")
                builder.setMessage("Nom: $nom\nEmail: $email\nClasse: $classe\nDate: $date\n\nConfirmer ?")
                builder.setPositiveButton("Oui") { _: DialogInterface, _: Int ->
                    val intent = Intent(this, Activity2::class.java)
                    intent.putExtra("nom", nom)
                    intent.putExtra("email", email)
                    intent.putExtra("classe", classe)
                    startActivity(intent)
                }
                builder.setNegativeButton("Non", null)
                builder.show()
            }
        }
    }
}
