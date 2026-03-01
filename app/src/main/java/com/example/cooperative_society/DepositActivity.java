package com.example.cooperative_society;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class DepositActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deposit);  // Link to the deposit activity layout (activity_deposit.xml)

        // Get reference to the Fixed Deposit CardView
        CardView fixedDepositCard = findViewById(R.id.cardFixedDeposit);
        fixedDepositCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to FixedDepositActivity
                Intent intent = new Intent(DepositActivity.this, FixedDeposit.class);
                startActivity(intent);
            }
        });

        // Get reference to the Recurring Deposit CardView
        CardView recurringDepositCard = findViewById(R.id.cardRecurringDeposit);
        recurringDepositCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to RecurringDepositActivity
                Intent intent = new Intent(DepositActivity.this, RecurringDeposit.class);
                startActivity(intent);
            }
        });

        // Get reference to the Savings Deposit CardView
        CardView savingDepositCard = findViewById(R.id.cardSavingDeposit);
        savingDepositCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to SavingDepositActivity
                Intent intent = new Intent(DepositActivity.this, SavingsDeposit.class);
                startActivity(intent);
            }
        });
    }
}
