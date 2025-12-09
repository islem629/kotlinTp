package com.example.sqlite

import com.example.sqlite.sqlite.DataHelper
import android.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText

class AddStudentActivity : AppCompatActivity() {

    lateinit var edtNce: EditText
    lateinit var edtPrenom: EditText
    lateinit var edtGenre: EditText
    lateinit var edtMail: EditText
    lateinit var btnSave: Button
    lateinit var db: DataHelper

    var isEdit = false
    var oldNce = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_student)

        db = DataHelper(this)

        edtNce = findViewById(R.id.edtNce)
        edtPrenom = findViewById(R.id.edtPrenom)
        edtGenre = findViewById(R.id.edtGenre)
        edtMail = findViewById(R.id.edtMail)
        btnSave = findViewById(R.id.btnSave)

        // Check if modification
        if (intent.hasExtra("nce")) {
            isEdit = true
            oldNce = intent.getStringExtra("nce")!!

            edtNce.setText(oldNce)
            edtPrenom.setText(intent.getStringExtra("prenom"))
            edtGenre.setText(intent.getStringExtra("genre"))
            edtMail.setText(intent.getStringExtra("mail"))

            edtNce.isEnabled = false
            btnSave.text = "Mettre à jour étudiant"
        }

        btnSave.setOnClickListener {
            val student = Student(
                edtNce.text.toString(),
                edtPrenom.text.toString(),
                edtGenre.text.toString(),
                edtMail.text.toString()
            )

            if (isEdit) {
                db.updateStudent(student)
                finish()
            } else {
                // confirmation dialog
                AlertDialog.Builder(this)
                    .setTitle("Confirmation")
                    .setMessage("Ajouter cet étudiant ?")
                    .setPositiveButton("OK") { _, _ ->
                        db.addStudent(student)
                        finish()
                    }
                    .setNegativeButton("Annuler", null)
                    .show()
            }
        }
    }
}
