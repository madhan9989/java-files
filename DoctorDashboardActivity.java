package com.example.app;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class DoctorDashboardActivity extends AppCompatActivity {

    private RecyclerView recyclerViewPatients;
    private PatientAdapter patientAdapter;
    private ProgressBar progressBar;
    private TextView tvNoPatients;
    private ImageButton btnAddPatient;
    private Button btnFeedbackForPatients;
    private Button btnPatientDetails; // ✅ New Button
    private List<Patient> patientList = new ArrayList<>();
    private String doctorId;
    private RequestQueue requestQueue;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_dashboard);

        // Initialize views
        recyclerViewPatients = findViewById(R.id.recyclerViewPatients);
        progressBar = findViewById(R.id.progressBar);
        tvNoPatients = findViewById(R.id.tvNoPatients);
        btnAddPatient = findViewById(R.id.btnAddPatient);
        btnFeedbackForPatients = findViewById(R.id.btnFeedbackForPatients);
        btnPatientDetails = findViewById(R.id.btnPatientDetails); // ✅ Initialize new button

        // Set up RecyclerView
        recyclerViewPatients.setLayoutManager(new LinearLayoutManager(this));
        patientAdapter = new PatientAdapter(this, patientList);
        recyclerViewPatients.setAdapter(patientAdapter);

        // Initialize Volley request queue
        requestQueue = Volley.newRequestQueue(this);

        // Retrieve doctorId from Intent or SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("DoctorPrefs", MODE_PRIVATE);
        doctorId = getIntent().getStringExtra("doctorId");

        if (doctorId == null || doctorId.isEmpty()) {
            doctorId = sharedPreferences.getString("doctorId", "");
        }

        if (!doctorId.isEmpty()) {
            fetchPatientData(doctorId);
        } else {
            tvNoPatients.setVisibility(View.VISIBLE);
            Toast.makeText(this, "Doctor ID is invalid", Toast.LENGTH_SHORT).show();
        }

        // Add Patient Button
        btnAddPatient.setOnClickListener(view -> {
            Intent intent = new Intent(DoctorDashboardActivity.this, AddPatientActivity.class);
            intent.putExtra("doctorId", doctorId);
            startActivity(intent);
        });
        Button btnChatWithPatient = findViewById(R.id.btnChatWithPatient);
        btnChatWithPatient.setOnClickListener(view -> {
            Intent intent = new Intent(DoctorDashboardActivity.this, ChatActivity.class);
            intent.putExtra("doctorId", doctorId);
            startActivity(intent);
        });
        // Feedback Button
        if (btnFeedbackForPatients != null) {
            btnFeedbackForPatients.setOnClickListener(view -> {
                Toast.makeText(this, "Navigating to Patient Feedback", Toast.LENGTH_SHORT).show();
                try {
                    Intent intent = new Intent(DoctorDashboardActivity.this, PatientFeedback.class);
                    intent.putExtra("doctorId", doctorId);
                    startActivity(intent);
                } catch (Exception e) {
                    Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                    e.printStackTrace();
                }
            });
        }

        // ✅ Patient Details Button
        btnPatientDetails.setOnClickListener(view -> {
            Intent intent = new Intent(DoctorDashboardActivity.this, PatientDetails.class);
            intent.putExtra("doctorId", doctorId);
            startActivity(intent);
        });
    }

    private void fetchPatientData(String doctorId) {
        progressBar.setVisibility(View.VISIBLE);
        String url = "http://192.168.4.51/nutrigrowth/PatientList.php?DoctorId=" + doctorId;

        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.GET, url, null,
                response -> {
                    progressBar.setVisibility(View.GONE);
                    patientList.clear();

                    try {
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject obj = response.getJSONObject(i);

                            String patientId = obj.getString("PatientId");
                            String username = obj.getString("username");
                            String age = obj.getString("age");
                            String reasonForAdmit = obj.getString("reasonForAdmit");
                            String address = obj.getString("address");
                            String gender = obj.getString("gender");          // ✅ new
                            String height = obj.getString("height");          // ✅ new
                            String weight = obj.getString("weight");          // ✅ new
                            String patientImage = obj.optString("patientImage", "");


                            patientList.add(new Patient(patientId, username, age, reasonForAdmit, address, gender, height, weight, patientImage));
                        }

                        if (patientList.isEmpty()) {
                            tvNoPatients.setVisibility(View.VISIBLE);
                            recyclerViewPatients.setVisibility(View.GONE);
                        } else {
                            tvNoPatients.setVisibility(View.GONE);
                            recyclerViewPatients.setVisibility(View.VISIBLE);
                            patientAdapter.updateList(patientList);
                        }

                    } catch (JSONException e) {
                        handleFetchError("Error parsing data");
                        e.printStackTrace();
                    }
                },
                error -> handleFetchError("Error fetching patient data"));

        requestQueue.add(jsonArrayRequest);
    }

    private void handleFetchError(String errorMessage) {
        progressBar.setVisibility(View.GONE);
        tvNoPatients.setVisibility(View.VISIBLE);
        recyclerViewPatients.setVisibility(View.GONE);
        Toast.makeText(DoctorDashboardActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
    }
}
