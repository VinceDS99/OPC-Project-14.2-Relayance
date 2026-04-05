package com.kirabium.relayance.ui.activity

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.kirabium.relayance.databinding.ActivityAddCustomerBinding
import com.kirabium.relayance.ui.viewmodel.AddCustomerViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AddCustomerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddCustomerBinding

    private val viewModel: AddCustomerViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setupBinding()
        setupToolbar()
        setupSaveFab()
        observeResult()
    }

    private fun setupBinding() {
        binding = ActivityAddCustomerBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    private fun setupToolbar() {
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    private fun setupSaveFab() {
        binding.saveFab.setOnClickListener {
            val name = binding.nameEditText.text.toString()
            val email = binding.emailEditText.text.toString()
            // On délègue la validation et l'ajout au ViewModel
            // l'Activity ne contient aucune logique métier
            viewModel.addCustomer(name, email)
        }
    }

    private fun observeResult() {
        viewModel.addResult.observe(this) { success ->
            when (success) {
                true -> {
                    // Confirmation visuelle puis retour à la liste
                    Toast.makeText(this, "Client ajouté !", Toast.LENGTH_SHORT).show()
                    finish()
                }
                false -> {
                    // Message d'erreur si validation échoue
                    Toast.makeText(
                        this,
                        "Nom ou email invalide",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                null -> { /* état initial au démarrage, rien à faire */ }
            }
        }
    }
}