package com.example.cooperative_society;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class LoanActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loan);  // Link to the loan page layout (activity_loan.xml)

        // Set listeners for each card

        // Crop Loan Card
        CardView cropLoanCard = findViewById(R.id.cardCropLoan);
        cropLoanCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoanActivity.this, calculate_croploan.class);
                startActivity(intent);
            }
        });

        // Agri Jewel Loan Card
        CardView agriJewelLoanCard = findViewById(R.id.cardAgriJewelLoan);
        agriJewelLoanCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoanActivity.this, calculate_agrijewelloan.class);
                startActivity(intent);
            }
        });

        // Jewel Loan Card
        CardView jewelLoanCard = findViewById(R.id.cardJewelLoan);
        jewelLoanCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoanActivity.this, calculate_jewelloan.class);
                startActivity(intent);
            }
        });

        // Consumer Loan Card
        CardView consumerLoanCard = findViewById(R.id.cardConsumerLoan);
        consumerLoanCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoanActivity.this, ConsumerLoan.class);
                startActivity(intent);
            }
        });

        // SHG Loan Card
        CardView shgLoanCard = findViewById(R.id.cardSHGLoan);
        shgLoanCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoanActivity.this, SHGLoan.class);
                startActivity(intent);
            }
        });
    }
}
