package com.example.listactivity

import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import com.example.listactivity.databinding.FlowerListItemBinding

class FlowerNameAdapter : BaseAdapter {

    lateinit var context: Context
    lateinit var flowerNames: ArrayList<String>

    constructor(context: Context, flowerNames: ArrayList<String>) : super() {
        this.context = context
        this.flowerNames = flowerNames
    }

    override fun getCount(): Int {
        return flowerNames.size
    }

    override fun getItem(position: Int): Any {
        return flowerNames[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup?
    ): View? {
        val binding: FlowerListItemBinding
        val itemView = if (convertView == null) {
            binding = FlowerListItemBinding.inflate(
                LayoutInflater.from(context),
                parent,
                false
            )
            binding.root.tag = binding
            binding.root
        } else {
            binding = convertView.tag as FlowerListItemBinding
            convertView
        }

        binding.flowerName.text = getItem(position) as CharSequence?

        if (position % 2 == 0) {
            binding.flowerName.setBackgroundColor(Color.LTGRAY)
        } else {
            binding.flowerName.setBackgroundColor(Color.parseColor("#99CC00")) // Verde lima como en el guion
        }

        return itemView
    }
}