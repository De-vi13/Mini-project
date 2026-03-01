package com.example.cooperative_society;

import android.os.Bundle;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class PesticidesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pesticides);

        Button buttonInsecticides = findViewById(R.id.buttonInsecticides);
        Button buttonHerbicides = findViewById(R.id.buttonHerbicides);
        Button buttonFungicides = findViewById(R.id.buttonFungicides);

        // Dialog for Insecticides
        buttonInsecticides.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDialog("Insecticides",
                        "1. Chloropyrites: ₹700 per liter\nStatus: Available\n\n" +
                                "2. Neem Oil: ₹150 per liter\nStatus: Available");
            }
        });

        // Dialog for Herbicides
        buttonHerbicides.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDialog("Herbicides",
                        "1. Glyphosate: ₹250 per liter\nStatus: Available\n\n" +
                                "2. Paraquat: ₹220 per liter\nStatus: Available");
            }
        });

        // Dialog for Fungicides
        buttonFungicides.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDialog("Fungicides",
                        "1. Mancozeb: ₹300 per kg\nStatus: Not Available\n\n" +
                                "2. Carbendazim: ₹200 per liter\nStatus: Available");
            }
        });
    }

    // Method to show the dialog with pesticide details
    private void showDialog(String title, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(PesticidesActivity.this);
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
