package com.example.app;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class PatientFeedback extends AppCompatActivity {

    private EditText etPatientId, etFeedback;
    private Button btnSubmitFeedback;

    // Replace this with your actual server IP or domain
    private static final String URL = "http://192.168.4.51/nutrigrowth/feedback.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_feedback); // Make sure your XML is named this

        // Initialize views
        etPatientId = findViewById(R.id.etPatientId);
        etFeedback = findViewById(R.id.etFeedback);
        btnSubmitFeedback = findViewById(R.id.btnSubmitFeedback);

        // Submit feedback when button is clicked
        btnSubmitFeedback.setOnClickListener(v -> {
            String patientId = etPatientId.getText().toString().trim();
            String feedback = etFeedback.getText().toString().trim();

            if (patientId.isEmpty() || feedback.isEmpty()) {
                Toast.makeText(PatientFeedback.this, "Please enter all fields", Toast.LENGTH_SHORT).show();
            } else {
                submitFeedback(patientId, feedback);
            }
        });
    }

    private void submitFeedback(String patientId, String feedback) {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, URL,
                response -> Toast.makeText(PatientFeedback.this, response, Toast.LENGTH_LONG).show(),
                error -> Toast.makeText(PatientFeedback.this, "Error: " + error.getMessage(), Toast.LENGTH_LONG).show()) {

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("patientId", patientId);
                params.put("feedback", feedback);
                return params;
            }
        };

        // Add request to the Volley queue
        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);
    }
}
