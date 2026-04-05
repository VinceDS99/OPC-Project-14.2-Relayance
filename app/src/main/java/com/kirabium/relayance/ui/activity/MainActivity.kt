package com.kirabium.relayance.ui.activity

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.kirabium.relayance.databinding.ActivityMainBinding
import com.kirabium.relayance.ui.adapter.CustomerAdapter
import com.kirabium.relayance.ui.viewmodel.MainViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var customerAdapter: CustomerAdapter

    // viewModels() est une extension KTX qui crée ou récupère le ViewModel
    // lié au cycle de vie de cette Activity
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setupBinding()
        setupCustomerRecyclerView()
        setupFab()
        observeCustomers()
    }

    private fun setupBinding() {
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    private fun setupCustomerRecyclerView() {
        // L'adapter démarre avec une liste vide
        // elle sera remplie dès que le ViewModel émet ses données
        customerAdapter = CustomerAdapter(emptyList()) { customer ->
            val intent = Intent(this, DetailActivity::class.java).apply {
                putExtra(DetailActivity.EXTRA_CUSTOMER_ID, customer.id)
            }
            startActivity(intent)
        }
        binding.customerRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.customerRecyclerView.adapter = customerAdapter
    }

    private fun setupFab() {
        binding.addCustomerFab.setOnClickListener {
            startActivity(Intent(this, AddCustomerActivity::class.java))
        }
    }

    private fun observeCustomers() {
        // Chaque fois que la liste change dans le ViewModel,
        // l'adapter se met à jour automatiquement
        viewModel.customers.observe(this) { customers ->
            customerAdapter.updateCustomers(customers)
        }
    }
}