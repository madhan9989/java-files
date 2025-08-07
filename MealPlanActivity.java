package com.example.app;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MealPlanActivity extends AppCompatActivity {

    private EditText ageInput;
    private TextView mealDetails;
    private Button submitAgeButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meal_plan);

        ageInput = findViewById(R.id.ageInput);
        mealDetails = findViewById(R.id.mealDetails);
        submitAgeButton = findViewById(R.id.submitAgeButton);

        // Set an onClickListener for the button to submit the age
        submitAgeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ageInputStr = ageInput.getText().toString().trim();
                if (!ageInputStr.isEmpty()) {
                    int age = Integer.parseInt(ageInputStr);
                    mealDetails.setText(getMealPlan(age));
                } else {
                    Toast.makeText(MealPlanActivity.this, "Please enter a valid age", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    // Method to get meal plan based on age input
    private String getMealPlan(int age) {
        if (age >= 1 && age <= 5) {
            return "For children (1-5 years):\n" +
                    "Food should be rich in vitamins, minerals, and healthy fats to support growth.\n" +
                    "Recommended intake:\n" +
                    "• Protein: 10-15g per meal\n" +
                    "• Carbohydrates: 45-55% of total daily intake\n" +
                    "• Healthy Fats: 25-35% of total daily intake\n" +
                    "• Water: 1.5-2 liters per day\n\n" +
                    "Food items:\n" +
                    "- Whole grain cereals, fruits, vegetables, milk, yogurt, lean meats, eggs, beans.\n" +
                    "Drink:\n" +
                    "- Water, milk, fresh fruit juices (without added sugars).";

        } else if (age >= 6 && age <= 10) {
            return "For children (6-10 years):\n" +
                    "Children need balanced meals for energy, growth, and muscle development.\n" +
                    "Recommended intake:\n" +
                    "• Protein: 15-20g per meal\n" +
                    "• Carbohydrates: 50-60% of total daily intake\n" +
                    "• Healthy Fats: 20-30% of total daily intake\n" +
                    "• Water: 1.5-2.5 liters per day\n\n" +
                    "Food items:\n" +
                    "- Lean meats, eggs, dairy products, whole grains, fruits, vegetables, legumes.\n" +
                    "Drink:\n" +
                    "- Water, milk, unsweetened fruit juices.";

        } else if (age >= 11 && age <= 15) {
            return "For teenagers (11-15 years):\n" +
                    "Teenagers need higher protein for muscle growth and proper nutrition.\n" +
                    "Recommended intake:\n" +
                    "• Protein: 25-35g per meal\n" +
                    "• Carbohydrates: 45-55% of total daily intake\n" +
                    "• Healthy Fats: 25-35% of total daily intake\n" +
                    "• Water: 2-2.5 liters per day\n\n" +
                    "Food items:\n" +
                    "- Chicken, fish, eggs, legumes, dairy, whole grains, fruits, vegetables.\n" +
                    "Drink:\n" +
                    "- Water, milk, herbal teas, smoothies with fruits and yogurt.";

        } else if (age >= 16 && age <= 20) {
            return "For young adults (16-20 years):\n" +
                    "Young adults require protein for muscle building and energy for active lifestyles.\n" +
                    "Recommended intake:\n" +
                    "• Protein: 30-40g per meal\n" +
                    "• Carbohydrates: 50-60% of total daily intake\n" +
                    "• Healthy Fats: 20-30% of total daily intake\n" +
                    "• Water: 2-3 liters per day\n\n" +
                    "Food items:\n" +
                    "- Lean meats, eggs, legumes, whole grains, nuts, seeds, fruits, vegetables.\n" +
                    "Drink:\n" +
                    "- Water, milk, unsweetened fruit juices, herbal teas.";

        } else if (age >= 21 && age <= 25) {
            return "For young adults (21-25 years):\n" +
                    "This age group needs balanced nutrition to maintain energy and health.\n" +
                    "Recommended intake:\n" +
                    "• Protein: 35-45g per meal\n" +
                    "• Carbohydrates: 45-55% of total daily intake\n" +
                    "• Healthy Fats: 25-35% of total daily intake\n" +
                    "• Water: 2.5-3 liters per day\n\n" +
                    "Food items:\n" +
                    "- Chicken, turkey, tofu, quinoa, leafy greens, fruits, dairy products.\n" +
                    "Drink:\n" +
                    "- Water, milk, vegetable juices, smoothies.";

        } else if (age >= 26 && age <= 30) {
            return "For adults (26-30 years):\n" +
                    "Adults should focus on nutrient-dense foods to sustain an active lifestyle.\n" +
                    "Recommended intake:\n" +
                    "• Protein: 40-50g per meal\n" +
                    "• Carbohydrates: 45-55% of total daily intake\n" +
                    "• Healthy Fats: 25-35% of total daily intake\n" +
                    "• Water: 2.5-3 liters per day\n\n" +
                    "Food items:\n" +
                    "- Chicken, lean meats, beans, nuts, seeds, vegetables, fruits, quinoa.\n" +
                    "Drink:\n" +
                    "- Water, milk, fresh fruit juices, herbal teas.";

        } else if (age >= 31 && age <= 35) {
            return "For adults (31-35 years):\n" +
                    "This age group needs adequate nutrients for overall health and longevity.\n" +
                    "Recommended intake:\n" +
                    "• Protein: 45-55g per meal\n" +
                    "• Carbohydrates: 45-55% of total daily intake\n" +
                    "• Healthy Fats: 25-35% of total daily intake\n" +
                    "• Water: 2.5-3 liters per day\n\n" +
                    "Food items:\n" +
                    "- Salmon, chicken, eggs, whole grains, leafy greens, fruits, legumes.\n" +
                    "Drink:\n" +
                    "- Water, green tea, unsweetened almond milk.";

        } else if (age >= 36 && age <= 40) {
            return "For adults (36-40 years):\n" +
                    "Ensure nutrient-rich meals to maintain a healthy metabolism.\n" +
                    "Recommended intake:\n" +
                    "• Protein: 45-55g per meal\n" +
                    "• Carbohydrates: 45-55% of total daily intake\n" +
                    "• Healthy Fats: 25-35% of total daily intake\n" +
                    "• Water: 2.5-3 liters per day\n\n" +
                    "Food items:\n" +
                    "- Lean meats, fish, beans, whole grains, vegetables, fruits.\n" +
                    "Drink:\n" +
                    "- Water, herbal teas, coconut water.";

        } else if (age >= 41 && age <= 45) {
            return "For adults (41-45 years):\n" +
                    "Balanced nutrition to prevent age-related health issues.\n" +
                    "Recommended intake:\n" +
                    "• Protein: 50-60g per meal\n" +
                    "• Carbohydrates: 40-50% of total daily intake\n" +
                    "• Healthy Fats: 25-35% of total daily intake\n" +
                    "• Water: 2.5-3 liters per day\n\n" +
                    "Food items:\n" +
                    "- Chicken, fish, nuts, seeds, fruits, vegetables, whole grains.\n" +
                    "Drink:\n" +
                    "- Water, herbal teas, fresh vegetable juices.";

        } else if (age >= 46 && age <= 50) {
            return "For adults (46-50 years):\n" +
                    "Focus on maintaining bone health and a strong immune system.\n" +
                    "Recommended intake:\n" +
                    "• Protein: 55-65g per meal\n" +
                    "• Carbohydrates: 40-50% of total daily intake\n" +
                    "• Healthy Fats: 25-35% of total daily intake\n" +
                    "• Water: 2.5-3 liters per day\n\n" +
                    "Food items:\n" +
                    "- Salmon, chicken, leafy greens, nuts, whole grains.\n" +
                    "Drink:\n" +
                    "- Water, green tea, herbal teas.";

        } else if (age >= 51 && age <= 55) {
            return "For adults (51-55 years):\n" +
                    "Focus on heart-healthy meals and nutrient-dense foods.\n" +
                    "Recommended intake:\n" +
                    "• Protein: 55-65g per meal\n" +
                    "• Carbohydrates: 40-50% of total daily intake\n" +
                    "• Healthy Fats: 25-35% of total daily intake\n" +
                    "• Water: 2.5-3 liters per day\n\n" +
                    "Food items:\n" +
                    "- Fish, olive oil, nuts, vegetables, whole grains, fruits.\n" +
                    "Drink:\n" +
                    "- Water, unsweetened herbal teas, coconut water.";

        } else if (age >= 56 && age <= 60) {
            return "For adults (56-60 years):\n" +
                    "Maintaining muscle mass and preventing aging-related conditions.\n" +
                    "Recommended intake:\n" +
                    "• Protein: 55-65g per meal\n" +
                    "• Carbohydrates: 40-50% of total daily intake\n" +
                    "• Healthy Fats: 25-35% of total daily intake\n" +
                    "• Water: 2.5-3 liters per day\n\n" +
                    "Food items:\n" +
                    "- Fish, lean meats, eggs, leafy greens, berries.\n" +
                    "Drink:\n" +
                    "- Water, green tea, herbal teas.";

        } else if (age > 60) {
            return "For seniors (Above 60 years):\n" +
                    "Focus on foods that improve bone density and cognitive function.\n" +
                    "Recommended intake:\n" +
                    "• Protein: 60-70g per meal\n" +
                    "• Carbohydrates: 40-50% of total daily intake\n" +
                    "• Healthy Fats: 25-35% of total daily intake\n" +
                    "• Water: 2-3 liters per day\n\n" +
                    "Food items:\n" +
                    "- Lean meats, fish, leafy greens, nuts, seeds, legumes.\n" +
                    "Drink:\n" +
                    "- Water, herbal teas, bone broth, coconut water.";
        }

        return "Please enter a valid age.";
    }
}
