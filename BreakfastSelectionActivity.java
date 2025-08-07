package com.example.app;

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

public class BreakfastSelectionActivity extends AppCompatActivity {

    private ArrayList<FoodItem> foodItems;
    private ArrayList<FoodItem> selectedBreakfastItems;
    private TextView tvSelectedItems;
    private Button btnRemoveItem;
    private ListView listViewBreakfast;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_breakfast_selection);

        // Initializing UI elements
        tvSelectedItems = findViewById(R.id.tvSelectedItems);
        btnRemoveItem = findViewById(R.id.btnRemoveItem);
        listViewBreakfast = findViewById(R.id.listViewBreakfast);

        selectedBreakfastItems = new ArrayList<>();
        foodItems = new ArrayList<>();

        // Adding Breakfast Items with Calories and Protein
        foodItems.add(new FoodItem("Idli / இட்லி", "2 pieces", 150, 3));
        foodItems.add(new FoodItem("Dosa / தோசை", "1 medium", 120, 2.5));
        foodItems.add(new FoodItem("Upma / உப்புமா", "1 cup", 250, 4));
        foodItems.add(new FoodItem("Pongal / பொங்கல்", "1 cup", 200, 5));
        foodItems.add(new FoodItem("Vada / வடை", "1 piece", 150, 3));
        foodItems.add(new FoodItem("Appam / ஆப்பம்", "2 pieces", 160, 4));
        foodItems.add(new FoodItem("Poori / பூரி", "2 pieces", 250, 5));
        foodItems.add(new FoodItem("Rava Kichadi / ரவை கிச்சடி", "1 cup", 300, 6));
        foodItems.add(new FoodItem("Paniyaram / பணியாரம்", "3 pieces", 200, 3));
        foodItems.add(new FoodItem("Adai / அடை", "1 piece", 150, 4));

        // ListView Setup
        ArrayAdapter<FoodItem> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, foodItems);
        listViewBreakfast.setAdapter(adapter);

        listViewBreakfast.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                FoodItem selectedItem = foodItems.get(position);
                selectedBreakfastItems.add(selectedItem);
                updateSelectedItemsDisplay();
                Toast.makeText(BreakfastSelectionActivity.this, selectedItem.getName() + " added!", Toast.LENGTH_SHORT).show();
            }
        });

        // Remove the last added item
        btnRemoveItem.setOnClickListener(v -> {
            if (!selectedBreakfastItems.isEmpty()) {
                FoodItem removedItem = selectedBreakfastItems.remove(selectedBreakfastItems.size() - 1);
                updateSelectedItemsDisplay();
                Toast.makeText(BreakfastSelectionActivity.this, removedItem.getName() + " removed!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateSelectedItemsDisplay() {
        StringBuilder displayText = new StringBuilder("Selected Items:\n");
        for (FoodItem item : selectedBreakfastItems) {
            displayText.append(item.getName()).append(" - ").append(item.getQuantity())
                    .append(" (").append(item.getCalories()).append(" kcal, ")
                    .append(item.getProtein()).append("g protein)\n");
        }
        tvSelectedItems.setText(displayText.toString());
    }
}
