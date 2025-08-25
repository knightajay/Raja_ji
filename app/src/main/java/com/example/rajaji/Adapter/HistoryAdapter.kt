package com.example.rajaji.Adapter

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.DataSource
import com.bumptech.glide.load.engine.GlideException
import com.bumptech.glide.request.RequestListener
import com.bumptech.glide.request.target.Target
import com.example.rajaji.R
import com.example.rajaji.databinding.HistoryitemBinding


class HistoryAdapter(
    private val context: Context,
    private val addressHistory: MutableList<String>,
    private val imageHistory: MutableList<String>,
    private val nameHistory: MutableList<String>,
    private val priceHistory: MutableList<String>,
    private val isAccepted:MutableList<Boolean>
) : RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val binding = HistoryitemBinding.inflate(LayoutInflater.from(parent.context), parent, false)

        return HistoryViewHolder(binding)
    }



    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = nameHistory.size

    inner class HistoryViewHolder(private val binding: HistoryitemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(position: Int) {
            binding.apply {
                likename.text = nameHistory[position]
                likeprice.text = priceHistory[position]
                adresslike.text = addressHistory[position]
                if(isAccepted[position]==true){
                    OrderStatus.background.setTint(Color.GREEN)
                }
                else{
                    OrderStatus.background.setTint(Color.RED)
                }
                val uriString = imageHistory[position]
                Log.d("Image", "Food URL: $uriString")

                Glide.with(context)
                    .load(uriString)
                    .placeholder(R.drawable.like)
                    .error(R.drawable.banner1)
                    .listener(object : RequestListener<Drawable> {

                        override fun onLoadFailed(
                            e: GlideException?,
                            model: Any?,
                            target: Target<Drawable>,
                            isFirstResource: Boolean
                        ): Boolean {
                            return false
                        }
                        override fun onResourceReady(
                            resource: Drawable,
                            model: Any,
                            target: com.bumptech.glide.request.target.Target<Drawable>?,
                            dataSource: DataSource,
                            isFirstResource: Boolean
                        ): Boolean {
                            return false
                        }
                    })
                    .into(likeimage)
            }
        }
    }
}
