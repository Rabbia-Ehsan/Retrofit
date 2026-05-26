package com.example.retrofit.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.retrofit.DetailsActivity
import com.example.retrofit.databinding.ItemMealBinding
import com.example.retrofit.model.Meal
class MealAdapter :
    RecyclerView.Adapter<MealAdapter.MealViewHolder>() {

    private var meals = emptyList<Meal>()

    inner class MealViewHolder(
        val binding: ItemMealBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MealViewHolder {

        val binding =
            ItemMealBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )

        return MealViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: MealViewHolder,
        position: Int
    ) {

        val meal = meals[position]

        holder.binding.tvMealName.text = meal.strMeal
        holder.binding.tvCategory.text = meal.strCategory

        Glide.with(holder.itemView.context)
            .load(meal.strMealThumb)
            .into(holder.binding.imgMeal)
        // CLICK LISTENER
        holder.itemView.setOnClickListener {
            val intent = Intent(
                holder.itemView.context,
                DetailsActivity::class.java
            )
            intent.putExtra(
                "mealName",
                meal.strMeal
            )
            intent.putExtra(
                "mealImage",
                meal.strMealThumb
            )
            intent.putExtra(
                "mealCategory",
                meal.strCategory
            )
            intent.putExtra(
                "mealInstructions",
                meal.strInstructions
            )
            holder.itemView.context.startActivity(intent)
        }
    }
    override fun getItemCount(): Int {
        return meals.size
    }
    fun setMeals(list: List<Meal>) {
        meals = list
        notifyDataSetChanged()
    }
}
