package com.davidtobar.evaluacion3_iot.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.davidtobar.evaluacion3_iot.R
import com.davidtobar.evaluacion3_iot.model.Noticia
import java.text.SimpleDateFormat
import java.util.Locale

class NoticiasAdapter(
    private val noticias: List<Noticia>,
    private val onClick: (Noticia) -> Unit
) : RecyclerView.Adapter<NoticiasAdapter.NoticiaViewHolder>() {

    inner class NoticiaViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val txtTituloItem: TextView = v.findViewById(R.id.txtTituloItem)
        val txtResumenItem: TextView = v.findViewById(R.id.txtResumenItem)
        val txtFechaItem: TextView = v.findViewById(R.id.txtFechaItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoticiaViewHolder {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_noticia, parent, false)
        return NoticiaViewHolder(v)
    }

    override fun onBindViewHolder(holder: NoticiaViewHolder, position: Int) {
        val noticia = noticias[position]
        holder.txtTituloItem.text = noticia.titulo
        holder.txtResumenItem.text = noticia.resumen

        val fechaTxt = noticia.fecha?.toDate()?.let {
            val sdf = SimpleDateFormat("dd-MM-yyyy HH:mm", Locale.getDefault())
            sdf.format(it)
        } ?: ""

        holder.txtFechaItem.text = fechaTxt

        holder.itemView.setOnClickListener { onClick(noticia) }
    }

    override fun getItemCount(): Int = noticias.size
}
