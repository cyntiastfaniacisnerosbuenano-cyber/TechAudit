package com.abudsystem.techaudit.adapter
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

import com.abudsystem.techaudit.model.AuditStatus
import com.abudsystem.techaudit.model.AuditItem

// ESte modelo nos permite comunicar nuestro modelo con la vista
class AuditAdapter (
    private val listaAuditoria: List<AuditItem>,
    private val onItemSelected: (AuditItem) -> Unit

): RecyclerView.Adapter<AuditAdapter.AuditViewHolder>() {

}