package com.example.tpvolley

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class Adapter(
    private val users: List<User>,
    private val onClick: (User) -> Unit
) : RecyclerView.Adapter<Adapter.ViewHolder>() {

    class ViewHolder(item: View) : RecyclerView.ViewHolder(item) {
        val tvName: TextView = item.findViewById(R.id.tvName)
        val tvEmail: TextView = item.findViewById(R.id.tvEmail)
        val tvUsername: TextView = item.findViewById(R.id.tvUsername)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.lignes, parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val u = users[position]

        holder.tvName.text = u.name
        holder.tvEmail.text = u.email
        holder.tvUsername.text = u.username

        holder.itemView.setOnClickListener {
            onClick(u)
        }
    }

    override fun getItemCount() = users.size
}