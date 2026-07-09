package com.epn.expensetracker.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface MedicationDao {

    @Query("SELECT * FROM medicamentos ORDER BY hora ASC, minuto ASC")
    fun obtenerTodos(): Flow<List<MedicationEntity>>

    @Query("SELECT * FROM medicamentos WHERE activo = 1 ORDER BY hora ASC, minuto ASC")
    fun obtenerActivos(): Flow<List<MedicationEntity>>

    @Query("SELECT * FROM medicamentos WHERE activo = 1 ORDER BY hora ASC, minuto ASC")
    suspend fun obtenerActivosSync(): List<MedicationEntity>

    @Insert
    suspend fun insertar(medicamento: MedicationEntity)

    @Update
    suspend fun actualizar(medicamento: MedicationEntity)

    @Delete
    suspend fun eliminar(medicamento: MedicationEntity)

    @Query("UPDATE medicamentos SET activo = :activo WHERE id = :id")
    suspend fun actualizarEstado(id: Int, activo: Boolean)
}
