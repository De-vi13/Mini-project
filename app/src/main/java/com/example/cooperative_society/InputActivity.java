package com.example.cooperative_society;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class InputActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input);  // Link to the input activity layout (activity_input.xml)

        // Get reference to the Seed CardView
        CardView seedCard = findViewById(R.id.cardSeed);
        seedCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to SeedActivity
                Intent intent = new Intent(InputActivity.this, SeedActivity.class);
                startActivity(intent);
            }
        });

        // Get reference to the Fertilizer CardView
        CardView fertilizerCard = findViewById(R.id.cardFertilizer);
        fertilizerCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to FertilizerActivity
                Intent intent = new Intent(InputActivity.this, FertilizerActivity.class);
                startActivity(intent);
            }
        });

        // Get reference to the Pesticides CardView
        CardView pesticidesCard = findViewById(R.id.cardPesticides);
        pesticidesCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to PesticidesActivity
                Intent intent = new Intent(InputActivity.this, PesticidesActivity.class);
                startActivity(intent);
            }
        });
    }
}
