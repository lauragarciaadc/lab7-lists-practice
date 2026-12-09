package com.example.listactivity // Ajusta esto si tu paquete tiene otro nombre

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.listactivity.databinding.ActivityListBinding

class ListActivity : AppCompatActivity() {

    private val listOfFlowers = ArrayList<String>()
    private lateinit var binding: ActivityListBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initFlowerList()
        val flowerAdapter = FlowerNameAdapter(context = this, flowerNames = listOfFlowers)
        binding.flowerList.adapter = flowerAdapter
    }

    private fun initFlowerList() {
        listOfFlowers.add("Rose")
        listOfFlowers.add("Tulip")
        listOfFlowers.add("Daisy")
    }
}