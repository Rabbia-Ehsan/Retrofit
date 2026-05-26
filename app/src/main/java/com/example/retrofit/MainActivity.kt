package com.example.retrofit

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.retrofit.adapter.MealAdapter
import com.example.retrofit.databinding.ActivityMainBinding
import com.example.retrofit.viewmodel.MealViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding:
            ActivityMainBinding
    private lateinit var adapter:
            MealAdapter

    private val viewModel:
            MealViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        binding =
            ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        setupRecyclerView()

        viewModel.meals.observe(this) {

            adapter.setMeals(it)
        }

        binding.btnSearch.setOnClickListener {

            val query =
                binding.etSearch.text.toString()

            if (query.isNotEmpty()) {

                viewModel.searchMeals(query)
            }
        }
    }

    private fun setupRecyclerView() {

        adapter = MealAdapter()

        binding.recyclerView.layoutManager =
            LinearLayoutManager(this)

        binding.recyclerView.adapter =
            adapter
    }
}