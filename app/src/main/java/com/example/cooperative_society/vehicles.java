package com.example.cooperative_society;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class vehicles extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vehicles);

        // Handle booking dialog for Tractor
        Button buttonTractor = findViewById(R.id.buttonTractor);
        buttonTractor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showBookingDialog("Tractor", 200); // Price ₹200 per hour
            }
        });

        // Handle booking dialog for Farm Vehicle
        Button buttonFarmVehicle = findViewById(R.id.buttonFarmVehicle);
        buttonFarmVehicle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showBookingDialog("Farm Vehicle", 150); // Price ₹150 per hour
            }
        });

        // Handle booking dialog for Lorry
        Button buttonLorry = findViewById(R.id.buttonLorry);
        buttonLorry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showBookingDialog("Lorry", 300); // Price ₹300 per hour
            }
        });
    }

    // Method to show the booking dialog for Vehicles
    private void showBookingDialog(final String vehicleType, final int pricePerHour) {
        AlertDialog.Builder builder = new AlertDialog.Builder(vehicles.this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.activity_dialog_booking, null);
        builder.setView(dialogView);

        final EditText editTextHours = dialogView.findViewById(R.id.editTextDays); // For inputting number of hours
        final TextView textViewPrice = dialogView.findViewById(R.id.textViewPrice);
        Button buttonCalculatePrice = dialogView.findViewById(R.id.buttonCalculate);

        // Set up the Calculate Price button
        buttonCalculatePrice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String hoursString = editTextHours.getText().toString();
                if (!hoursString.isEmpty()) {
                    int hours = Integer.parseInt(hoursString);
                    int totalPrice = hours * pricePerHour;  // Calculate total price based on hours
                    textViewPrice.setText("Price: " + totalPrice + " INR");
                } else {
                    Toast.makeText(vehicles.this, "Please enter the number of hours", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Set up the Book Now button
        builder.setPositiveButton("Book Now", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String hoursString = editTextHours.getText().toString();
                if (!hoursString.isEmpty()) {
                    // Show confirmation after booking
                    showConfirmationDialog(vehicleType);
                } else {
                    Toast.makeText(vehicles.this, "Please enter the number of hours", Toast.LENGTH_SHORT).show();
                }
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    // Method to show the confirmation dialog after booking
    private void showConfirmationDialog(String vehicleType) {
        AlertDialog.Builder builder = new AlertDialog.Builder(vehicles.this);
        builder.setTitle("Booking Confirmed");
        builder.setMessage("Your booking for " + vehicleType + " has been placed. You can collect it from our society.");
        builder.setPositiveButton("OK", null);
        builder.show();
    }
}
