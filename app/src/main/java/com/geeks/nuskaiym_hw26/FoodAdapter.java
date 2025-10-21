package com.geeks.nuskaiym_hw26;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class FoodAdapter extends RecyclerView.Adapter<FoodAdapter.FoodViewHolder> {
    private List<FoodItem> foodItems;

    public FoodAdapter(List<FoodItem> foodItems) {
        this.foodItems = foodItems;
    }

    @NonNull
    @Override
    public FoodViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_food, parent, false);
        return new FoodViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FoodViewHolder holder, int position) {
        FoodItem foodItem = foodItems.get(position);
        holder.bind(foodItem);
    }

    @Override
    public int getItemCount() {
        return foodItems.size();
    }

    class FoodViewHolder extends RecyclerView.ViewHolder {
        private ImageView foodImageView;
        private TextView nameTextView;
        private TextView priceTextView;
        private LinearLayout starsContainer;

        public FoodViewHolder(@NonNull View itemView) {
            super(itemView);
            foodImageView = itemView.findViewById(R.id.food_image);
            nameTextView = itemView.findViewById(R.id.food_name);
            priceTextView = itemView.findViewById(R.id.food_price);
            starsContainer = itemView.findViewById(R.id.stars_container);
        }

        public void bind(FoodItem foodItem) {
            foodImageView.setImageResource(foodItem.getImage());
            nameTextView.setText(foodItem.getName());
            priceTextView.setText(foodItem.getPrice());
            
            // Update stars based on rating
            updateStars(foodItem.getRating());
        }
        
        private void updateStars(float rating) {
            starsContainer.removeAllViews();
            
            for (int i = 1; i <= 5; i++) {
                ImageView star = new ImageView(itemView.getContext());
                star.setLayoutParams(new LinearLayout.LayoutParams(24, 24));
                star.setPadding(2, 0, 2, 0);
                
                if (i <= rating) {
                    star.setImageResource(R.drawable.ic_star_filled);
                } else {
                    star.setImageResource(R.drawable.ic_star_outline);
                }
                
                starsContainer.addView(star);
            }
        }
    }
}
