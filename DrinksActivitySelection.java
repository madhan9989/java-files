package com.example.app;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DrinksActivitySelection extends AppCompatActivity {

    ListView listView;
    String[] drinkItems = {"Water", "Juice", "Milk", "Coffee", "Tea"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout         .activity_drinks_selection);

        listView = findViewById(R.id.listViewDrinks);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, drinkItems);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedDrink = drinkItems[position];
                Toast.makeText(DrinksActivitySelection.this, "Selected: " + selectedDrink, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
