package com.kirabium.relayance.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.kirabium.relayance.data.repository.CustomerRepository
import com.kirabium.relayance.domain.model.Customer
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

// @HiltViewModel : permet à Hilt d'injecter le Repository dans ce ViewModel
@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: CustomerRepository
) : ViewModel() {

    // MutableLiveData est privée — seul le ViewModel peut modifier la liste
    // LiveData est publique — l'Activity observe mais ne peut pas modifier
    private val _customers = MutableLiveData<List<Customer>>()
    val customers: LiveData<List<Customer>> = _customers

    init {
        // Chargement initial au démarrage du ViewModel
        loadCustomers()
    }

    fun loadCustomers() {
        _customers.value = repository.getCustomers()
    }
}