package com.example.app;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class FoodCategoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food_category);

        // Get category from intent
        String category = getIntent().getStringExtra("category");

        // Display category title
        TextView textViewTitle = findViewById(R.id.textViewTitle);
        textViewTitle.setText("Foods Rich in " + category);
    }
}
