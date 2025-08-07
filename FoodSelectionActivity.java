package com.example.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class FoodSelectionActivity extends AppCompatActivity {

    private ArrayList<FoodItem> foodItems;
    private ArrayList<FoodItem> selectedItems;
    private TextView tvSelectedItems;
    private Button btnRemoveItem, btnBreakfast, btnLunch, btnDinner, btnSnacks, btnDrinks, btnSubmit;
    private ListView listViewFoodItems;
    private ArrayAdapter<FoodItem> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food_selection);

        tvSelectedItems = findViewById(R.id.tvSelectedItems);
        btnRemoveItem = findViewById(R.id.btnRemoveItem);
        listViewFoodItems = findViewById(R.id.listViewFoodItems);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnBreakfast = findViewById(R.id.btnBreakfast);
        btnLunch = findViewById(R.id.btnLunch);
        btnDinner = findViewById(R.id.btnDinner);
        btnSnacks = findViewById(R.id.btnSnacks);
        btnDrinks = findViewById(R.id.btnDrinks);

        selectedItems = new ArrayList<>();
        foodItems = new ArrayList<>();

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, foodItems);
        listViewFoodItems.setAdapter(adapter);

        listViewFoodItems.setOnItemClickListener((parent, view, position, id) -> {
            FoodItem selectedItem = foodItems.get(position);
            selectedItems.add(selectedItem);
            updateSelectedItemsDisplay();
            Toast.makeText(FoodSelectionActivity.this, selectedItem.getName() + " added!", Toast.LENGTH_SHORT).show();
        });

        btnRemoveItem.setOnClickListener(v -> {
            if (!selectedItems.isEmpty()) {
                FoodItem removedItem = selectedItems.remove(selectedItems.size() - 1);
                updateSelectedItemsDisplay();
                Toast.makeText(FoodSelectionActivity.this, removedItem.getName() + " removed!", Toast.LENGTH_SHORT).show();
            }
        });

        // Set click listeners for all meal buttons
        btnBreakfast.setOnClickListener(v -> loadFoodItems("breakfast"));
        btnLunch.setOnClickListener(v -> loadFoodItems("lunch"));
        btnDinner.setOnClickListener(v -> loadFoodItems("dinner"));
        btnSnacks.setOnClickListener(v -> loadFoodItems("snacks"));
        btnDrinks.setOnClickListener(v -> loadFoodItems("drinks"));

        // Submit button functionality
        btnSubmit.setOnClickListener(v -> {
            // Calculate total calories and protein
            int totalCalories = 0;
            int totalProtein = 0;

            for (FoodItem item : selectedItems) {
                totalCalories += item.getCalories();
                totalProtein += item.getProtein();
            }

            // Create an intent to go to the next activity
            Intent intent = new Intent(FoodSelectionActivity.this, FoodSelectionDisplayActivity.class);
            // Pass selected items, total calories, and protein as extras
            intent.putParcelableArrayListExtra("selectedItems", selectedItems);
            intent.putExtra("totalCalories", totalCalories);
            intent.putExtra("totalProtein", totalProtein);

            startActivity(intent);
        });
    }

    private void loadFoodItems(String mealType) {
        foodItems.clear();

        switch (mealType) {
            case "breakfast":
                foodItems.add(new FoodItem("Idli", "2 pieces", 150, 3));
                foodItems.add(new FoodItem("Dosa", "1 medium", 120, 2.5));
                foodItems.add(new FoodItem("Upma", "1 cup", 180, 4));
                foodItems.add(new FoodItem("Poha", "1 cup", 130, 2));
                foodItems.add(new FoodItem("Paratha", "1 piece", 210, 5));
                foodItems.add(new FoodItem("Omelette", "1 egg", 100, 6));
                foodItems.add(new FoodItem("Bread Butter", "2 slices", 200, 2));
                foodItems.add(new FoodItem("Smoothie", "1 glass", 180, 4));
                foodItems.add(new FoodItem("Pancakes", "2 pieces", 250, 6));
                foodItems.add(new FoodItem("Fruit Salad", "1 bowl", 120, 2));
                foodItems.add(new FoodItem("Muesli", "1 cup", 180, 4));
                foodItems.add(new FoodItem("Cereal", "1 bowl", 150, 3));
                foodItems.add(new FoodItem("Boiled Eggs", "2 eggs", 140, 12));
                foodItems.add(new FoodItem("Bagel", "1 piece", 250, 8));
                foodItems.add(new FoodItem("Yogurt", "1 cup", 180, 5));
                break;

            case "lunch":
                foodItems.add(new FoodItem("Rice", "1 cup", 200, 4));
                foodItems.add(new FoodItem("Dal", "1 cup", 150, 6));
                foodItems.add(new FoodItem("Roti", "1 piece", 100, 3));
                foodItems.add(new FoodItem("Paneer Curry", "1 bowl", 250, 10));
                foodItems.add(new FoodItem("Chicken Curry", "1 bowl", 300, 15));
                foodItems.add(new FoodItem("Salad", "1 plate", 80, 2));
                foodItems.add(new FoodItem("Curd", "1 cup", 150, 5));
                foodItems.add(new FoodItem("Chapati", "2 pieces", 180, 5));
                foodItems.add(new FoodItem("Methi Thepla", "2 pieces", 220, 6));
                foodItems.add(new FoodItem("Vegetable Pulao", "1 cup", 250, 6));
                foodItems.add(new FoodItem("Chicken Biryani", "1 plate", 350, 25));
                foodItems.add(new FoodItem("Sambar", "1 cup", 180, 6));
                foodItems.add(new FoodItem("Raita", "1 cup", 120, 3));
                foodItems.add(new FoodItem("Pulao", "1 bowl", 220, 5));
                foodItems.add(new FoodItem("Papad", "1 piece", 30, 1));
                break;

            case "dinner":
                foodItems.add(new FoodItem("Chapati", "2 pieces", 180, 6));
                foodItems.add(new FoodItem("Vegetable Curry", "1 bowl", 200, 8));
                foodItems.add(new FoodItem("Fish Curry", "1 bowl", 280, 20));
                foodItems.add(new FoodItem("Rice", "1 cup", 200, 4));
                foodItems.add(new FoodItem("Dal Tadka", "1 cup", 190, 9));
                foodItems.add(new FoodItem("Green Salad", "1 plate", 60, 1.5));
                foodItems.add(new FoodItem("Paneer Butter Masala", "1 bowl", 300, 12));
                foodItems.add(new FoodItem("Lentil Soup", "1 bowl", 150, 9));
                foodItems.add(new FoodItem("Pasta", "1 plate", 350, 10));
                foodItems.add(new FoodItem("Chicken Stir Fry", "1 plate", 250, 30));
                foodItems.add(new FoodItem("Fruit Chaat", "1 bowl", 150, 2));
                foodItems.add(new FoodItem("Roti", "1 piece", 100, 3));
                foodItems.add(new FoodItem("Samosa", "1 piece", 150, 5));
                foodItems.add(new FoodItem("Veg Burger", "1 piece", 280, 6));
                foodItems.add(new FoodItem("Steamed Rice", "1 cup", 180, 4));
                break;

            case "snacks":
                foodItems.add(new FoodItem("Samosa", "1 piece", 150, 4));
                foodItems.add(new FoodItem("Bhel Puri", "1 plate", 180, 5));
                foodItems.add(new FoodItem("Chips", "1 packet", 250, 3));
                foodItems.add(new FoodItem("Nuts", "1 handful", 200, 7));
                foodItems.add(new FoodItem("Fruit Salad", "1 bowl", 120, 2));
                foodItems.add(new FoodItem("Dhokla", "2 pieces", 120, 5));
                foodItems.add(new FoodItem("Pakoda", "1 plate", 200, 6));
                foodItems.add(new FoodItem("Chutney Sandwich", "2 pieces", 250, 5));
                foodItems.add(new FoodItem("Paneer Tikka", "1 serving", 280, 15));
                foodItems.add(new FoodItem("Veg Rolls", "2 pieces", 300, 12));
                foodItems.add(new FoodItem("Popcorn", "1 packet", 100, 3));
                foodItems.add(new FoodItem("Bread Pizza", "2 pieces", 220, 8));
                foodItems.add(new FoodItem("French Fries", "1 plate", 350, 4));
                foodItems.add(new FoodItem("Puff", "1 piece", 150, 4));
                foodItems.add(new FoodItem("Toast", "2 slices", 180, 5));
                break;

            case "drinks":
                foodItems.add(new FoodItem("Milk", "1 glass", 150, 8));
                foodItems.add(new FoodItem("Tea", "1 cup", 50, 1));
                foodItems.add(new FoodItem("Coffee", "1 cup", 80, 2));
                foodItems.add(new FoodItem("Fruit Juice", "1 glass", 120, 2));
                foodItems.add(new FoodItem("Smoothie", "1 glass", 180, 4));
                foodItems.add(new FoodItem("Protein Shake", "1 glass", 300, 20));
                foodItems.add(new FoodItem("Lemonade", "1 glass", 90, 1));
                foodItems.add(new FoodItem("Green Tea", "1 cup", 30, 0));
                foodItems.add(new FoodItem("Coconut Water", "1 glass", 50, 1));
                foodItems.add(new FoodItem("Cold Coffee", "1 cup", 150, 4));
                foodItems.add(new FoodItem("Iced Tea", "1 glass", 80, 2));
                foodItems.add(new FoodItem("Herbal Tea", "1 cup", 25, 0));
                foodItems.add(new FoodItem("Orange Juice", "1 glass", 120, 1));
                foodItems.add(new FoodItem("Milkshake", "1 glass", 250, 8));
                foodItems.add(new FoodItem("Buttermilk", "1 glass", 70, 3));
                break;
        }

        adapter.notifyDataSetChanged();
    }

    private void updateSelectedItemsDisplay() {
        StringBuilder displayText = new StringBuilder("Selected Items:\n");
        for (FoodItem item : selectedItems) {
            displayText.append(item.getName()).append(" - ").append(item.getQuantity())
                    .append(" (").append(item.getCalories()).append(" kcal, ")
                    .append(item.getProtein()).append("g protein)\n");
        }
        tvSelectedItems.setText(displayText.toString());
    }
}
