package com.example.cooperative_society;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class FertilizerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fertilizer);

        Button buttonUrea = findViewById(R.id.buttonUrea);
        Button buttonDAP = findViewById(R.id.buttonDAP);
        Button buttonPotassium = findViewById(R.id.buttonPotassium);
        Button buttonFactomfos = findViewById(R.id.buttonFactomfos);
        Button buttonComplex = findViewById(R.id.buttonComplex);

        // Set listeners for buttons to open the custom dialog
        buttonUrea.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openOrderDialog("Urea", 266);
            }
        });

        buttonDAP.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openOrderDialog("DAP", 1350);
            }
        });

        buttonPotassium.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openOrderDialog("Potassium", 1700);
            }
        });

        buttonFactomfos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openOrderDialog("Factomfos", 1390);
            }
        });

        buttonComplex.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openOrderDialog("Complex", 1490);
            }
        });
    }

    // Method to open the fertilizer order dialog
    private void openOrderDialog(String fertilizerName, final int pricePerKg) {
        AlertDialog.Builder builder = new AlertDialog.Builder(FertilizerActivity.this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.activity_fertilizer_order, null);
        builder.setView(dialogView);

        // Initialize the dialog views
        TextView textSeedName = dialogView.findViewById(R.id.textFertilizerName);
        EditText editKg = dialogView.findViewById(R.id.editKg);
        Button buttonCalculate = dialogView.findViewById(R.id.buttonCalculate);
        TextView textTotalPrice = dialogView.findViewById(R.id.textTotalPrice);
        Button buttonOrder = dialogView.findViewById(R.id.buttonOrder);

        // Set fertilizer name in the dialog
        textSeedName.setText(fertilizerName);

        // Handle calculate button click to compute total price
        buttonCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String kgStr = editKg.getText().toString().trim();
                if (!kgStr.isEmpty()) {
                    int kg = Integer.parseInt(kgStr);
                    int totalPrice = kg * pricePerKg;
                    textTotalPrice.setText("Total Price: ₹" + totalPrice);
                }
            }
        });

        // Handle order button click
        buttonOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder orderPlacedDialog = new AlertDialog.Builder(FertilizerActivity.this);
                orderPlacedDialog.setMessage("Your order is placed. You can collect it in the society.")
                        .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {
                                dialog.dismiss();
                            }
                        });
                orderPlacedDialog.create().show();
            }
        });

        // Show the dialog
        builder.create().show();
    }
}
