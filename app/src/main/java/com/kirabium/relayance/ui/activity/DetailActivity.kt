package com.kirabium.relayance.ui.activity

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.kirabium.relayance.ui.composable.DetailScreen
import com.kirabium.relayance.ui.viewmodel.DetailViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_CUSTOMER_ID = "customer_id"
    }

    private val viewModel: DetailViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val customerId = intent.getIntExtra(EXTRA_CUSTOMER_ID, -1)

        // On demande au ViewModel de charger le bon client
        viewModel.loadCustomer(customerId)

        // On observe le résultat — quand le client est disponible,
        // on construit l'UI Compose avec ses données
        viewModel.customer.observe(this) { customer ->
            customer?.let {
                setContent {
                    DetailScreen(customer = it) {
                        onBackPressedDispatcher.onBackPressed()
                    }
                }
            }
        }
    }
}