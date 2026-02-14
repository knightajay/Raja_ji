package com.example.rajaji.Adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.rajaji.DetailActvity
import com.example.rajaji.R
import com.example.rajaji.model.Banddata

class BandItemAdapter(var nList: List<Banddata>, private val context: Context) :
    RecyclerView.Adapter<BandItemAdapter.Bandholder>() {

    inner class Bandholder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val bandpic: ImageView = itemView.findViewById(R.id.bandpicimage)
        val banname: TextView = itemView.findViewById(R.id.namee)
        val bandaddres: TextView = itemView.findViewById(R.id.addres)
        val bandrating: TextView = itemView.findViewById(R.id.ratting)
        val price: TextView = itemView.findViewById(R.id.pricee)

    }

    fun setFilteredList(nList: List<Banddata>) {
        this.nList = nList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Bandholder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.banditem, parent, false)
        return Bandholder(view)
    }

    override fun getItemCount(): Int {
        return nList.size
    }

    override fun onBindViewHolder(holder: Bandholder, position: Int) {
        val B = nList[position]
        Glide.with(context)
            .load(B.image) // Fixed: Added 'B.'
            .placeholder(R.drawable.like)
            .error(R.drawable.banner1)
            .into(holder.bandpic)
        
        holder.banname.text = B.companyname // Fixed: Added 'B.'
        holder.bandaddres.text = B.companyAdress // Fixed: Added 'B.'
        holder.bandrating.text = B.rating // Fixed: Added 'B.'
        holder.price.text = B.price // Fixed: Added 'B.'
        
        holder.itemView.setOnClickListener {
            val intent = Intent(context, DetailActvity::class.java).apply {
                putExtra("location", B.companyAdress)
                putExtra("price", B.price)
                putExtra("name" ,B.companyname)
                putExtra("rating", B.rating)
                putExtra("image", B.image)
            }
            context.startActivity(intent)
        }
    }
}