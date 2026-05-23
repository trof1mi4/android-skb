package com.example.myapplication.ui.favorites

import android.view.*
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.domain.model.Client

class FavoritesAdapter(
    private val onClick: (Client) -> Unit
) : RecyclerView.Adapter<FavoritesAdapter.VH>() {

    private var items: List<Client> = emptyList()

    fun submitList(list: List<Client>) {
        items = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_client, parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(items[position])
    override fun getItemCount() = items.size

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        private val tvUsername = view.findViewById<TextView>(R.id.tvUsername)
        private val tvStatus   = view.findViewById<TextView>(R.id.tvStatus)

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