package com.example.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class PatientDashboardActivity extends AppCompatActivity {

    String patientId = "PATIENT_ID"; // Replace this with actual patient ID
    String doctorId = "DOCTOR_ID";   // Replace with the logged-in doctor ID or selected doctor

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_dashboard);

        // Initialize ImageViews
        ImageView logo = findViewById(R.id.logo);
        ImageView notificationIcon = findViewById(R.id.notification_icon);

        // Initialize Buttons
        Button btnFoodItems = findViewById(R.id.btnFoodItems);
        Button btnCalories = findViewById(R.id.btnCalories);
        Button btnNutrition = findViewById(R.id.btnNutrition);
        Button btnHeightChart = findViewById(R.id.btnHeightChart);
        Button btnChatWithDoctor = findViewById(R.id.btnChatWithDoctor); // ✅ NEW

        // Set Click Listeners
        btnFoodItems.setOnClickListener(v -> startActivity(new Intent(this, FoodItemsActivity.class)));
        btnCalories.setOnClickListener(v -> startActivity(new Intent(this, CalorieCalculatorActivity.class)));
        btnNutrition.setOnClickListener(v -> startActivity(new Intent(this, NutriData.class)));
        btnHeightChart.setOnClickListener(v -> startActivity(new Intent(this, HeightChartActivity.class)));

        logo.setOnClickListener(v -> startActivity(new Intent(this, PatientDetailsActivity.class)));
        notificationIcon.setOnClickListener(v -> startActivity(new Intent(this, NotificationActivity.class)));

        btnChatWithDoctor.setOnClickListener(v -> {
            Intent intent = new Intent(PatientDashboardActivity.this, ChatActivity.class);
            startActivity(intent); // ✅ No extras passed
        });

    }
}
