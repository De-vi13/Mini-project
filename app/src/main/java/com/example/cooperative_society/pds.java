package com.example.cooperative_society;

import android.os.Bundle;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class pds extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pds);

        Button buttonRice = findViewById(R.id.buttonRice);
        Button buttonWheat = findViewById(R.id.buttonWheat);
        Button buttonKerosene = findViewById(R.id.buttonKerosene);
        Button buttonSugar = findViewById(R.id.buttonSugar);
        Button buttonPalmOil = findViewById(R.id.buttonPalmOil);
        Button buttonSoap = findViewById(R.id.buttonSoap);
        Button buttonFlour = findViewById(R.id.buttonFlour);

        // Dialog for Rice
        buttonRice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDialog("Rice", "No. of kgs: 1\nStatus: Available\nAvailable Period: 7-10-2024 to 10-10-2024\nAvailability Time: 10 A.M to 1.00 P.M");
            }
        });

        // Dialog for Wheat
        buttonWheat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDialog("Wheat", "No. of kgs: 1\nStatus: Available\nAvailable Period: 7-10-2024 to 10-10-2024\nAvailability Time: 10 A.M to 1.00 P.M");
            }
        });

        // Dialog for Kerosene
        buttonKerosene.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDialog("Kerosene", "No. of liters: 1\nStatus: Not Available");
            }
        });

        // Dialog for Sugar
        buttonSugar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDialog("Sugar", "No. of kgs: 1\nPrice: 30\nStatus: Available\nAvailable Period: 7-10-2024 to 10-10-2024\nAvailability Time: 10 A.M to 1.00 P.M");
            }
        });

        // Dialog for Palm Oil
        buttonPalmOil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDialog("Palm Oil", "No. of liters: 1\nPrice: 25\nStatus: Available\nAvailable Period: 7-10-2024 to 10-10-2024\nAvailability Time: 10 A.M to 1.00 P.M");
            }
        });

        // Dialog for Soap
        buttonSoap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDialog("Soap", "No. of bars: 1\nPrice: 20\nStatus: Available\nAvailable Period: 7-10-2024 to 10-10-2024\nAvailability Time: 10 A.M to 1.00 P.M");
            }
        });

        // Dialog for Flour
        buttonFlour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDialog("Flour", "No. of kgs: 1\nPrice: 30\nStatus: Not Available");
            }
        });
    }

    // Method to show the dialog with item details
    private void showDialog(String title, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(pds.this);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        builder.show();
    }
}
