package com.abudsystem.techaudit.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.abudsystem.techaudit.model.AuditItem
import kotlinx.coroutines.flow.Flow

@Dao
interface AuditDao {

    @Query("SELECT * FROM equipos ORDER BY fechaRegistro DESC")
    fun getAllItems(): Flow<List<AuditItem>>

    @Query("SELECT * FROM equipos ORDER BY fechaRegistro DESC")
    suspend fun getAllItemsList(): List<AuditItem>

    @Query("SELECT * FROM equipos WHERE laboratorioId = :laboratorioId ORDER BY fechaRegistro DESC")
    fun getItemsByLaboratorio(laboratorioId: String): Flow<List<AuditItem>>

    @Query("SELECT * FROM equipos WHERE id = :id")
    suspend fun getById(id: String): AuditItem?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: AuditItem)

    @Update
    suspend fun update(item: AuditItem)

    @Delete
    suspend fun delete(item: AuditItem)
}