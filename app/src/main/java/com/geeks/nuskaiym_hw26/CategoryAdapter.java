package com.geeks.nuskaiym_hw26;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder> {

    private final List<Category> categories;
    private final OnCategoryClickListener listener;

    public interface OnCategoryClickListener {
        void onCategoryClick(int position);
    }

    public CategoryAdapter(List<Category> categories, OnCategoryClickListener listener) {
        this.categories = categories;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_category, parent, false);
        return new CategoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryViewHolder holder, int position) {
        holder.bind(categories.get(position));
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    class CategoryViewHolder extends RecyclerView.ViewHolder {
        private final ImageView iconImageView;
        private final TextView nameTextView;

        CategoryViewHolder(@NonNull View itemView) {
            super(itemView);
            iconImageView = itemView.findViewById(R.id.category_icon);
            nameTextView  = itemView.findViewById(R.id.category_name);

            itemView.setOnClickListener(v -> {
                if (listener == null) return;
                int pos = getBindingAdapterPosition();
                if (pos == RecyclerView.NO_POSITION) return;
                listener.onCategoryClick(pos);
            });
        }

        void bind(Category category) {
            iconImageView.setImageResource(category.getIcon());
            nameTextView.setText(category.getName());

            // Сбрасываем прошлые фильтры на всякий
            iconImageView.clearColorFilter();

            if (category.isSelected()) {
                // КРАСНЫЙ фон + белые иконка/текст
                itemView.setBackgroundResource(R.drawable.category_selected_bg);
                int white = ContextCompat.getColor(itemView.getContext(), R.color.white);
                nameTextView.setTextColor(white);
                iconImageView.setColorFilter(white);
            } else {
                // БЕЛЫЙ фон + чёрные иконка/текст
                itemView.setBackgroundResource(R.drawable.category_unselected_bg);
                int black = ContextCompat.getColor(itemView.getContext(), R.color.black);
                nameTextView.setTextColor(black);
                iconImageView.setColorFilter(black);
            }
        }
    }
}