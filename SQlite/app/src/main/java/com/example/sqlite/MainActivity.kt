package com.example.sqlite

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.example.sqlite.sqlite.DataHelper

class MainActivity : AppCompatActivity() {

    lateinit var recycler: RecyclerView
    lateinit var btnAdd: FloatingActionButton
    lateinit var db: DataHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = DataHelper(this)

        recycler = findViewById(R.id.recyclerStudents)
        recycler.layoutManager = LinearLayoutManager(this)

        btnAdd = findViewById(R.id.btnAdd)
        btnAdd.setOnClickListener {
            startActivity(Intent(this, AddStudentActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()

        val list = db.getAllStudent()
        val adapter = StudentAdapter(this, list, db)
        recycler.adapter = adapter
    }
}
