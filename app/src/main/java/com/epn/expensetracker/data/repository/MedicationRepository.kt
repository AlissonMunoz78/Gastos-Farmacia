package com.epn.expensetracker.data.repository

import com.epn.expensetracker.data.local.MedicationDao
import com.epn.expensetracker.data.local.MedicationEntity
import kotlinx.coroutines.flow.Flow

class MedicationRepository(private val dao: MedicationDao) {

    val todosLosMedicamentos: Flow<List<MedicationEntity>> = dao.obtenerTodos()

    val medicamentosActivos: Flow<List<MedicationEntity>> = dao.obtenerActivos()

    suspend fun obtenerActivosSync(): List<MedicationEntity> = dao.obtenerActivosSync()

    suspend fun agregar(medicamento: MedicationEntity) {
        dao.insertar(medicamento)
    }

    suspend fun actualizar(medicamento: MedicationEntity) {
        dao.actualizar(medicamento)
    }

    suspend fun eliminar(medicamento: MedicationEntity) {
        dao.eliminar(medicamento)
    }

    suspend fun actualizarEstado(id: Int, activo: Boolean) {
        dao.actualizarEstado(id, activo)
    }
}
