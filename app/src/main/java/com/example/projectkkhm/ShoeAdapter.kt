package com.example.projectkkhm

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.projectkkhm.databinding.ItemShoeBinding


class ShoeAdapter(
    private var shoes: MutableList<Shoe>
) : RecyclerView.Adapter<ShoeAdapter.ShoeViewHolder>() {

    inner class ShoeViewHolder(private val binding: ItemShoeBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(shoe: Shoe) {
            binding.shoeName.text = shoe.name
            // 이미지 리소스도 같이 바인딩
            binding.shoeImage.setImageResource(shoe.imageResId)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ShoeViewHolder {
        val binding = ItemShoeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ShoeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ShoeViewHolder, position: Int) {
        holder.bind(shoes[position])
    }

    override fun getItemCount(): Int = shoes.size

    fun addFirst(shoe: Shoe) {
        shoes.add(0, shoe)
        notifyItemInserted(0)
    }
}