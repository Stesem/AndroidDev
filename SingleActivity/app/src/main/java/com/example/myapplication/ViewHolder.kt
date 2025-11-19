package com.example.myapplication

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

data class Item(
    val title: String,
    val subtitle: String,
    val image: Int
)

class viewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

    val image: ImageView = itemView.findViewById(R.id.itemImage)
    val title: TextView = itemView.findViewById(R.id.title)
    val subtitle: TextView = itemView.findViewById(R.id.subtitle)

    fun bind(item: Item) {
        image.setImageResource(item.image)
        title.text = item.title
        subtitle.text = item.subtitle
    }
}