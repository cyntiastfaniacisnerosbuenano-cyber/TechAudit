package com.abudsystem.techaudit.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete
import androidx.room.OnConflictStrategy
import com.abudsystem.techaudit.model.Laboratorio
import kotlinx.coroutines.flow.Flow

@Dao
interface LaboratorioDao {

    @Query("SELECT * FROM laboratorios ORDER BY nombre ASC")
    fun getAllLaboratorios(): Flow<List<Laboratorio>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(laboratorio: Laboratorio)

    @Update
    suspend fun update(laboratorio: Laboratorio)

    @Delete
    suspend fun delete(laboratorio: Laboratorio)
}