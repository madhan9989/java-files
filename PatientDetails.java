package com.example.app;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import org.json.JSONObject;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

public class PatientDetails extends AppCompatActivity {

    private EditText etPatientId;
    private Button btnSubmitPatientId;
    private TextView tvResult;
    private ImageView ivPatientImage;

    private static final String TAG = "PATIENT_RESPONSE";
    private static final String FETCH_URL = "http://192.168.4.51/nutrigrowth/fetch_patient_details.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_d);

        etPatientId = findViewById(R.id.etPatientId);
        btnSubmitPatientId = findViewById(R.id.btnSubmitPatientId);
        tvResult = findViewById(R.id.tvResult);
        ivPatientImage = findViewById(R.id.ivPatientImage);

        btnSubmitPatientId.setOnClickListener(v -> {
            String patientId = etPatientId.getText().toString().trim();
            if (TextUtils.isEmpty(patientId)) {
                Toast.makeText(this, "Please enter a Patient ID", Toast.LENGTH_SHORT).show();
            } else {
                fetchPatientDetails(patientId);
            }
        });
    }

    private void fetchPatientDetails(String patientId) {
        new Thread(() -> {
            HttpURLConnection conn = null;
            try {
                URL url = new URL(FETCH_URL);
                conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setDoOutput(true);
                conn.setDoInput(true);
                conn.setConnectTimeout(5000);
                conn.setReadTimeout(5000);

                String postData = "patientId=" + URLEncoder.encode(patientId, "UTF-8");

                OutputStream os = conn.getOutputStream();
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));
                writer.write(postData);
                writer.flush();
                writer.close();
                os.close();

                InputStream is = conn.getInputStream();
                BufferedReader reader = new BufferedReader(new InputStreamReader(is));
                StringBuilder response = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }

                reader.close();
                conn.disconnect();

                String responseString = response.toString().trim();

                Log.d(TAG, "Raw server response: " + responseString);

                if (!responseString.startsWith("{")) {
                    throw new Exception("Invalid JSON format: " + responseString);
                }

                JSONObject jsonResponse = new JSONObject(responseString);

                runOnUiThread(() -> {
                    if (jsonResponse.optBoolean("success")) {
                        JSONObject data = jsonResponse.optJSONObject("data");
                        JSONObject patient = data.optJSONObject("patient");
                        JSONObject nutrition = data.optJSONObject("nutrition");

                        StringBuilder details = new StringBuilder();
                        details.append("Patient ID: ").append(patient.optString("patientid")).append("\n")
                                .append("Username: ").append(patient.optString("username")).append("\n")
                                .append("Age: ").append(patient.optString("age")).append("\n")
                                .append("Reason: ").append(patient.optString("reasonForAdmit")).append("\n")
                                .append("Address: ").append(patient.optString("address")).append("\n")
                                .append("Doctor ID: ").append(patient.optString("doctorId")).append("\n\n");

                        if (nutrition != null) {
                            details.append("Total Calories: ").append(nutrition.optString("totalCalories")).append("\n")
                                    .append("Total Protein: ").append(nutrition.optString("totalProtein")).append("\n")
                                    .append("Required Calories: ").append(nutrition.optString("requiredCalories")).append("\n")
                                    .append("Required Protein: ").append(nutrition.optString("requiredProtein")).append("\n")
                                    .append("Updated At: ").append(nutrition.optString("updated_at"));
                        } else {
                            details.append("Nutrition Data: Not Available");
                        }

                        tvResult.setText(details.toString());

                        String imageUrl = "http://192.168.4.51/nutrigrowth/" + patient.optString("image");
                        Glide.with(PatientDetails.this).load(imageUrl).into(ivPatientImage);
                    } else {
                        tvResult.setText(jsonResponse.optString("message", "Patient not found."));
                        ivPatientImage.setImageDrawable(null);
                    }
                });

            } catch (Exception e) {
                Log.e(TAG, "Exception: " + e.getMessage(), e);
                runOnUiThread(() -> tvResult.setText("Error: " + e.getMessage()));
            } finally {
                if (conn != null) {
                    conn.disconnect();
                }
            }
        }).start();
    }
}
