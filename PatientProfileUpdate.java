package com.example.app;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONObject;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

public class PatientProfileUpdate extends AppCompatActivity {

    EditText etPatientId, etOldPassword, etUsername, etAge, etReason, etAddress, etNewPassword;
    Button btnVerify, btnUpdate;
    LinearLayout updateLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_profile_update);

        etPatientId = findViewById(R.id.etPatientId);
        etOldPassword = findViewById(R.id.etOldPassword);
        etNewPassword = findViewById(R.id.etNewPassword);
        etUsername = findViewById(R.id.etUsername);
        etAge = findViewById(R.id.etAge);
        etReason = findViewById(R.id.etReason);
        etAddress = findViewById(R.id.etAddress);

        btnVerify = findViewById(R.id.btnVerify);
        btnUpdate = findViewById(R.id.btnUpdateProfile);
        updateLayout = findViewById(R.id.updateLayout);

        updateLayout.setVisibility(View.GONE);

        btnVerify.setOnClickListener(v -> verifyCredentials());
        btnUpdate.setOnClickListener(v -> updateProfile());
    }

    private void verifyCredentials() {
        String id = etPatientId.getText().toString().trim();
        String oldPass = etOldPassword.getText().toString().trim();

        if (TextUtils.isEmpty(id) || TextUtils.isEmpty(oldPass)) {
            Toast.makeText(this, "Enter ID and Old Password", Toast.LENGTH_SHORT).show();
            return;
        }

        new Thread(() -> {
            try {
                String postData = "patientId=" + URLEncoder.encode(id, "UTF-8") +
                        "&password=" + URLEncoder.encode(oldPass, "UTF-8");

                URL url = new URL("http://192.168.4.51/nutrigrowth/verify_patient.php");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setDoOutput(true);

                OutputStream os = conn.getOutputStream();
                os.write(postData.getBytes());
                os.flush();
                os.close();

                BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    response.append(line);
                }

                runOnUiThread(() -> {
                    try {
                        JSONObject obj = new JSONObject(response.toString());
                        if (obj.getBoolean("success")) {
                            updateLayout.setVisibility(View.VISIBLE);
                            Toast.makeText(this, "Verified! Enter new details", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(this, obj.getString("message"), Toast.LENGTH_SHORT).show();
                        }
                    } catch (Exception e) {
                        Toast.makeText(this, "Verification error", Toast.LENGTH_SHORT).show();
                    }
                });

            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Connection error", Toast.LENGTH_SHORT).show());
            }
        }).start();
    }

    private void updateProfile() {
        String id = etPatientId.getText().toString().trim();
        String newPass = etNewPassword.getText().toString().trim();
        String name = etUsername.getText().toString().trim();
        String age = etAge.getText().toString().trim();
        String reason = etReason.getText().toString().trim();
        String address = etAddress.getText().toString().trim();

        new Thread(() -> {
            try {
                String postData = "patientId=" + URLEncoder.encode(id, "UTF-8") +
                        "&newpassword=" + URLEncoder.encode(newPass, "UTF-8") +
                        "&username=" + URLEncoder.encode(name, "UTF-8") +
                        "&age=" + URLEncoder.encode(age, "UTF-8") +
                        "&reasonForAdmit=" + URLEncoder.encode(reason, "UTF-8") +
                        "&address=" + URLEncoder.encode(address, "UTF-8");

                URL url = new URL("http://192.168.4.51/nutrigrowth/update_patient_profile.php");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setDoOutput(true);

                OutputStream os = conn.getOutputStream();
                os.write(postData.getBytes());
                os.flush();
                os.close();

                BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    response.append(line);
                }

                runOnUiThread(() -> {
                    try {
                        JSONObject obj = new JSONObject(response.toString());
                        Toast.makeText(this, obj.getString("message"), Toast.LENGTH_SHORT).show();
                    } catch (Exception e) {
                        Toast.makeText(this, "Update failed", Toast.LENGTH_SHORT).show();
                    }
                });

            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Server error", Toast.LENGTH_SHORT).show());
            }
        }).start();
    }
}
