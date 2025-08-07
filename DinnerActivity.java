package com.example.app;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class DinnerActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_food);  // This will directly open the XML layout

        // No need for ArrayAdapter, just use your XML file to list food items directly
    }
}
