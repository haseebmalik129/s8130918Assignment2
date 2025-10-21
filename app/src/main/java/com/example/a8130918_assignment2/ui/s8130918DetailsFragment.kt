package com.example.a8130918_assignment2.ui

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.a8130918_assignment2.R
import com.example.a8130918_assignment2.model.DashboardEntity

class s8130918DetailsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_s8130918_details, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val entity = requireArguments().getParcelable<DashboardEntity>("entity")

        val itemName = view.findViewById<TextView>(R.id.textItemName)
        val designer = view.findViewById<TextView>(R.id.textDesigner)
        val year = view.findViewById<TextView>(R.id.textYear)
        val category = view.findViewById<TextView>(R.id.textCategory)
        val material = view.findViewById<TextView>(R.id.textMaterial)
        val desc = view.findViewById<TextView>(R.id.textDescription)

        if (entity == null) {
            Log.e("DetailsFragment", "Entity is null — check navigation args key.")
            itemName.text = "Error: No item data found."
            return
        }

        itemName.text = entity.itemName ?: "Unknown Item"
        designer.text = "Designer: ${entity.designer ?: "N/A"}"
        year.text = "Year: ${entity.year ?: "N/A"}"
        category.text = "Category: ${entity.category ?: "N/A"}"
        material.text = "Material: ${entity.material ?: "N/A"}"
        desc.text = entity.description ?: "No description available."
    }
}