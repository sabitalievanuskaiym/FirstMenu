package com.geeks.nuskaiym_hw26;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements CategoryAdapter.OnCategoryClickListener {

    private RecyclerView categoriesRecyclerView;
    private RecyclerView foodRecyclerView;
    private CategoryAdapter categoryAdapter;
    private FoodAdapter foodAdapter;
    private List<Category> categories;
    private List<FoodItem> allFoodItems;
    private List<FoodItem> displayedFoodItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupCategories();
        setupFoodItems();
        setupRecyclerViews();
    }

    private void initViews() {
        categoriesRecyclerView = findViewById(R.id.categories_recycler_view);
        foodRecyclerView = findViewById(R.id.food_recycler_view);
    }

    private void setupCategories() {
        categories = new ArrayList<>();
        categories.add(new Category("Burgers", R.drawable.ic_burger, false));
        categories.add(new Category("Pizza", R.drawable.ic_pizza, false));
        categories.add(new Category("Chicken", R.drawable.ic_chicken, false));
        categories.add(new Category("Salad", R.drawable.ic_salad, false));
        categories.add(new Category("Drinks", R.drawable.ic_drink, false));
    }

    private void setupFoodItems() {
        allFoodItems = new ArrayList<>();
        
        // Burgers
        allFoodItems.add(new FoodItem("Salad Burger", "$12", R.drawable.burger_sample, 4.0f, "Burgers"));
        allFoodItems.add(new FoodItem("Chicken Burger", "$15", R.drawable.burger_sample, 4.0f, "Burgers"));
        allFoodItems.add(new FoodItem("Beef Burger", "$18", R.drawable.burger_sample, 4.5f, "Burgers"));
        allFoodItems.add(new FoodItem("Veggie Burger", "$10", R.drawable.burger_sample, 3.5f, "Burgers"));
        allFoodItems.add(new FoodItem("Fish Burger", "$14", R.drawable.burger_sample, 4.2f, "Burgers"));
        allFoodItems.add(new FoodItem("Cheese Burger", "$13", R.drawable.burger_sample, 4.8f, "Burgers"));
        
        // Pizza
        allFoodItems.add(new FoodItem("Margherita Pizza", "$16", R.drawable.burger_sample, 4.3f, "Pizza"));
        allFoodItems.add(new FoodItem("Pepperoni Pizza", "$18", R.drawable.burger_sample, 4.5f, "Pizza"));
        allFoodItems.add(new FoodItem("BBQ Chicken Pizza", "$20", R.drawable.burger_sample, 4.7f, "Pizza"));
        allFoodItems.add(new FoodItem("Veggie Pizza", "$14", R.drawable.burger_sample, 4.1f, "Pizza"));
        
        // Chicken
        allFoodItems.add(new FoodItem("Grilled Chicken", "$14", R.drawable.burger_sample, 4.2f, "Chicken"));
        allFoodItems.add(new FoodItem("Fried Chicken", "$16", R.drawable.burger_sample, 4.4f, "Chicken"));
        allFoodItems.add(new FoodItem("Chicken Wings", "$12", R.drawable.burger_sample, 4.0f, "Chicken"));
        
        // Salad
        allFoodItems.add(new FoodItem("Caesar Salad", "$10", R.drawable.burger_sample, 4.1f, "Salad"));
        allFoodItems.add(new FoodItem("Greek Salad", "$11", R.drawable.burger_sample, 4.3f, "Salad"));
        allFoodItems.add(new FoodItem("Chicken Salad", "$13", R.drawable.burger_sample, 4.2f, "Salad"));
        
        // Drinks
        allFoodItems.add(new FoodItem("Coca Cola", "$3", R.drawable.burger_sample, 3.8f, "Drinks"));
        allFoodItems.add(new FoodItem("Orange Juice", "$4", R.drawable.burger_sample, 4.0f, "Drinks"));
        allFoodItems.add(new FoodItem("Coffee", "$5", R.drawable.burger_sample, 4.2f, "Drinks"));
        
        // Initially show all items
        displayedFoodItems = new ArrayList<>(allFoodItems);
    }

    private void setupRecyclerViews() {
        // Categories RecyclerView
        categoryAdapter = new CategoryAdapter(categories, this);
        LinearLayoutManager categoryLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        categoriesRecyclerView.setLayoutManager(categoryLayoutManager);
        categoriesRecyclerView.setAdapter(categoryAdapter);

        // Food Items RecyclerView
        foodAdapter = new FoodAdapter(displayedFoodItems);
        LinearLayoutManager foodLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        foodRecyclerView.setLayoutManager(foodLayoutManager);
        foodRecyclerView.setAdapter(foodAdapter);
    }

    @Override
    public void onCategoryClick(int position) {
        // Toggle selection for clicked category
        Category clickedCategory = categories.get(position);
        clickedCategory.setSelected(!clickedCategory.isSelected());
        
        // Update only the specific item that changed
        categoryAdapter.notifyItemChanged(position);
        
        // Filter food items based on selected categories
        filterFoodItems();
    }
    
    private void filterFoodItems() {
        displayedFoodItems.clear();
        
        // Get selected categories
        List<String> selectedCategories = new ArrayList<>();
        for (Category category : categories) {
            if (category.isSelected()) {
                selectedCategories.add(category.getName());
            }
        }
        
        // If no categories are selected, show all items
        if (selectedCategories.isEmpty()) {
            displayedFoodItems.addAll(allFoodItems);
        } else {
            // Filter items by selected categories
            for (FoodItem item : allFoodItems) {
                if (selectedCategories.contains(item.getCategory())) {
                    displayedFoodItems.add(item);
                }
            }
        }
        
        // Update the adapter
        foodAdapter.notifyDataSetChanged();
    }
}