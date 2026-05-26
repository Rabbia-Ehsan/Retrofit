package com.example.retrofit

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.retrofit.databinding.ActivityDetailsBinding

class DetailsActivity : AppCompatActivity() {

    private lateinit var binding:
            ActivityDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        binding =
            ActivityDetailsBinding.inflate(layoutInflater)

        setContentView(binding.root)

        val name = intent.getStringExtra("mealName")

        val image = intent.getStringExtra("mealImage")

        val category = intent.getStringExtra("mealCategory")

        val instructions =
            intent.getStringExtra("mealInstructions")

        binding.tvMealName.text = name

        binding.tvCategory.text = category

        binding.tvInstructions.text = instructions

        Glide.with(this)
            .load(image)
            .into(binding.imgMeal)
    }
}