package com.abudsystem.techaudit.data

import com.abudsystem.techaudit.model.Laboratorio
import kotlinx.coroutines.flow.Flow

class LaboratorioRepository(private val laboratorioDao: LaboratorioDao) {

    val allLaboratorios: Flow<List<Laboratorio>> =
        laboratorioDao.getAllLaboratorios()

    suspend fun insert(laboratorio: Laboratorio) {
        laboratorioDao.insert(laboratorio)
    }

    suspend fun update(laboratorio: Laboratorio) {
        laboratorioDao.update(laboratorio)
    }

    suspend fun delete(laboratorio: Laboratorio) {
        laboratorioDao.delete(laboratorio)
    }
}