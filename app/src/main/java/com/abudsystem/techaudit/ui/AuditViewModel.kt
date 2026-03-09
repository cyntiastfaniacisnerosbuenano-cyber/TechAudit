package com.abudsystem.techaudit.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.abudsystem.techaudit.TechAuditApp
import com.abudsystem.techaudit.data.AuditRepository
import com.abudsystem.techaudit.model.AuditItem
import kotlinx.coroutines.launch

class AuditViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AuditRepository
    val allItems: LiveData<List<AuditItem>>

    init {
        val dao = (application as TechAuditApp).database.auditDao()
        repository = AuditRepository(dao)
        allItems = repository.allItems.asLiveData()
    }

    suspend fun getAllItemsList(): List<AuditItem> {
        return repository.getAllItemsList()
    }

    fun getItemsByLaboratorio(laboratorioId: String): LiveData<List<AuditItem>> {
        return repository.getItemsByLaboratorio(laboratorioId).asLiveData()
    }

    fun insert(item: AuditItem) = viewModelScope.launch {
        repository.insert(item)
    }

    fun update(item: AuditItem) = viewModelScope.launch {
        repository.update(item)
    }

    fun delete(item: AuditItem) = viewModelScope.launch {
        repository.delete(item)
    }
}