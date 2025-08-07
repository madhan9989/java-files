package com.example.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class FoodListActivity extends AppCompatActivity {

    private TextView categoryTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food_list);  // Ensure this is correct!

        categoryTextView = findViewById(R.id.categoryTextView);

        // Retrieve the food category from the Intent
        Intent intent = getIntent();
        String foodCategory = intent.getStringExtra("foodCategory");

        // Display the food category
        if (foodCategory != null) {
            categoryTextView.setText("Selected Category: " + foodCategory);
        }
    }
}
