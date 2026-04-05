package com.kirabium.relayance.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.kirabium.relayance.data.repository.CustomerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class AddCustomerViewModel @Inject constructor(
    private val repository: CustomerRepository
) : ViewModel() {

    // Résultat de l'ajout : null = pas encore tenté,
    // true = succès, false = erreur de validation
    private val _addResult = MutableLiveData<Boolean?>()
    val addResult: LiveData<Boolean?> = _addResult

    fun addCustomer(name: String, email: String) {
        // Validation : champs non vides et email valide
        if (name.isBlank() || !isValidEmail(email)) {
            _addResult.value = false
            return
        }
        repository.addCustomer(name, email)
        _addResult.value = true
    }

    private fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}