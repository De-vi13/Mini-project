package com.example.cooperative_society;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class Fertilizer_order {

    private Context context;
    private String fertilizerName;
    private double pricePerKg;
    private String availabilityStatus;

    public Fertilizer_order(Context context, String fertilizerName, double pricePerKg, String availabilityStatus) {
        this.context = context;
        this.fertilizerName = fertilizerName;
        this.pricePerKg = pricePerKg;
        this.availabilityStatus = availabilityStatus;
    }

    public void show() {
        // Inflate the dialog layout
        LayoutInflater inflater = LayoutInflater.from(context);
        View dialogView = inflater.inflate(R.layout.activity_fertilizer_order, null);

        // Initialize views in the custom dialog
        TextView fertilizerNameTextView = dialogView.findViewById(R.id.textFertilizerName); // Ensure correct ID
        TextView availabilityTextView = dialogView.findViewById(R.id.textAvailability); // Ensure correct ID
        EditText kgEditText = dialogView.findViewById(R.id.editKg);
        Button calculateButton = dialogView.findViewById(R.id.buttonCalculate);
        TextView totalPriceTextView = dialogView.findViewById(R.id.textTotalPrice);

        // Set fertilizer name and availability status
        fertilizerNameTextView.setText("Fertilizer: " + fertilizerName);
        availabilityTextView.setText("Availability: " + availabilityStatus);

        // AlertDialog builder
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setView(dialogView);
        builder.setTitle("Order " + fertilizerName);

        // Calculate button click
        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String kgStr = kgEditText.getText().toString();
                if (!kgStr.isEmpty()) {
                    int kg = Integer.parseInt(kgStr);
                    double totalPrice = kg * pricePerKg;
                    totalPriceTextView.setText("Total Price: ₹" + totalPrice);
                } else {
                    Toast.makeText(context, "Please enter the number of kg", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Set dialog buttons
        builder.setPositiveButton("Order Now", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                // Booking confirmation dialog
                showBookingConfirmation();
            }
        });
        builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });

        // Show the dialog
        builder.show();
    }

    // Show confirmation dialog after booking
    private void showBookingConfirmation() {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Order Confirmation");
        builder.setMessage("Your order is placed. Collect it from the society.");
        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        builder.show();
    }
}
