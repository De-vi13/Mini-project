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

public class dialog_booking extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_msc);

        // Handle dialog for Godown
        Button buttonGodown = findViewById(R.id.buttonGodown);
        buttonGodown.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showBookingDialog("Godown");
            }
        });

        // Handle dialog for Cold Storage
        Button buttonColdStorage = findViewById(R.id.buttonColdStorage);
        buttonColdStorage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showBookingDialog("Cold Storage");
            }
        });
    }

    // Method to show the booking dialog for Godown and Cold Storage
    private void showBookingDialog(final String serviceType) {
        AlertDialog.Builder builder = new AlertDialog.Builder(dialog_booking.this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.activity_dialog_booking, null);
        builder.setView(dialogView);

        final EditText editTextDays = dialogView.findViewById(R.id.editTextDays);
        final TextView textViewPrice = dialogView.findViewById(R.id.textViewPrice);
        Button buttonCalculatePrice = dialogView.findViewById(R.id.buttonCalculate);

        // Set up the Calculate Price button
        buttonCalculatePrice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String daysString = editTextDays.getText().toString();
                if (!daysString.isEmpty()) {
                    int days = Integer.parseInt(daysString);
                    int price = days * 50;  // Example price calculation (₹50 per day)
                    textViewPrice.setText("Price: " + price + " INR");
                } else {
                    Toast.makeText(dialog_booking.this, "Please enter the number of days", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Set up the Book Now button
        builder.setPositiveButton("Book Now", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String daysString = editTextDays.getText().toString();
                if (!daysString.isEmpty()) {
                    // Show confirmation after booking
                    showConfirmationDialog(serviceType);
                } else {
                    Toast.makeText(dialog_booking.this, "Please enter the number of days", Toast.LENGTH_SHORT).show();
                }
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    // Method to show the confirmation dialog after booking
    private void showConfirmationDialog(String serviceType) {
        AlertDialog.Builder builder = new AlertDialog.Builder(dialog_booking.this);
        builder.setTitle("Booking Confirmed");
        builder.setMessage("Your order for " + serviceType + " has been placed. You can collect it from our society.");
        builder.setPositiveButton("OK", null);
        builder.show();
    }
}
