package com.example.app;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PatientResultActivity extends AppCompatActivity {

    EditText etTotalCalories, etTotalProtein;
    Button btnSubmit;
    TextView tvFoodSuggestions;

    // Food items with protein per unit (grams) and calories per unit
    private static final FoodItem[] PROTEIN_FOODS = {
            new FoodItem("Egg", 5, 70),  // per egg: 5g protein, 70 cal
            new FoodItem("Chicken Breast (100g)", 31, 165),
            new FoodItem("Lentils (100g)", 9, 116),
            new FoodItem("Greek Yogurt (100g)", 10, 59),
            new FoodItem("Tofu (100g)", 8, 76)
    };

    private static final FoodItem[] CALORIE_FOODS = {
            new FoodItem("Nuts (30g)", 6, 200),
            new FoodItem("Avocado (100g)", 2, 160),
            new FoodItem("Peanut Butter (2 tbsp)", 8, 190),
            new FoodItem("Whole Milk (1 cup)", 8, 150),
            new FoodItem("Cheese (30g)", 7, 120)
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_result);

        etTotalCalories = findViewById(R.id.etTotalCalories);
        etTotalProtein = findViewById(R.id.etTotalProtein);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvFoodSuggestions = findViewById(R.id.tvFoodSuggestions);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String caloriesStr = etTotalCalories.getText().toString().trim();
                String proteinStr = etTotalProtein.getText().toString().trim();

                if (TextUtils.isEmpty(caloriesStr) && TextUtils.isEmpty(proteinStr)) {
                    tvFoodSuggestions.setText("Please enter calories or protein to get suggestions.");
                    return;
                }

                try {
                    int enteredCalories = TextUtils.isEmpty(caloriesStr) ? 0 : Integer.parseInt(caloriesStr);
                    int enteredProtein = TextUtils.isEmpty(proteinStr) ? 0 : Integer.parseInt(proteinStr);

                    String suggestions = getFoodSuggestions(enteredCalories, enteredProtein);
                    tvFoodSuggestions.setText(suggestions);

                } catch (NumberFormatException e) {
                    tvFoodSuggestions.setText("Please enter valid numbers.");
                }
            }
        });
    }

    private String getFoodSuggestions(int requiredCalories, int requiredProtein) {
        StringBuilder suggestions = new StringBuilder();

        if (requiredCalories > 0) {
            suggestions.append("To consume ").append(requiredCalories).append(" calories, try:\n");
            for (FoodItem food : CALORIE_FOODS) {
                int units = (int) Math.ceil((double) requiredCalories / food.caloriesPerUnit);
                suggestions.append(String.format("• %s contains approx %d cal. You need %d unit(s).\n",
                        food.name, food.caloriesPerUnit, units));
            }
            suggestions.append("\n");
        }

        if (requiredProtein > 0) {
            suggestions.append("To consume ").append(requiredProtein).append(" grams of protein, try:\n");
            for (FoodItem food : PROTEIN_FOODS) {
                int units = (int) Math.ceil((double) requiredProtein / food.proteinPerUnit);
                suggestions.append(String.format("• %s contains approx %d g protein. You need %d unit(s).\n",
                        food.name, food.proteinPerUnit, units));
            }
        }

        if (requiredCalories == 0 && requiredProtein == 0) {
            suggestions.append("Please enter some value.");
        }

        return suggestions.toString();
    }

    // Helper class to hold food data
    private static class FoodItem {
        String name;
        int proteinPerUnit;
        int caloriesPerUnit;

        FoodItem(String name, int proteinPerUnit, int caloriesPerUnit) {
            this.name = name;
            this.proteinPerUnit = proteinPerUnit;
            this.caloriesPerUnit = caloriesPerUnit;
        }
    }
}
