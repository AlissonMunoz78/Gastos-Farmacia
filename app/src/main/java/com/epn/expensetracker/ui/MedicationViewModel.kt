package com.epn.expensetracker.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.epn.expensetracker.data.local.MedicationEntity
import com.epn.expensetracker.data.repository.MedicationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MedicationViewModel(
    private val repository: MedicationRepository
) : ViewModel() {

    private val _nombre = MutableStateFlow("")
    val nombre: StateFlow<String> = _nombre.asStateFlow()

    private val _dosis = MutableStateFlow("")
    val dosis: StateFlow<String> = _dosis.asStateFlow()

    private val _hora = MutableStateFlow(8)
    val hora: StateFlow<Int> = _hora.asStateFlow()

    private val _minuto = MutableStateFlow(0)
    val minuto: StateFlow<Int> = _minuto.asStateFlow()

    val medicamentos = repository.todosLosMedicamentos

    fun actualizarNombre(valor: String) {
        _nombre.value = valor
    }

    fun actualizarDosis(valor: String) {
        _dosis.value = valor
    }

    fun actualizarHora(hora: Int, minuto: Int) {
        _hora.value = hora
        _minuto.value = minuto
    }

    fun guardarMedicamento() {
        val nombre = _nombre.value.trim()
        val dosis = _dosis.value.trim()

        if (nombre.isEmpty() || dosis.isEmpty()) return

        viewModelScope.launch {
            val medicamento = MedicationEntity(
                nombre = nombre,
                dosis = dosis,
                hora = _hora.value,
                minuto = _minuto.value
            )
            repository.agregar(medicamento)

            _nombre.value = ""
            _dosis.value = ""
        }
    }

    fun toggleEstado(medicamento: MedicationEntity) {
        viewModelScope.launch {
            repository.actualizarEstado(medicamento.id, !medicamento.activo)
        }
    }

    fun eliminarMedicamento(medicamento: MedicationEntity) {
        viewModelScope.launch {
            repository.eliminar(medicamento)
        }
    }
}

class MedicationViewModelFactory(
    private val repository: MedicationRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MedicationViewModel::class.java)) {
            return MedicationViewModel(repository) as T
        }
        throw IllegalArgumentException("ViewModel desconocido")
    }
}
