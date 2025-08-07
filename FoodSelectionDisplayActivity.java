package com.example.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class FoodSelectionDisplayActivity extends AppCompatActivity {

    private TextView tvSelectedItems, tvTotalCalories, tvTotalProtein, tvFoodItemsList;
    private Button btnSubmit;
    private ArrayList<FoodItem> selectedItems;
    private int totalCalories = 0;
    private double totalProtein = 0;
    private String patientID = "12345";  // Sample Patient ID
    private int patientAge = 30;
    private double patientWeight = 70;
    private double patientHeight = 170;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food_selection_display);

        // Initialize views
        tvSelectedItems = findViewById(R.id.tvSelectedItems);
        tvFoodItemsList = findViewById(R.id.tvFoodItemsList);
        tvTotalCalories = findViewById(R.id.tvTotalCalories);
        tvTotalProtein = findViewById(R.id.tvTotalProtein);
        btnSubmit = findViewById(R.id.btnSubmit);

        // Get selected items and calculate total calories and protein
        Intent intent = getIntent();
        selectedItems = intent.getParcelableArrayListExtra("selectedItems");

        if (selectedItems != null && !selectedItems.isEmpty()) {
            StringBuilder selectedFoodText = new StringBuilder();
            for (FoodItem item : selectedItems) {
                selectedFoodText.append(item.getName()).append(" - ")
                        .append(item.getQuantity()).append(" (")
                        .append(item.getCalories()).append(" kcal, ")
                        .append(item.getProtein()).append("g protein)\n");

                totalCalories += item.getCalories();
                totalProtein += item.getProtein();
            }
            tvFoodItemsList.setText(selectedFoodText.toString());
        } else {
            tvFoodItemsList.setText("No items selected");
        }

        // Display calculated totals
        tvTotalCalories.setText("Total Calories: " + totalCalories);
        tvTotalProtein.setText("Total Protein: " + totalProtein + "g");

        // Button click to proceed
        btnSubmit.setOnClickListener(v -> {
            Intent nextActivityIntent = new Intent(FoodSelectionDisplayActivity.this, PieChartActivity.class);
            nextActivityIntent.putExtra("patientID", patientID);
            nextActivityIntent.putExtra("patientAge", patientAge);
            nextActivityIntent.putExtra("patientWeight", patientWeight);
            nextActivityIntent.putExtra("patientHeight", patientHeight);
            nextActivityIntent.putExtra("totalCalories", totalCalories);
            nextActivityIntent.putExtra("totalProtein", totalProtein);
            startActivity(nextActivityIntent);
        });
    }
}
