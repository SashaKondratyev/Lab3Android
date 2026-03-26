package com.example.lab3android

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class TipAdapter(
    private val context: Context,
    private val tips: List<Tip>
) : RecyclerView.Adapter<TipAdapter.TipViewHolder>() {

    class TipViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cardView: MaterialCardView = itemView as MaterialCardView
        val tvDayNumber: TextView = itemView.findViewById(R.id.tvDayNumber)
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvDescription: TextView = itemView.findViewById(R.id.tvDescription)
        val ivImage: ImageView = itemView.findViewById(R.id.ivImage)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tip, parent, false) as MaterialCardView
        return TipViewHolder(view)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        val tip = tips[position]

        holder.tvDayNumber.text = tip.dayNumber.toString()
        holder.tvTitle.text = tip.title
        holder.tvDescription.text = tip.description
        holder.ivImage.setImageResource(tip.imageResId)

        holder.cardView.setOnClickListener {
            val intent = Intent(context, DetailActivity::class.java).apply {
                putExtra("day_number", tip.dayNumber)
                putExtra("title", tip.title)
                putExtra("full_description", tip.fullDescription)
                putExtra("image_res", tip.imageResId)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount() = tips.size
}