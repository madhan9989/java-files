package com.example.app;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;

public class PatientLoginActivity extends AppCompatActivity {

    private EditText etPatientUsername, etPatientPassword;
    private Button patientLoginButton;
    private ProgressBar loadingSpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_login);  // Ensure this layout exists

        // Initialize Views (Updated IDs to match XML)
        etPatientUsername = findViewById(R.id.etPatientUsername);
        etPatientPassword = findViewById(R.id.etPatientPassword);
        patientLoginButton = findViewById(R.id.patientLoginButton);
        loadingSpinner = findViewById(R.id.loadingSpinner);

        // Login Button Click Event
        patientLoginButton.setOnClickListener(v -> {
            String patientId = etPatientUsername.getText().toString().trim();
            String password = etPatientPassword.getText().toString().trim();

            if (patientId.isEmpty() || password.isEmpty()) {
                Toast.makeText(PatientLoginActivity.this, "Please enter Patient ID and Password", Toast.LENGTH_SHORT).show();
            } else {
                new PatientLoginTask().execute(patientId, password);
            }
        });
    }

    private class PatientLoginTask extends AsyncTask<String, Void, String> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            loadingSpinner.setVisibility(View.VISIBLE);
            patientLoginButton.setEnabled(false);
        }

        @Override
        protected String doInBackground(String... params) {
            HttpURLConnection conn = null;
            try {
                String apiUrl = "http://192.168.4.51/nutrigrowth/patientlogin.php";
                // Ensure the correct API URL
                URL url = new URL(apiUrl);
                conn = (HttpURLConnection) url.openConnection();

                // Set connection properties0
                conn.setConnectTimeout(5000);
                conn.setReadTimeout(5000);
                conn.setRequestMethod("POST");
                conn.setDoOutput(true);
                conn.setDoInput(true);
                conn.setRequestProperty("Content-Type", "application/json");
                conn.setRequestProperty("Accept", "application/json");

                // Prepare JSON data (Updated keys to match PHP)
                JSONObject postData = new JSONObject();
                postData.put("patientId", params[0]);
                postData.put("password", params[1]);

                OutputStreamWriter writer = new OutputStreamWriter(conn.getOutputStream(), "UTF-8");
                writer.write(postData.toString());
                writer.flush();
                writer.close();

                // Read API response
                InputStream inputStream = conn.getInputStream();
                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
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
            loadingSpinner.setVisibility(View.GONE);
            patientLoginButton.setEnabled(true);

            try {
                JSONObject jsonResponse = new JSONObject(result);

                if (jsonResponse.has("message")) {
                    Toast.makeText(PatientLoginActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(PatientLoginActivity.this, PatientDashboardActivity.class));
                    finish();
                } else if (jsonResponse.has("error")) {
                    Toast.makeText(PatientLoginActivity.this, jsonResponse.getString("error"), Toast.LENGTH_LONG).show();
                }
            } catch (JSONException e) {
                Toast.makeText(PatientLoginActivity.this, "Error parsing response", Toast.LENGTH_LONG).show();
            }
        }

    }
}