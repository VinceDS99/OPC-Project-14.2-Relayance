package com.kirabium.relayance.data.repository

import com.kirabium.relayance.data.DummyData
import com.kirabium.relayance.domain.model.Customer
import java.util.Date
import javax.inject.Inject
import javax.inject.Singleton

// @Singleton : Hilt crée une seule instance partagée dans toute l'app
// @Inject constructor : Hilt sait comment créer ce Repository automatiquement
@Singleton
class CustomerRepository @Inject constructor() {

    // Liste mutable interne — les Activities n'y accèdent jamais directement
    private val _customers = DummyData.customers.toMutableList()

    fun getCustomers(): List<Customer> = _customers.toList()

    fun getCustomerById(id: Int): Customer? = _customers.find { it.id == id }

    fun addCustomer(name: String, email: String) {
        val newId = (_customers.maxOfOrNull { it.id } ?: 0) + 1
        _customers.add(Customer(newId, name, email, Date()))
    }
}