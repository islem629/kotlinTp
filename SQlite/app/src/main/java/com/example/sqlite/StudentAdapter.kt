package com.example.sqlite

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.sqlite.sqlite.DataHelper
class StudentAdapter(
    private val context: Context,
    private val list: ArrayList<Student>,
    private val db: DataHelper
) : RecyclerView.Adapter<StudentAdapter.ViewHolder>() {

    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val nce: TextView = v.findViewById(R.id.txtNce)
        val prenom: TextView = v.findViewById(R.id.txtPrenom)
        val genre: TextView = v.findViewById(R.id.txtGenre)
        val mail: TextView = v.findViewById(R.id.txtMail)
        val btnModifier: Button = v.findViewById(R.id.btnModifier)
        val btnSupprimer: Button = v.findViewById(R.id.btnSupprimer)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.student_item, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val student = list[position]

        holder.nce.text = student.nce
        holder.prenom.text = student.prenom
        holder.genre.text = student.genre
        holder.mail.text = student.mail

        // modifier
        holder.btnModifier.setOnClickListener {
            val intent = Intent(context, AddStudentActivity::class.java)
            intent.putExtra("nce", student.nce)
            intent.putExtra("prenom", student.prenom)
            intent.putExtra("genre", student.genre)
            intent.putExtra("mail", student.mail)
            context.startActivity(intent)
        }

        // supprimer
        holder.btnSupprimer.setOnClickListener {
            AlertDialog.Builder(context)
                .setTitle("Suppression")
                .setMessage("Supprimer cet étudiant ?")
                .setPositiveButton("Oui") { _, _ ->
                    db.deleteStudent(student.nce)
                    list.removeAt(position)
                    notifyDataSetChanged()
                }
                .setNegativeButton("Annuler", null)
                .show()
        }
    }
}
