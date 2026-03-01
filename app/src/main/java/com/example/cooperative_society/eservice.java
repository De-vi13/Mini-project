package com.example.cooperative_society;

import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class eservice extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eservice);

        // Show Income Certificate requirements
        findViewById(R.id.buttonIncomeCertificate).setOnClickListener(view -> {
            new AlertDialog.Builder(eservice.this)
                    .setTitle("Income Certificate")
                    .setMessage("Requirements:\n    Family Member Aadhar card\n    Ration Card\n    Photo-3\n    Amount - 50")
                    .setPositiveButton("OK", null)
                    .show();
        });

        // Show Community Certificate requirements
        findViewById(R.id.buttonCommunityCertificate).setOnClickListener(view -> {
            new AlertDialog.Builder(eservice.this)
                    .setTitle("Community Certificate")
                    .setMessage("Requirements:\n    Family Member Community Certificate\n    Ration Card\n    Photo-3\n    Amount - 40")
                    .setPositiveButton("OK", null)
                    .show();
        });
    }
}
