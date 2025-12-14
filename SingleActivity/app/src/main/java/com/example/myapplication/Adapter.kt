package com.example.myapplication

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class Adapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    private val itemList = mutableListOf<RecyclerData>()

    companion object {
        private const val TYPE_TITLE = 0
        private const val TYPE_CHARACTER = 1
    }

    override fun getItemViewType(position: Int): Int {
        return when (itemList[position]) {
            is RecyclerData.Title -> TYPE_TITLE
            is RecyclerData.CharacterItem -> TYPE_CHARACTER
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            TYPE_TITLE -> {
                val view = LayoutInflater.from(parent.context)
                    .inflate(R.layout.item_title_section, parent, false)
                TitleViewHolder(view)
            }
            TYPE_CHARACTER -> {
                val view = LayoutInflater.from(parent.context)
                    .inflate(R.layout.list_item, parent, false)
                CharacterViewHolder(view)
            }
            else -> throw IllegalArgumentException("Invalid view type")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = itemList[position]) {
            is RecyclerData.Title -> (holder as TitleViewHolder).bind(item)
            is RecyclerData.CharacterItem -> (holder as CharacterViewHolder).bind(item)
        }
    }

    override fun getItemCount(): Int = itemList.size

    @SuppressLint("NotifyDataSetChanged")
    fun setItems(items: List<RecyclerData>) {
        itemList.clear()
        itemList.addAll(items)
        notifyDataSetChanged()
        println("Adapter: установлено ${itemList.size} элементов")
    }
}