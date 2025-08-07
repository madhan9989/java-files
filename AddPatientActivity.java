package com.example.app;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class AddPatientActivity extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;

    private EditText usernameEditText, ageEditText, reasonEditText, addressEditText, passwordEditText, doctorIdEditText;
    private Button selectImageButton, registerButton;
    private ImageView imagePreview;
    private ProgressBar loadingSpinner;
    private Bitmap selectedImageBitmap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_register);

        doctorIdEditText = findViewById(R.id.etdoctorId);
        usernameEditText = findViewById(R.id.username);
        ageEditText = findViewById(R.id.age);
        reasonEditText = findViewById(R.id.ReasonForAdmit);
        addressEditText = findViewById(R.id.address);
        passwordEditText = findViewById(R.id.password);
        selectImageButton = findViewById(R.id.selectImageButton);
        registerButton = findViewById(R.id.registerButton);
        imagePreview = findViewById(R.id.imagePreview);
        loadingSpinner = findViewById(R.id.loadingSpinner);

        selectImageButton.setOnClickListener(v -> selectImage());

        registerButton.setOnClickListener(v -> registerPatient());
    }

    private void selectImage() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            Uri imageUri = data.getData();
            try {
                selectedImageBitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), imageUri);
                imagePreview.setImageBitmap(selectedImageBitmap);
                imagePreview.setVisibility(View.VISIBLE);
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this, "Failed to load image", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void registerPatient() {
        String doctorId = doctorIdEditText.getText().toString().trim();
        String username = usernameEditText.getText().toString().trim();
        String age = ageEditText.getText().toString().trim();
        String reason = reasonEditText.getText().toString().trim();
        String address = addressEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        if (doctorId.isEmpty() || username.isEmpty() || age.isEmpty() || reason.isEmpty() || address.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
        } else if (selectedImageBitmap == null) {
            Toast.makeText(this, "Please select an image", Toast.LENGTH_SHORT).show();
        } else {
            loadingSpinner.setVisibility(View.VISIBLE);
            new RegistrationTask().execute(doctorId, username, age, reason, address, password);
        }
    }

    private class RegistrationTask extends AsyncTask<String, Void, String> {

        @Override
        protected String doInBackground(String... params) {
            String doctorId = params[0];
            String username = params[1];
            String age = params[2];
            String reason = params[3];
            String address = params[4];
            String password = params[5];

            try {
                URL url = new URL("http://192.168.4.51/nutrigrowth/Patient_reg.php");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setDoOutput(true);
                conn.setRequestProperty("Connection", "Keep-Alive");
                conn.setRequestProperty("Content-Type", "multipart/form-data;boundary=*****");

                DataOutputStream dos = new DataOutputStream(conn.getOutputStream());

                dos.writeBytes("--*****\r\n");
                dos.writeBytes("Content-Disposition: form-data; name=\"DoctorId\"\r\n\r\n" + doctorId + "\r\n");

                dos.writeBytes("--*****\r\n");
                dos.writeBytes("Content-Disposition: form-data; name=\"username\"\r\n\r\n" + username + "\r\n");

                dos.writeBytes("--*****\r\n");
                dos.writeBytes("Content-Disposition: form-data; name=\"age\"\r\n\r\n" + age + "\r\n");

                dos.writeBytes("--*****\r\n");
                dos.writeBytes("Content-Disposition: form-data; name=\"reasonForAdmit\"\r\n\r\n" + reason + "\r\n");

                dos.writeBytes("--*****\r\n");
                dos.writeBytes("Content-Disposition: form-data; name=\"address\"\r\n\r\n" + address + "\r\n");

                dos.writeBytes("--*****\r\n");
                dos.writeBytes("Content-Disposition: form-data; name=\"password\"\r\n\r\n" + password + "\r\n");

                if (selectedImageBitmap != null) {
                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                    selectedImageBitmap.compress(Bitmap.CompressFormat.JPEG, 80, baos);
                    byte[] imageBytes = baos.toByteArray();

                    dos.writeBytes("--*****\r\n");
                    dos.writeBytes("Content-Disposition: form-data; name=\"image\"; filename=\"image.jpg\"\r\n");
                    dos.writeBytes("Content-Type: image/jpeg\r\n\r\n");
                    dos.write(imageBytes);
                    dos.writeBytes("\r\n");
                }

                dos.writeBytes("--*****--\r\n");
                dos.flush();
                dos.close();

                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder response = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();
                return response.toString();

            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override
        protected void onPostExecute(String result) {
            loadingSpinner.setVisibility(View.GONE);
            if (result != null) {
                Toast.makeText(AddPatientActivity.this, "Registration Successful", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(AddPatientActivity.this, "Registration Failed", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
