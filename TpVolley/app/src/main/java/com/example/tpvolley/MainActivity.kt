package com.example.tpvolley

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley
import org.json.JSONException

class MainActivity : AppCompatActivity() {

    private var requestQueue: RequestQueue? = null

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: Adapter
    private var usersList = ArrayList<User>()
    private lateinit var btnSave: Button
    private lateinit var btnShowSaved: Button
    private var selectedUser: User? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        requestQueue = Volley.newRequestQueue(this)

        recyclerView = findViewById(R.id.recyclerUsers)
        recyclerView.layoutManager = LinearLayoutManager(this)

        btnSave = findViewById(R.id.btnSave)
        btnShowSaved = findViewById(R.id.btnShowSaved)

        adapter = Adapter(usersList) { clickedUser ->
            selectedUser = clickedUser
        }
        recyclerView.adapter = adapter

        jsonParse()

        btnSave.setOnClickListener {
            selectedUser?.let {
                val sp = getSharedPreferences("user_pref", MODE_PRIVATE)
                sp.edit().apply {
                    putString("name", it.name)
                    putString("username", it.username)
                    putString("email", it.email)
                    apply()
                }
            }
        }

        btnShowSaved.setOnClickListener {
            startActivity(
                Intent(this, SavedUserActivity::class.java)
            )
        }
    }

    private fun jsonParse() {
        val url = "https://jsonplaceholder.typicode.com/users"

        val request = JsonArrayRequest(
            Request.Method.GET, url, null,
            { response ->
                try {
                    for (i in 0 until response.length()) {
                        val user = response.getJSONObject(i)
                        val firstName = user.getString("name")
                        val username = user.getString("username")
                        val email = user.getString("email")

                        usersList.add(User(firstName, username, email))
                    }

                    adapter.notifyDataSetChanged()
                } catch (e: JSONException) {
                    e.printStackTrace()
                }
            },
            { error ->
                error.printStackTrace()
            }
        )
        requestQueue?.add(request)
    }
}
