package com.example.cooperative_society;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class msc extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_msc);

        // Initialize buttons
        Button buttonEservice = findViewById(R.id.buttonCSC);
        Button buttonVehicles = findViewById(R.id.buttonVehicles);
        Button buttonGodown = findViewById(R.id.buttonGodown);
        Button buttonColdStorage = findViewById(R.id.buttonColdStorage);
        Button buttonBDA = findViewById(R.id.buttonBDA); // New button for Business Diversification Activities

        // Navigate to Eservice activity
        buttonEservice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(msc.this, eservice.class);
                startActivity(intent);
            }
        });

        // Navigate to Vehicles activity
        buttonVehicles.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(msc.this, vehicles.class);
                startActivity(intent);
            }
        });

        // Show dialog for Godown
        buttonGodown.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showBookingDialog("Godown");
            }
        });

        // Show dialog for Cold Storage
        buttonColdStorage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showBookingDialog("Cold Storage");
            }
        });

        // Navigate to Business Diversification Activities (BDA) activity
        buttonBDA.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(msc.this, BDA.class); // Assuming BDA.class is the activity for Business Diversification
                startActivity(intent);
            }
        });
    }

    // Method to show the booking dialog for Godown and Cold Storage
    private void showBookingDialog(final String serviceType) {
        AlertDialog.Builder builder = new AlertDialog.Builder(msc.this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.activity_dialog_booking, null);
        builder.setView(dialogView);

        final EditText editTextDays = dialogView.findViewById(R.id.editTextDays);
        final TextView textViewPrice = dialogView.findViewById(R.id.textViewPrice);
        Button buttonCalculate = dialogView.findViewById(R.id.buttonCalculate);

        // Calculate price button
        buttonCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String daysString = editTextDays.getText().toString();
                if (!daysString.isEmpty()) {
                    int days = Integer.parseInt(daysString);
                    int price = days * 50;  // Example price calculation (₹50 per day)
                    textViewPrice.setText("Price: " + price + " INR");
                } else {
                    Toast.makeText(msc.this, "Please enter the number of days", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Set up the Book Now button
        builder.setPositiveButton("Book Now", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                // Show confirmation after booking
                showConfirmationDialog(serviceType);
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    // Method to show the confirmation dialog after booking
    private void showConfirmationDialog(String serviceType) {
        AlertDialog.Builder builder = new AlertDialog.Builder(msc.this);
        builder.setTitle("Booking Confirmed");
        builder.setMessage("Your order for " + serviceType + " has been placed. ");
        builder.setPositiveButton("OK", null);
        builder.show();
    }
}
