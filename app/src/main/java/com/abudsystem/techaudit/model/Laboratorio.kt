package com.abudsystem.techaudit.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Entity(tableName = "laboratorios")
@Parcelize
data class Laboratorio(

    @PrimaryKey
    val id: String,

    val nombre: String,

    val edificio: String

) : Parcelable
