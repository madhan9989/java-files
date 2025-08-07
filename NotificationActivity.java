package com.example.app;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

public class NotificationActivity extends AppCompatActivity {

    private EditText patientIdInput;
    private TextView feedbackMessage;
    private Button fetchFeedbackButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification);

        patientIdInput = findViewById(R.id.patientIdInput);
        feedbackMessage = findViewById(R.id.feedbackMessage);
        fetchFeedbackButton = findViewById(R.id.fetchFeedbackButton);

        fetchFeedbackButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String patientId = patientIdInput.getText().toString().trim();

                if (patientId.isEmpty()) {
                    Toast.makeText(NotificationActivity.this, "Enter Patient ID", Toast.LENGTH_SHORT).show();
                } else {
                    fetchFeedbackFromServer(patientId);
                }
            }
        });
    }

    private void fetchFeedbackFromServer(final String patientId) {
        String url = "http://192.168.4.51/nutrigrowth/fetch_feedback.php?patientId=" + patientId;

        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        String status = jsonObject.getString("status");

                        if (status.equals("success")) {
                            String feedback = jsonObject.getString("feedback");
                            feedbackMessage.setText(feedback);
                        } else {
                            feedbackMessage.setText("No feedback found for this patient.");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        feedbackMessage.setText("Error parsing server response.");
                    }
                },
                error -> {
                    error.printStackTrace();
                    feedbackMessage.setText("Failed to connect to server.");
                });

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(stringRequest);
    }
}
