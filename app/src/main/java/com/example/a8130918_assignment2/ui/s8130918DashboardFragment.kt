package com.example.a8130918_assignment2.ui

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.a8130918_assignment2.R
import com.example.a8130918_assignment2.model.DashboardEntity
import com.example.a8130918_assignment2.ui.dashboard.DashboardState
import com.example.a8130918_assignment2.ui.dashboard.EntitiesAdapter
import com.example.a8130918_assignment2.ui.dashboard.s8130918DashboardViewModel
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel   // Koin provides VM

class s8130918DashboardFragment : Fragment() {

    private val vm: s8130918DashboardViewModel by viewModel()

    private lateinit var keypassText: TextView
    private lateinit var progress: ProgressBar
    private lateinit var errorText: TextView
    private lateinit var recycler: RecyclerView
    private lateinit var adapter: EntitiesAdapter
    private lateinit var logoutBtn: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_s8130918_dashboard, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        keypassText = view.findViewById(R.id.keypassText)
        progress = view.findViewById(R.id.progress)
        errorText = view.findViewById(R.id.textError)
        recycler = view.findViewById(R.id.recyclerEntities)
        logoutBtn = view.findViewById(R.id.btnLogout)

        adapter = EntitiesAdapter { entity: DashboardEntity ->
            val args = Bundle().apply { putParcelable("entity", entity) }
            findNavController().navigate(R.id.s8130918DetailsFragment, args)
        }
        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = adapter

        val prefs = requireContext().getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
        val keypass = prefs.getString("keypass", null)
        keypassText.text = "Welcome to the Dashboard!\nYour keypass: ${keypass ?: "—"}"

        // Load data if keypass exists
        if (!keypass.isNullOrBlank()) {
            vm.loadDashboard(keypass)
        } else {
            showError("Missing keypass. Please login again.")
        }

        // Handle logout button click
        logoutBtn.setOnClickListener {
            prefs.edit().remove("keypass").apply()
            findNavController().navigate(R.id.s8130918LoginFragment)
        }

        // Observe dashboard state
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                vm.state.collect { state ->
                    when (state) {
                        is DashboardState.Idle -> {
                            progress.visibility = View.GONE
                            errorText.visibility = View.GONE
                        }
                        is DashboardState.Loading -> {
                            progress.visibility = View.VISIBLE
                            errorText.visibility = View.GONE
                        }
                        is DashboardState.Success -> {
                            progress.visibility = View.GONE
                            errorText.visibility = View.GONE
                            adapter.submitList(state.items)
                        }
                        is DashboardState.Error -> {
                            progress.visibility = View.GONE
                            showError(state.message)
                        }
                    }
                }
            }
        }
    }

    private fun showError(msg: String) {
        errorText.text = msg
        errorText.visibility = View.VISIBLE
    }
}