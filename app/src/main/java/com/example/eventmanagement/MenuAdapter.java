package com.example.eventmanagement;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MenuAdapter extends RecyclerView.Adapter<MenuAdapter.FoodViewHolder> {

    private final List<MenuItem> menuItems;  // List of FoodItem

    public MenuAdapter(List<MenuItem> menuItems) {
        this.menuItems = menuItems;  // Initialize with food item list
    }

    @NonNull
    @Override
    public FoodViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the layout for each food item
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.menu_list_item, parent, false);
        return new FoodViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull FoodViewHolder holder, int position) {
        MenuItem foodItem = menuItems.get(position);  // Get the food item at this position
        holder.foodName.setText(foodItem.getName());  // Set the food item name
        holder.foodDescription.setText(foodItem.getDescription());  // Set the food item description
        holder.foodPrice.setText(String.format("$%.2f", foodItem.getPrice()));  // Set the price, formatted
    }

    @Override
    public int getItemCount() {
        return menuItems.size();  // Return the total number of food items
    }

    public static class FoodViewHolder extends RecyclerView.ViewHolder {
        TextView foodName;
        TextView foodDescription;
        TextView foodPrice;

        public FoodViewHolder(@NonNull View itemView) {
            super(itemView);
            foodName = itemView.findViewById(R.id.foodName);  // Find the TextView for food name
            foodDescription = itemView.findViewById(R.id.foodDescription);  // Find the TextView for food description
            foodPrice = itemView.findViewById(R.id.foodPrice);  // Find the TextView for food price
        }
    }
}
