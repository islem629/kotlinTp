package com.example.tpretrofit

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.tpretrofit.Network.RetrofitClient
import com.example.tpretrofit.data.User
import kotlinx.coroutines.launch

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var tvResult: TextView
    private lateinit var adResult: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        tvResult = findViewById(R.id.tvResult)

        findViewById<Button>(R.id.btnGetAll).setOnClickListener { getUsers() }
        findViewById<Button>(R.id.btnGetById).setOnClickListener { getUserById() }
        findViewById<Button>(R.id.btnAddUser).setOnClickListener { createUser() }
        findViewById<Button>(R.id.btnUpdateUser).setOnClickListener { updateUser() }
        findViewById<Button>(R.id.btnPatchUser).setOnClickListener { patchUser() }
        findViewById<Button>(R.id.btnDeleteUser).setOnClickListener { deleteUser() }
    }


    /*private fun getUsers() {
        RetrofitClient.apiService.getUsers().enqueue(object : Callback<List<User>> {

            override fun onResponse(
                call: Call<List<User>>,
                response: Response<List<User>>
            ) {
                if (response.isSuccessful) {
                    val users = response.body()
                    tvResult.text = users?.joinToString("\n") {
                        "ID: ${it.id}, Name: ${it.name}, Email: ${it.email}"
                    } ?: "Aucun utilisateur"
                } else {
                    tvResult.text = "Erreur GET: ${response.code()}"
                }
            }

            override fun onFailure(call: Call<List<User>>, t: Throwable) {
                tvResult.text = "Échec GET: ${t.message}"
                Toast.makeText(this@MainActivity, "Erreur réseau", Toast.LENGTH_SHORT).show()
            }
        })
    }
    ////////////POST
    private fun createUser() {
        val newUser = User(name = "John Doe", email = "john@example.com")
        RetrofitClient.apiService.createUser(newUser).enqueue(object :
            Callback<User> {
            override fun onResponse(call: Call<User>, response: Response<User>)
            {
                if (response.isSuccessful) {
                    val user = response.body()
                    adResult.text = "Utilisateur créé: ID ${user?.id}, Name:${user?.name}"
                } else {
                    adResult.text = "Erreur POST: ${response.code()}"
                }
            }
            override fun onFailure(call: Call<User>, t: Throwable) {
                adResult.text = "Échec POST: ${t.message}"
            }
        })
    }
    private fun updateUser() {
        val updatedUser = User(id = 1, name = "Jane Doe", email =
            "jane@example.com")
        RetrofitClient.apiService.updateUser(1, updatedUser).enqueue(object
            : Callback<User> {
            override fun onResponse(call: Call<User>, response:
            Response<User>) {
                if (response.isSuccessful) {
                    tvResult.text = "Utilisateur mis à jour:${response.body()?.name}"
                } else {
                    tvResult.text = "Erreur PUT: ${response.code()}"
                }
            }
            override fun onFailure(call: Call<User>, t: Throwable) {
                tvResult.text = "Échec PUT: ${t.message}"
            }
        })
    }*/
    private fun getUsers() {
        lifecycleScope.launch {
            try {
                val users = withContext(Dispatchers.IO) {
                    RetrofitClient.apiService.getUsers()
                }

                tvResult.text = users.joinToString("\n") {
                    "ID: ${it.id}, Name: ${it.name}, Email: ${it.email}"
                }

            } catch (e: Exception) {
                tvResult.text = "Erreur GET: ${e.message}"
                Toast.makeText(this@MainActivity, "Erreur réseau", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // ------------------- POST USER -------------------
    private fun createUser() {
        lifecycleScope.launch {
            try {
                val newUser = User(name = "John Doe", email = "john@example.com")

                val createdUser = withContext(Dispatchers.IO) {
                    RetrofitClient.apiService.createUser(newUser)
                }

                adResult.text = "Utilisateur créé: ID ${createdUser.id}, Name: ${createdUser.name}"

            } catch (e: Exception) {
                adResult.text = "Erreur POST: ${e.message}"
            }
        }
    }

    // ------------------- PUT UPDATE USER -------------------
    private fun updateUser() {
        lifecycleScope.launch {
            try {
                val updatedUser = User(id = 1, name = "Jane Doe", email = "jane@example.com")

                val result = withContext(Dispatchers.IO) {
                    RetrofitClient.apiService.updateUser(1, updatedUser)
                }

                tvResult.text = "Utilisateur mis à jour: ${result.name}"

            } catch (e: Exception) {
                tvResult.text = "Erreur PUT: ${e.message}"
            }
        }
    }
    private fun getUserById() {
        lifecycleScope.launch {
            try {
                val user = withContext(Dispatchers.IO) {
                    RetrofitClient.apiService.getUser(1)
                }

                tvResult.text = "ID: ${user.id}\nNAME: ${user.name}\nEMAIL: ${user.email}"

            } catch (e: Exception) {
                tvResult.text = "Erreur GET BY ID: ${e.message}"
            }
        }
    }
    private fun patchUser() {
        lifecycleScope.launch {
            try {
                val patchData = User(name = "Patched Name")

                val result = withContext(Dispatchers.IO) {
                    RetrofitClient.apiService.patchUser(1, patchData)
                }

                tvResult.text = "USER PATCHED:\nNAME: ${result.name}"

            } catch (e: Exception) {
                tvResult.text = "Erreur PATCH: ${e.message}"
            }
        }
    }

    // ------------------- DELETE USER -------------------
    private fun deleteUser() {
        lifecycleScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    RetrofitClient.apiService.deleteUser(1)
                }

                tvResult.text = "USER DELETED SUCCESSFULLY"

            } catch (e: Exception) {
                tvResult.text = "Erreur DELETE: ${e.message}"
            }
        }
    }
}

