package com.example.cooperative_society;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SavingsDeposit extends AppCompatActivity {

    private TextView savingsLabel, savingsAmount;
    private Button payGooglePayButton, payPhonePeButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_savings_deposit);

        // Initialize Views
        savingsLabel = findViewById(R.id.savingsLabel);
        savingsAmount = findViewById(R.id.savingsAmount);
        payGooglePayButton = findViewById(R.id.payGooglePayButton);
        payPhonePeButton = findViewById(R.id.payPhonePeButton);

        // Set Savings Amount
        savingsAmount.setText("₹5000");

        // Set OnClickListener for Google Pay Button
        payGooglePayButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                launchGooglePay();
            }
        });

        // Set OnClickListener for PhonePe Button
        payPhonePeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                launchPhonePe();
            }
        });
    }

    private void launchGooglePay() {
        Intent intent = getPackageManager().getLaunchIntentForPackage("com.google.android.apps.walletnfcrel");
        if (intent != null) {
            startActivity(intent);
        } else {
            // If Google Pay is not installed, redirect to Google Play Store
            Intent playStoreIntent = new Intent(Intent.ACTION_VIEW);
            playStoreIntent.setData(Uri.parse("https://play.google.com/store/apps/details?id=com.google.android.apps.walletnfcrel"));
            startActivity(playStoreIntent);
        }
    }

    private void launchPhonePe() {
        Intent intent = getPackageManager().getLaunchIntentForPackage("com.phonepe.app");
        if (intent != null) {
            startActivity(intent);
        } else {
            // If PhonePe is not installed, redirect to Google Play Store
            Intent playStoreIntent = new Intent(Intent.ACTION_VIEW);
            playStoreIntent.setData(Uri.parse("https://play.google.com/store/apps/details?id=com.phonepe.app"));
            startActivity(playStoreIntent);
        }
    }
}
