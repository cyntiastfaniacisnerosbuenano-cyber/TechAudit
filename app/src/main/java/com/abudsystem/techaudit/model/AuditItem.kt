package com.abudsystem.techaudit.model

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

enum class AuditStatus {
    PENDIENTE,
    OPERATIVO,
    DANIADO,
    NO_ENCONTRADO
}

@Entity(tableName = "equipos")
@Parcelize
data class AuditItem(

    @PrimaryKey
    val id: String,

    val nombre: String,

    val laboratorioId: String,   // ← ESTE CAMPO FALTABA

    val ubicacion: String,

    val fechaRegistro: String,

    var estado: AuditStatus = AuditStatus.PENDIENTE,

    var notas: String = "",

    var fotoUri: String? = null

) : Parcelable