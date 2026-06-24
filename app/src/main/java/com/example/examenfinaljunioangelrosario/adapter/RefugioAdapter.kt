package com.example.examenfinaljunioangelrosario.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.examenfinaljunioangelrosario.Model.Refugio
import com.example.examenfinaljunioangelrosario.R
import com.example.examenfinaljunioangelrosario.databinding.ItemRefugioBinding

class RefugioAdapter (private var listaRefugios: List<Refugio>,
private val onItemClick: (Refugio) -> Unit): RecyclerView.Adapter<RefugioAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemRefugioBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup,viewType: Int): ViewHolder {
        val vista= ItemRefugioBinding.inflate(LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(vista)
    }

    override fun onBindViewHolder(holder: RefugioAdapter.ViewHolder, position: Int) {
        val item=listaRefugios[position]
        holder.binding.apply {
            imageRefugio.setImageResource(R.drawable.ic_launcher_background)
            tvNombreRefugio.text=item.nombre
            tvTipoRefugio.text=item.tipo
            tvOcupacion.text=item.ocupacionActual.toString()
            tvAforoMaximo.text=item.aforoMaximo.toString()
            tvEstado.text=item.abierto.toString()
        }
        onItemClick(item)
    }

    override fun getItemCount(): Int =listaRefugios.size

}