package com.example.app;

import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;

public class DoctorDetailsActivity extends AppCompatActivity {

    private EditText etDoctorId, etUsername, etPassword;
    private Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_details);

        etDoctorId = findViewById(R.id.etDoctorId);
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {
            String doctorId = etDoctorId.getText().toString().trim();
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (doctorId.isEmpty() || username.isEmpty() || password.isEmpty()) {
                Toast.makeText(DoctorDetailsActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                new RegisterTask().execute(doctorId, username, password);
            }
        });
    }

    private class RegisterTask extends AsyncTask<String, Void, String> {

        @Override
        protected String doInBackground(String... params) {
            HttpURLConnection conn = null;
            try {
                String apiUrl = "http://192.168.4.51/nutrigrowth/doctor_register.php"; // Update your IP address
                URL url = new URL(apiUrl);
                conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setDoOutput(true);
                conn.setDoInput(true);
                conn.setRequestProperty("Content-Type", "application/json");

                // Create JSON data
                JSONObject postData = new JSONObject();
                postData.put("DoctorId", params[0]);
                postData.put("username", params[1]);
                postData.put("password", params[2]);

                // Send data to server
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(conn.getOutputStream(), "UTF-8"));
                writer.write(postData.toString());
                writer.flush();
                writer.close();

                // Read response from server
                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();
                return response.toString();
            } catch (Exception e) {
                return "{\"status\":\"error\",\"message\":\"Connection failed\"}";
            } finally {
                if (conn != null) conn.disconnect();
            }
        }

        @Override
        protected void onPostExecute(String result) {
            try {
                JSONObject jsonResponse = new JSONObject(result);
                if (jsonResponse.getString("status").equals("true")) {
                    Toast.makeText(DoctorDetailsActivity.this, "Registration Successful", Toast.LENGTH_LONG).show();
                    finish(); // Close registration activity
                } else {
                    Toast.makeText(DoctorDetailsActivity.this, jsonResponse.getString("message"), Toast.LENGTH_LONG).show();
                }
            } catch (JSONException e) {
                Toast.makeText(DoctorDetailsActivity.this, "Error parsing response", Toast.LENGTH_LONG).show();
            }
        }
    }
}
