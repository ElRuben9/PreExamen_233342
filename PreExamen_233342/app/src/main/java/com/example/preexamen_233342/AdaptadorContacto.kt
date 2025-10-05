package com.example.preexamen_233342

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AdaptadorContacto(listaContactos: MutableList<Contacto>, activity: MainActivity) : RecyclerView.Adapter<AdaptadorContacto.ViewHolder>(){
    var contactos : MutableList<Contacto> = ArrayList()
    lateinit var context : Context



    fun RecyclerViewAdapter(contactos: MutableList<Contacto>, context: Context){
       this.contactos = contactos
        this.context = context

    }
    class ViewHolder(view : View): RecyclerView.ViewHolder(view){
     val nombre: TextView
     val numero: TextView

     init {
         nombre = view.findViewById(R.id.tvNombre)
         numero = view.findViewById(R.id.tvNumero)
     }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_persona, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
       holder.nombre.text = contactos[position].nombre
        holder.numero.text = contactos[position].numero
    }

    override fun getItemCount(): Int {
        return contactos.size
    }



}