package com.example.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class NutriData extends AppCompatActivity {

    private LinearLayout dynamicContent;
    private Button btnMealPlans;  // Declare the button here

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nutridata); // Ensure this matches your layout file name

        // Initialize the button
        btnMealPlans = findViewById(R.id.btnMealPlans);  // Bind the button with its ID

        // Navigate to Meal Plans Page when button is clicked
        btnMealPlans.setOnClickListener(v -> {
            // You can pass any extra data if needed, e.g., age group or other preferences
            Intent intent = new Intent(NutriData.this, MealPlanActivity.class);
            startActivity(intent);
        });
    }

    private void showCategoryContent(String category) {
        // Clear previous content
        dynamicContent.removeAllViews();

        // Create new content dynamically based on the category
        TextView categoryContent = new TextView(this);
        String content = getCategoryDetails(category);
        categoryContent.setText(content);
        categoryContent.setTextSize(18);
        categoryContent.setPadding(10, 10, 10, 10);
        dynamicContent.addView(categoryContent);
    }

    private String getCategoryDetails(String category) {
        switch (category) {
            case "Carbohydrates":
                return "Foods high in carbohydrates: Rice, Bread, Potatoes, Pasta, etc.";
            case "Proteins":
                return "Foods rich in proteins: Chicken, Fish, Eggs, Tofu, Legumes, etc.";
            case "Fats":
                return "Healthy fat sources: Avocados, Nuts, Olive oil, Butter, etc.";
            case "Vitamins":
                return "Vitamin-rich foods: Fruits, Vegetables, Leafy greens, etc.";
            case "Minerals":
                return "Mineral-rich foods: Nuts, Seeds, Dairy, etc.";
            case "Water":
                return "Stay hydrated with water, herbal teas, and watery fruits.";
            default:
                return "No details available.";
        }
    }
}
