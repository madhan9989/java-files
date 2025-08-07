package com.example.app;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;

public class DoctorLoginActivity extends AppCompatActivity {

    private EditText etDoctorId, etPassword;
    private Button btnLogin, btnDoctorRegistration;
    private ProgressBar loadingSpinner;
    private ImageView doctorImage;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_login);

        // Initialize Views
        etDoctorId = findViewById(R.id.doctorIdInput);
        etPassword = findViewById(R.id.passwordInput);
        btnLogin = findViewById(R.id.loginButton);
        btnDoctorRegistration = findViewById(R.id.registerAsDoctorButton); // Reference the registration button
        loadingSpinner = findViewById(R.id.loadingSpinner);
        doctorImage = findViewById(R.id.doctorImage);
        sharedPreferences = getSharedPreferences("DoctorPrefs", MODE_PRIVATE);

        // Check if already logged in
        // Commented out the automatic login check based on SharedPreferences
        // if (sharedPreferences.contains("doctorId")) {
        //     navigateToDashboard(sharedPreferences.getString("doctorId", ""));
        // }

        // Login Button Click Event
        btnLogin.setOnClickListener(v -> {
            String doctorId = etDoctorId.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (doctorId.isEmpty() || password.isEmpty()) {
                Toast.makeText(DoctorLoginActivity.this, "Please enter Doctor ID and Password", Toast.LENGTH_SHORT).show();
            } else if (!doctorId.matches("\\d+")) {
                Toast.makeText(DoctorLoginActivity.this, "Doctor ID must be numeric", Toast.LENGTH_SHORT).show();
            } else {
                new LoginTask().execute(doctorId, password); // Call the login task
            }
        });

        // Navigate to Doctor Registration Page when the button is clicked
        btnDoctorRegistration.setOnClickListener(v -> {
            Intent intent = new Intent(DoctorLoginActivity.this, DoctorRegistrationActivity.class);
            startActivity(intent);
        });

        // Clicking on Doctor Image navigates to Signup Page
        doctorImage.setOnClickListener(v -> {
            Intent intent = new Intent(DoctorLoginActivity.this, DoctorDetailsActivity.class);
            startActivity(intent);
        });
    }

    private class LoginTask extends AsyncTask<String, Void, String> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            loadingSpinner.setVisibility(View.VISIBLE);
            btnLogin.setEnabled(false);
        }

        @Override
        protected String doInBackground(String... params) {
            HttpURLConnection conn = null;
            try {
                // URL of the server endpoint
                String apiUrl = "http://192.168.4.51/nutrigrowth/doctor_login.php"; // Use this if running on an emulator
                URL url = new URL(apiUrl);
                conn = (HttpURLConnection) url.openConnection();

                // Set timeout and request method
                conn.setConnectTimeout(10000);
                conn.setReadTimeout(10000);
                conn.setRequestMethod("POST");
                conn.setDoOutput(true);
                conn.setDoInput(true);
                conn.setRequestProperty("Content-Type", "application/json");
                conn.setRequestProperty("Accept", "application/json");

                // Create JSON object to send data
                JSONObject postData = new JSONObject();
                postData.put("DoctorId", params[0]);
                postData.put("password", params[1]);

                // Send the request data
                OutputStream os = conn.getOutputStream();
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));
                writer.write(postData.toString());
                writer.flush();
                writer.close();
                os.close();

                // Get the server response
                int responseCode = conn.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    InputStream inputStream = conn.getInputStream();
                    BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                    StringBuilder response = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        response.append(line);
                    }
                    reader.close();
                    return response.toString();
                } else {
                    return "{\"status\":false,\"message\":\"Server returned HTTP " + responseCode + "\"}";
                }

            } catch (Exception e) {
                return "{\"status\":false,\"message\":\"Connection error: " + e.getMessage() + "\"}";
            } finally {
                if (conn != null) {
                    conn.disconnect();
                }
            }
        }

        @Override
        protected void onPostExecute(String result) {
            super.onPostExecute(result);
            loadingSpinner.setVisibility(View.GONE);
            btnLogin.setEnabled(true);

            try {
                JSONObject jsonResponse = new JSONObject(result);
                boolean status = jsonResponse.getBoolean("status");

                if (status) {
                    // If login is successful, get the doctor object from response
                    JSONObject doctor = jsonResponse.getJSONObject("doctor");

                    // Extract doctor details
                    String doctorId = doctor.getString("DoctorId");
                    String username = doctor.getString("username");

                    // Save doctor details in SharedPreferences
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putString("doctorId", doctorId);
                    editor.putString("username", username);
                    editor.putString("department", doctor.getString("department"));
                    editor.putString("gender", doctor.getString("gender"));
                    editor.putString("image", doctor.optString("image", ""));
                    editor.apply();

                    // Navigate to Dashboard with all doctor data
                    navigateToDashboard(doctorId);

                } else {
                    // If login fails, show error message
                    String errorMsg = jsonResponse.getString("message");
                    Toast.makeText(DoctorLoginActivity.this, errorMsg, Toast.LENGTH_LONG).show();
                }
            } catch (JSONException e) {
                // Handle JSON parsing errors
                Toast.makeText(DoctorLoginActivity.this, "Error parsing response: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        }
    }

    private void navigateToDashboard(String doctorId) {
        Intent intent = new Intent(DoctorLoginActivity.this, DoctorDashboardActivity.class);
        intent.putExtra("doctorId", doctorId);  // Pass doctorId to the Dashboard
        startActivity(intent);
        finish();
    }
}
