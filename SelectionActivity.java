package com.example.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.imageview.ShapeableImageView;

public class SelectionActivity extends AppCompatActivity {

    private LinearLayout doctorLayout, patientLayout;
    private ShapeableImageView doctorImage, patientImage;
    private Button doctorButton, patientButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_selection);

        // Initialize Views
        doctorLayout = findViewById(R.id.doctorLayout);
        patientLayout = findViewById(R.id.patientLayout);
        doctorImage = findViewById(R.id.doctorImage);
        patientImage = findViewById(R.id.patientImage);
        doctorButton = findViewById(R.id.doctorButton);
        patientButton = findViewById(R.id.patientButton);

        // Common method for navigation
        View.OnClickListener doctorClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent doctorIntent = new Intent(SelectionActivity.this, DoctorLoginActivity.class);
                startActivity(doctorIntent);
            }
        };

        View.OnClickListener patientClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent patientIntent = new Intent(SelectionActivity.this, PatientLoginActivity.class);
                startActivity(patientIntent);
            }
        };

        // Set click listeners on both layouts, images, and buttons
        doctorLayout.setOnClickListener(doctorClickListener);
        doctorImage.setOnClickListener(doctorClickListener);
        doctorButton.setOnClickListener(doctorClickListener);

        patientLayout.setOnClickListener(patientClickListener);
        patientImage.setOnClickListener(patientClickListener);
        patientButton.setOnClickListener(patientClickListener);
    }
}
