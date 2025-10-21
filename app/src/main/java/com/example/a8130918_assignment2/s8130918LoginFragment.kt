package com.example.a8130918_assignment2

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import org.koin.androidx.viewmodel.ext.android.viewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.a8130918_assignment2.ui.login.LoginState
import com.example.a8130918_assignment2.ui.login.s8130918LoginViewModel
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch

class s8130918LoginFragment : Fragment() {

    private val vm: s8130918LoginViewModel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_s8130918_login, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val username = view.findViewById<TextInputEditText>(R.id.inputUsername)
        val password = view.findViewById<TextInputEditText>(R.id.inputPassword)
        val btn = view.findViewById<View>(R.id.btnLogin)

        // Collect ViewModel state updates
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                vm.state.collect { state ->
                    when (state) {
                        is LoginState.Idle -> Unit

                        is LoginState.Loading -> {
                            Toast.makeText(requireContext(), "Logging in...", Toast.LENGTH_SHORT).show()
                        }

                        is LoginState.Success -> {
                            // Save keypass for use in Dashboard
                            val prefs = requireContext()
                                .getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
                            prefs.edit().putString("keypass", state.keypass).apply()
                            findNavController().navigate(R.id.s8130918DashboardFragment)

                            Toast.makeText(requireContext(), "Login OK. keypass=${state.keypass}", Toast.LENGTH_LONG).show()

                            // ✅ Navigate to dashboard after successful login
                            findNavController().navigate(R.id.s8130918DashboardFragment)
                        }

                        is LoginState.Error -> {
                            Toast.makeText(requireContext(), state.message, Toast.LENGTH_LONG).show()
                        }
                    }
                }
            }
        }

        // Handle login button click
        btn.setOnClickListener {
            val u = username.text?.toString()?.trim().orEmpty()
            val p = password.text?.toString()?.trim().orEmpty()

            if (u.isEmpty() || p.isEmpty()) {
                Toast.makeText(requireContext(), "Enter username and password", Toast.LENGTH_SHORT).show()
            } else {
                vm.login(u, p)
            }
        }
    }
}