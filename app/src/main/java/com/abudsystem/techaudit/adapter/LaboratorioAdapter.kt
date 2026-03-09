package com.abudsystem.techaudit.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.abudsystem.techaudit.databinding.ItemAuditBinding
import com.abudsystem.techaudit.model.Laboratorio

class LaboratorioAdapter(
    private val listaLaboratorios: MutableList<Laboratorio>,
    private val onItemSelected: (Laboratorio) -> Unit
) : RecyclerView.Adapter<LaboratorioAdapter.LaboratorioViewHolder>() {

    inner class LaboratorioViewHolder(val binding: ItemAuditBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LaboratorioViewHolder {
        val binding = ItemAuditBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return LaboratorioViewHolder(binding)
    }

    override fun getItemCount(): Int = listaLaboratorios.size

    fun actualizarLista(nuevaLista: List<Laboratorio>) {
        listaLaboratorios.clear()
        listaLaboratorios.addAll(nuevaLista)
        notifyDataSetChanged()
    }

    override fun onBindViewHolder(holder: LaboratorioViewHolder, position: Int) {
        val item = listaLaboratorios[position]

        holder.binding.tvNombreEquipo.text = item.nombre
        holder.binding.tvUbicacion.text = item.edificio
        holder.binding.tvEstadoLabel.text = "LAB"
        holder.binding.viewStatusColor.setBackgroundColor(android.graphics.Color.parseColor("#3F51B5"))
        holder.binding.tvEstadoLabel.setTextColor(android.graphics.Color.parseColor("#3F51B5"))

        holder.itemView.setOnClickListener {
            onItemSelected(item)
        }
    }
}