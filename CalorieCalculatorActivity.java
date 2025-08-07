package com.example.app;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;

public class CalorieCalculatorActivity extends AppCompatActivity {

    private EditText patientIdInput, heightInput, weightInput;
    private Spinner genderSpinner;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calorie_calculator);

        // Initialize views
        patientIdInput = findViewById(R.id.patientIdInput);
        genderSpinner = findViewById(R.id.genderSpinner);
        heightInput = findViewById(R.id.heightInput);
        weightInput = findViewById(R.id.weightInput);
        btnSubmit = findViewById(R.id.btnSubmit);

        // Set up Gender Spinner
        ArrayAdapter<String> genderAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, new String[] {
                "Men Sedentary Work", "Men Moderate Work", "Men Heavy Work",
                "Women Sedentary Work", "Women Moderate Work", "Women Heavy Work",
                "Women Pregnant", "Women Lactation (0-6 months)", "Women Lactation (6-12 months)",
                "Girls (13-15 years)", "Girls (16-17 years)", "Girls (18-21 years)",
                "Infants (0-6 months)", "Infants (6-12 months)",
                "Children (1-3 years)", "Children (4-6 years)", "Children (7-9 years)",
                "Boys (13-15 years)", "Boys (16-17 years)", "Boys (18-21 years)"
        });
        genderSpinner.setAdapter(genderAdapter);

        // Handle Submit Button click
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Get input values
                String patientId = patientIdInput.getText().toString();
                String gender = genderSpinner.getSelectedItem().toString();
                String height = heightInput.getText().toString();
                String weight = weightInput.getText().toString();

                // Check if all fields are filled
                if (patientId.isEmpty() || height.isEmpty() || weight.isEmpty()) {
                    Toast.makeText(CalorieCalculatorActivity.this, "Please fill all the fields", Toast.LENGTH_SHORT).show();
                } else {
                    // Send data to the server
                    new SubmitPatientDetailsTask().execute(patientId, gender, height, weight);
                }
            }
        });
    }

    private class SubmitPatientDetailsTask extends AsyncTask<String, Void, String> {

        @Override
        protected String doInBackground(String... params) {
            HttpURLConnection conn = null;
            try {
                // Set up the URL of your PHP API
                String apiUrl = "http://192.168.4.51/nutrigrowth/PatientDetails1db.php"; // Update with your PHP URL
                URL url = new URL(apiUrl);
                conn = (HttpURLConnection) url.openConnection();

                // Set connection properties
                conn.setConnectTimeout(5000);
                conn.setReadTimeout(5000);
                conn.setRequestMethod("POST");
                conn.setDoOutput(true);
                conn.setRequestProperty("Content-Type", "application/json");
                conn.setRequestProperty("Accept", "application/json");

                // Prepare JSON data (Updated keys to match PHP)
                JSONObject postData = new JSONObject();
                postData.put("patientId", params[0]);
                postData.put("gender", params[1]);
                postData.put("height", params[2]);
                postData.put("weight", params[3]);

                // Send the data to the server
                OutputStreamWriter writer = new OutputStreamWriter(conn.getOutputStream(), "UTF-8");
                writer.write(postData.toString());
                writer.flush();
                writer.close();

                // Read API response
                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();
                return response.toString();

            } catch (Exception e) {
                return "{\"error\":\"Connection failed. Check URL or network.\"}";
            } finally {
                if (conn != null) conn.disconnect();
            }
        }

        @Override
        protected void onPostExecute(String result) {
            super.onPostExecute(result);
            // Show the server response in a Toast
            Toast.makeText(CalorieCalculatorActivity.this, result, Toast.LENGTH_LONG).show();

            // Check if the result contains success message (you can adjust this based on your PHP response)
            if (result.contains("Patient details updated successfully")) {
                // Navigate to FoodSelectionActivity after successful submission
                Intent intent = new Intent(CalorieCalculatorActivity.this, FoodSelectionActivity.class);
                startActivity(intent);
                finish();  // Optionally, you can finish this activity if you don't want to go back to it
            }
        }
    }
}
