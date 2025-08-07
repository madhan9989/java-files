package com.example.app;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.data.*;
import com.github.mikephil.charting.utils.ColorTemplate;

import org.json.JSONObject;
import org.json.JSONException;
import android.content.Intent;

import java.io.IOException;
import java.util.*;

import okhttp3.*;

public class PieChartActivity extends AppCompatActivity {

    private EditText etEnterPatientID;
    private TextView tvPatientID, tvGender, tvHeight, tvWeight, tvWorkType;
    private TextView tvTotalCalories, tvTotalProtein, tvRequiredCalories, tvRequiredProtein;
    private PieChart pieChartCalories, pieChartProtein;
    private Button btnFetchPatientData;

    private OkHttpClient client = new OkHttpClient();

    private static final String URL_FETCH_PATIENT = "http://192.168.4.51/nutrigrowth/pieChart.php";
    private static final String URL_STORE_NUTRITION = "http://192.168.4.51/nutrigrowth/store_nutrition.php";

    private int totalCalories = 0;
    private double totalProtein = 0;

    private int requiredCalories = 0;
    private double requiredProtein = 0;

    private String currentPatientID = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pie_chart);

        etEnterPatientID = findViewById(R.id.etEnterPatientID);
        tvPatientID = findViewById(R.id.tvPatientID);
        tvGender = findViewById(R.id.tvGender);
        tvHeight = findViewById(R.id.tvHeight);
        tvWeight = findViewById(R.id.tvWeight);
        tvWorkType = findViewById(R.id.tvWorkType);
        tvTotalCalories = findViewById(R.id.tvTotalCalories);
        tvTotalProtein = findViewById(R.id.tvTotalProtein);
        tvRequiredCalories = findViewById(R.id.tvRequiredCalories);
        tvRequiredProtein = findViewById(R.id.tvRequiredProtein);
        pieChartCalories = findViewById(R.id.pieChartCalories);
        pieChartProtein = findViewById(R.id.pieChartProtein);
        btnFetchPatientData = findViewById(R.id.btnFetchPatientData);

        totalCalories = getIntent().getIntExtra("totalCalories", 0);
        totalProtein = getIntent().getDoubleExtra("totalProtein", 0.0);

        tvTotalCalories.setText("Total Calories (Consumed): " + totalCalories);
        tvTotalProtein.setText("Total Protein (Consumed): " + totalProtein);

        btnFetchPatientData.setOnClickListener(v -> {
            String patientID = etEnterPatientID.getText().toString().trim();
            if (TextUtils.isEmpty(patientID)) {
                Toast.makeText(PieChartActivity.this, "Please enter Patient ID", Toast.LENGTH_SHORT).show();
                return;
            }
            fetchPatientDetails(patientID);

        });
        Button btnNext = findViewById(R.id.btnNext);

        btnNext.setOnClickListener(view -> {
            // Just move to next activity/page
            Intent intent = new Intent(PieChartActivity.this, PatientResultActivity.class);
            startActivity(intent);
        });

    }

    private void fetchPatientDetails(String patientID) {
        RequestBody formBody = new FormBody.Builder()
                .add("patientId", patientID)
                .build();

        Request request = new Request.Builder()
                .url(URL_FETCH_PATIENT)
                .post(formBody)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                runOnUiThread(() -> Toast.makeText(PieChartActivity.this, "Network error: " + e.getMessage(), Toast.LENGTH_LONG).show());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String responseData = response.body().string();
                runOnUiThread(() -> {
                    try {
                        JSONObject jsonObject = new JSONObject(responseData);
                        if (!jsonObject.getBoolean("success")) {
                            Toast.makeText(PieChartActivity.this, "Patient not found", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        // Extract fields
                        String genderWorkType = jsonObject.getString("gender");
                        int height = jsonObject.getInt("height");
                        int weight = jsonObject.getInt("weight");
                        int age = jsonObject.getInt("age");
                        String username = jsonObject.getString("username");

                        // Split gender and workType
                        String gender = genderWorkType.startsWith("Men") ? "Male" : "Female";
                        String workType = genderWorkType.replace("Men ", "").replace("Women ", "");

                        currentPatientID = patientID;

                        // Set values in UI
                        tvPatientID.setText("Patient ID: " + patientID);
                        tvGender.setText("Gender: " + gender);
                        tvHeight.setText("Height: " + height + " cm");
                        tvWeight.setText("Weight: " + weight + " kg");
                        tvWorkType.setText("Work Type: " + workType);

                        calculateRequiredNutrition(gender, height, weight, genderWorkType);

                        tvRequiredCalories.setText("Required Calories: " + requiredCalories);
                        tvRequiredProtein.setText("Required Protein (grams): " + requiredProtein);

                        setupPieChartCalories(totalCalories, requiredCalories);
                        setupPieChartProtein(totalProtein, requiredProtein);

                        storeNutritionData();

                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(PieChartActivity.this, "Invalid response format", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }

    private double bmr(int weight, int height, int age, String gender) {
        if (gender.equalsIgnoreCase("Male")) {
            return 10 * weight + 6.25 * height - 5 * age + 5;
        } else {
            return 10 * weight + 6.25 * height - 5 * age - 161;
        }
    }

    private void calculateRequiredNutrition(String gender, int height, int weight, String workType) {
        switch (workType) {
            case "Men Sedentary Work":
                requiredCalories = (int) (bmr(weight, height, 30, "Male") * 1.2);
                requiredProtein = weight * 1;
                break;
            case "Men Moderate Work":
                requiredCalories = (int) (bmr(weight, height, 30, "Male") * 1.55);
                requiredProtein = weight * 1.5;
                break;
            case "Men Heavy Work":
                requiredCalories = (int) (bmr(weight, height, 30, "Male") * 1.9);
                requiredProtein = weight * 2;
                break;
            case "Women Sedentary Work":
                requiredCalories = (int) (bmr(weight, height, 30, "Female") * 1.2);
                requiredProtein = weight * 0.9;
                break;
            case "Women Moderate Work":
                requiredCalories = (int) (bmr(weight, height, 30, "Female") * 1.55);
                requiredProtein = weight * 1.2;
                break;
            case "Women Heavy Work":
                requiredCalories = (int) (bmr(weight, height, 30, "Female") * 1.9);
                requiredProtein = weight * 1.5;
                break;
            case "Women Pregnant":
                requiredCalories = (int) (bmr(weight, height, 30, "Female") * 1.3 + 300);
                requiredProtein = weight * 1.1 + 25;
                break;
            case "Women Lactation (0-6 months)":
                requiredCalories = (int) (bmr(weight, height, 30, "Female") * 1.3 + 500);
                requiredProtein = weight * 1.2 + 25;
                break;
            case "Women Lactation (6-12 months)":
                requiredCalories = (int) (bmr(weight, height, 30, "Female") * 1.3 + 400);
                requiredProtein = weight * 1.1 + 20;
                break;
            case "Girls (13-15 years)":
                requiredCalories = 2200;
                requiredProtein = 43;
                break;
            case "Girls (16-17 years)":
                requiredCalories = 2000;
                requiredProtein = 45;
                break;
            case "Girls (18-21 years)":
                requiredCalories = 1900;
                requiredProtein = 46;
                break;
            case "Boys (13-15 years)":
                requiredCalories = 2500;
                requiredProtein = 52;
                break;
            case "Boys (16-17 years)":
                requiredCalories = 2700;
                requiredProtein = 55;
                break;
            case "Boys (18-21 years)":
                requiredCalories = 2900;
                requiredProtein = 58;
                break;
            case "Infants (0-6 months)":
                requiredCalories = 550;
                requiredProtein = 9;
                break;
            case "Infants (6-12 months)":
                requiredCalories = 700;
                requiredProtein = 11;
                break;
            case "Children (1-3 years)":
                requiredCalories = 1000;
                requiredProtein = 13;
                break;
            case "Children (4-6 years)":
                requiredCalories = 1400;
                requiredProtein = 19;
                break;
            case "Children (7-9 years)":
                requiredCalories = 1600;
                requiredProtein = 28;
                break;
            default:
                double activityFactor = 1.2;
                if (workType.toLowerCase().contains("moderate")) activityFactor = 1.55;
                else if (workType.toLowerCase().contains("heavy")) activityFactor = 1.9;

                requiredCalories = (int) (bmr(weight, height, 30, gender) * activityFactor);
                requiredProtein = weight * 1.2;
                break;
        }
    }

    private void setupPieChartCalories(int consumed, int required) {
        List<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry(consumed, "Consumed"));
        entries.add(new PieEntry(Math.max(required - consumed, 0), "Remaining"));

        PieDataSet dataSet = new PieDataSet(entries, "Calories");
        dataSet.setColors(ColorTemplate.MATERIAL_COLORS);

        PieData pieData = new PieData(dataSet);
        pieChartCalories.setData(pieData);
        Description desc = new Description();
        desc.setText("Calories Overview");
        pieChartCalories.setDescription(desc);
        pieChartCalories.invalidate();
    }

    private void setupPieChartProtein(double consumed, double required) {
        List<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry((float) consumed, "Consumed"));
        entries.add(new PieEntry((float) Math.max(required - consumed, 0), "Remaining"));

        PieDataSet dataSet = new PieDataSet(entries, "Protein");
        dataSet.setColors(ColorTemplate.COLORFUL_COLORS);

        PieData pieData = new PieData(dataSet);
        pieChartProtein.setData(pieData);
        Description desc = new Description();
        desc.setText("Protein Intake");
        pieChartProtein.setDescription(desc);
        pieChartProtein.invalidate();
    }

    private void storeNutritionData() {
        RequestBody requestBody = new FormBody.Builder()
                .add("patientId", currentPatientID)
                .add("totalCalories", String.valueOf(totalCalories))
                .add("totalProtein", String.valueOf(totalProtein))
                .add("requiredCalories", String.valueOf(requiredCalories))
                .add("requiredProtein", String.valueOf(requiredProtein))
                .build();

        Request request = new Request.Builder()
                .url(URL_STORE_NUTRITION)
                .post(requestBody)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                runOnUiThread(() -> Toast.makeText(PieChartActivity.this, "Failed to store nutrition data", Toast.LENGTH_SHORT).show());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                runOnUiThread(() -> Toast.makeText(PieChartActivity.this, "Nutrition data stored", Toast.LENGTH_SHORT).show());
            }
        });
    }
}
