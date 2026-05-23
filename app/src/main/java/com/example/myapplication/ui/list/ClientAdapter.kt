package com.example.myapplication.ui.list

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.domain.model.Client

class ClientAdapter(
    private val onClick: (Client) -> Unit
) : RecyclerView.Adapter<ClientAdapter.ClientViewHolder>() {

    private var items: List<Client> = emptyList()

    fun submitList(newList: List<Client>) {
        items = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClientViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_client, parent, false)
        return ClientViewHolder(view)
    }

    override fun onBindViewHolder(holder: ClientViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size

    inner class ClientViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvUsername: TextView = itemView.findViewById(R.id.tvUsername)
        private val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)

        fun bind(client: Client) {
            tvUsername.text = client.username
            if (client.isOnline) {
                tvStatus.text = "🟢 Онлайн"
                tvStatus.setTextColor(0xFF2E7D32.toInt())
            } else {
                tvStatus.text = "⚫ Оффлайн"
                tvStatus.setTextColor(0xFF757575.toInt())
            }
            itemView.setOnClickListener { onClick(client) }
        }
    }
}