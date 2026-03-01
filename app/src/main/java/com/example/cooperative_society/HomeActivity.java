package com.example.cooperative_society;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);  // Link to the home page layout (activity_home.xml)

        // Initialize marquee TextView
        TextView marqueeTextView = findViewById(R.id.marqueeTextView);
        marqueeTextView.setSelected(true);  // Enable marquee scrolling

        // Get reference to the Deposit CardView
        CardView depositCard = findViewById(R.id.cardDeposit);
        // Set OnClickListener to navigate to DepositActivity when the card is clicked
        depositCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start DepositActivity
                Intent intent = new Intent(HomeActivity.this, DepositActivity.class);
                startActivity(intent);
            }
        });

        // Get reference to the Input CardView
        CardView inputCard = findViewById(R.id.cardInput);
        // Set OnClickListener to navigate to InputActivity when the card is clicked
        inputCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start InputActivity
                Intent intent = new Intent(HomeActivity.this, InputActivity.class);
                startActivity(intent);
            }
        });

        // Get reference to the Loan CardView
        CardView loanCard = findViewById(R.id.cardLoan);
        // Set OnClickListener to navigate to LoanActivity when the card is clicked
        loanCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start LoanActivity
                Intent intent = new Intent(HomeActivity.this, LoanActivity.class);
                startActivity(intent);
            }
        });

        // Get reference to the MSC CardView
        CardView mscCard = findViewById(R.id.cardMSC);
        // Set OnClickListener to navigate to MSCActivity when the card is clicked
        mscCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start MSCActivity
                Intent intent = new Intent(HomeActivity.this, msc.class);
                startActivity(intent);
            }
        });

        // Get reference to the PDS CardView
        CardView pdsCard = findViewById(R.id.cardPDS);
        // Set OnClickListener to navigate to PDSActivity when the card is clicked
        pdsCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start PDSActivity
                Intent intent = new Intent(HomeActivity.this, pds.class);
                startActivity(intent);
            }
        });

        // Get reference to the Governance CardView
        CardView governanceCard = findViewById(R.id.cardGovernance);
        // Set OnClickListener to navigate to GovernanceActivity when the card is clicked
        governanceCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start GovernanceActivity
                Intent intent = new Intent(HomeActivity.this, Governance.class);
                startActivity(intent);
            }
        });

        // Get reference to the FAQ button
        Button faqButton = findViewById(R.id.faqButton);
        // Set OnClickListener to navigate to FAQActivity when the button is clicked
        faqButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d("HomeActivity", "FAQ button clicked"); // Log message
                Intent intent = new Intent(HomeActivity.this, FAQ.class);
                startActivity(intent);
            }
        });


    }
}