package com.example.a8130918_assignment2.ui.dashboard

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.a8130918_assignment2.R
import com.example.a8130918_assignment2.model.DashboardEntity

class EntitiesAdapter(
    private val onClick: (DashboardEntity) -> Unit = {}
) : RecyclerView.Adapter<EntitiesAdapter.VH>() {

    private val items = mutableListOf<DashboardEntity>()

    // Called by your fragment when data is ready
    fun submitList(newItems: List<DashboardEntity>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    inner class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val title: TextView = itemView.findViewById(R.id.textTitle)
        private val subtitle: TextView = itemView.findViewById(R.id.textSubtitle)

        fun bind(item: DashboardEntity) {
            // Display only summary info here — no long description
            title.text = item.itemName
            subtitle.text = "Category: ${item.category ?: "N/A"}"

            // Click to open Details
            itemView.setOnClickListener { onClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.dashboard_item, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(items[position])

    override fun getItemCount(): Int = items.size
}