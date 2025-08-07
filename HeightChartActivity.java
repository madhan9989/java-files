package com.example.app;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class HeightChartActivity extends AppCompatActivity {

    private EditText etAge;
    private RadioGroup genderGroup;
    private RadioButton rbMale, rbFemale;
    private Button btnSubmit;
    private TextView predictionLabel;
    private LinearLayout graphContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_height_chart);

        // Initialize views by ID from XML
        etAge = findViewById(R.id.etAge);
        genderGroup = findViewById(R.id.genderGroup);
        rbMale = findViewById(R.id.rbMale);
        rbFemale = findViewById(R.id.rbFemale);
        btnSubmit = findViewById(R.id.btnSubmit);
        predictionLabel = findViewById(R.id.predictionLabel);
        graphContainer = findViewById(R.id.graphContainer);

        // Set up submit button click listener
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ageText = etAge.getText().toString();
                if (ageText.isEmpty()) {
                    Toast.makeText(HeightChartActivity.this, "Please enter your age", Toast.LENGTH_SHORT).show();
                    return;
                }

                int age = Integer.parseInt(ageText);

                // Check which gender is selected
                if (!rbMale.isChecked() && !rbFemale.isChecked()) {
                    Toast.makeText(HeightChartActivity.this, "Please select a gender", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean isMale = rbMale.isChecked();

                // Calculate the predicted height based on the age and gender
                int predictedHeight = calculateHeight(age, isMale);

                // Display the result
                predictionLabel.setText("Predicted Height: " + predictedHeight + " cm");

                // Draw the graph (this is a placeholder, you can replace with actual graph logic)
                drawHeightGraph(predictedHeight);
            }
        });
    }

    private int calculateHeight(int age, boolean isMale) {
        // Example height prediction logic (simplified)
        int predictedHeight = 0;

        if (isMale) {
            if (age <= 5) {
                predictedHeight = 100 + (age * 5);
            } else if (age <= 10) {
                predictedHeight = 130 + ((age - 5) * 7);
            } else if (age <= 18) {
                predictedHeight = 160 + ((age - 10) * 5);
            } else {
                predictedHeight = 190 ;
            }
        } else { // Female case
            if (age <= 5) {
                predictedHeight = 95 + (age * 5);
            } else if (age <= 10) {
                predictedHeight = 125 + ((age - 5) * 6);
            } else if (age <= 15) {
                predictedHeight = 150 + ((age - 10) * 4);
            } else {
                predictedHeight = 160 + ((age - 15) * 2);
            }
        }

        return predictedHeight;  // Return the calculated predicted height
    }

    private void drawHeightGraph(int height) {
        // For simplicity, this example just updates the graph container background color.
        // You would replace this with actual graph drawing code, such as using MPAndroidChart.
        graphContainer.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_blue_dark));
    }
}
