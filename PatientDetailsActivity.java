package com.example.app;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

import org.json.JSONObject;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class PatientDetailsActivity extends AppCompatActivity {

    private EditText etPatientId;
    private Button btnFetchDetails, btnUpdateProfile;
    private ImageView patientImage;
    private TextView tvPatientInfo;

    String patientIdGlobal = ""; // to pass to update screen if needed

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_details);

        // Initialize all views
        etPatientId = findViewById(R.id.etPatientId);
        btnFetchDetails = findViewById(R.id.btnFetchDetails);
        btnUpdateProfile = findViewById(R.id.btnUpdateProfile);
        patientImage = findViewById(R.id.patientImage);
        tvPatientInfo = findViewById(R.id.tvPatientInfo);

        // Fetch button action
        btnFetchDetails.setOnClickListener(v -> {
            String patientId = etPatientId.getText().toString().trim();
            if (TextUtils.isEmpty(patientId)) {
                Toast.makeText(this, "Enter Patient ID", Toast.LENGTH_SHORT).show();
            } else {
                fetchPatientDetails(patientId);
            }
        });

        // Update button action
        btnUpdateProfile.setOnClickListener(v -> {
            Intent intent = new Intent(PatientDetailsActivity.this, PatientProfileUpdate.class);
            intent.putExtra("patientId", patientIdGlobal); // optional to pass
            startActivity(intent);
        });
    }

    private void fetchPatientDetails(String patientId) {
        new Thread(() -> {
            try {
                URL url = new URL("http://192.168.4.51/nutrigrowth/fetch_patient_details2.php");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setDoOutput(true);
                conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

                OutputStream os = conn.getOutputStream();
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));
                writer.write("patientId=" + patientId);
                writer.flush();
                writer.close();
                os.close();

                InputStream is = new BufferedInputStream(conn.getInputStream());
                BufferedReader br = new BufferedReader(new InputStreamReader(is));

                StringBuilder result = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    result.append(line);
                }

                runOnUiThread(() -> parseAndDisplay(result.toString()));
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(PatientDetailsActivity.this, "Error fetching data", Toast.LENGTH_SHORT).show());
                e.printStackTrace();
            }
        }).start();
    }

    private void parseAndDisplay(String response) {
        try {
            JSONObject obj = new JSONObject(response);
            if (obj.getBoolean("success")) {
                JSONObject data = obj.getJSONObject("data");

                String patientId = data.getString("patientid");
                String name = data.getString("username");
                String age = data.getString("age");
                String address = data.getString("address");
                String reason = data.getString("reasonForAdmit");
                String doctorId = data.getString("doctorId");
                String imageUrl = data.getString("image");

                patientIdGlobal = patientId; // for later use

                String fullInfo = "Patient ID: " + patientId + "\n"
                        + "Name: " + name + "\n"
                        + "Age: " + age + "\n"
                        + "Address: " + address + "\n"
                        + "Reason for Admit: " + reason + "\n"
                        + "Doctor ID: " + doctorId;

                tvPatientInfo.setText(fullInfo);

                if (!TextUtils.isEmpty(imageUrl)) {
                    Glide.with(this)
                            .load("http://192.168.4.51/nutrigrowth/" + imageUrl)
                            .placeholder(R.drawable.ic_launcher_background)
                            .into(patientImage);
                } else {
                    patientImage.setImageResource(R.drawable.ic_launcher_background);
                }

            } else {
                tvPatientInfo.setText("No patient found with this ID");
            }
        } catch (Exception e) {
            tvPatientInfo.setText("Error parsing data");
            e.printStackTrace();
        }
    }
}
