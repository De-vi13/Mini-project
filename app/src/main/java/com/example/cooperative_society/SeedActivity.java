package com.example.cooperative_society;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class SeedActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seed);

        // Initialize buttons for each seed type
        Button buttonPaddy = findViewById(R.id.buttonPaddy);
        Button buttonWheat = findViewById(R.id.buttonWheat);
        Button buttonPulses = findViewById(R.id.buttonPulses);
        Button buttonVegetableSeeds = findViewById(R.id.buttonVegetableSeeds);

        // Setup button click listeners to show the order dialog
        // Paddy button
        buttonPaddy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create and show the dialog for Paddy
                SeedOrderDialog dialog = new SeedOrderDialog(SeedActivity.this, "Paddy", 35, "Available");
                dialog.show();
            }
        });

        // Wheat button
        buttonWheat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create and show the dialog for Wheat
                SeedOrderDialog dialog = new SeedOrderDialog(SeedActivity.this, "Wheat", 40, "Not Available");
                dialog.show();
            }
        });

        // Pulses button
        buttonPulses.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create and show the dialog for Pulses
                SeedOrderDialog dialog = new SeedOrderDialog(SeedActivity.this, "Pulses", 60, "Available");
                dialog.show();
            }
        });

        // Vegetable Seeds button
        buttonVegetableSeeds.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create and show the dialog for Vegetable Seeds
                SeedOrderDialog dialog = new SeedOrderDialog(SeedActivity.this, "Vegetable Seeds", 30, "Available");
                dialog.show();
            }
        });
    }
}
