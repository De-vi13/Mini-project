package com.example.cooperative_society;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.cooperative_society.R;

public class calculate_agrijewelloan extends AppCompatActivity {

    private EditText gramsInput;
    private TextView loanAmountText, interestText;
    private Button calculateButton, continueButton;
    private final double loanPerGram = 4800.0;  // Fixed loan amount per gram
    private final double interestRate = 10.50;  // Annual interest rate

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculate_agrijewelloan);

        // Initialize views
        gramsInput = findViewById(R.id.gramsinput);
        loanAmountText = findViewById(R.id.loan_amounttext);
        interestText = findViewById(R.id.interesttext);
        calculateButton = findViewById(R.id.calculatebutton);
        continueButton = findViewById(R.id.continuebutton);

        // Set up Calculate button click listener
        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateLoanAndInterest();
            }
        });

        // Set up Continue button click listener
        continueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to the next screen (implement your own logic)
                Intent intent = new Intent(calculate_agrijewelloan.this, agrijewelloan_form.class);
                startActivity(intent);
            }
        });
    }

    // Method to calculate loan amount and interest
    private void calculateLoanAndInterest() {
        String gramsStr = gramsInput.getText().toString();

        if (!gramsStr.isEmpty()) {
            double grams = Double.parseDouble(gramsStr);
            double loanAmount = grams * loanPerGram;
            double interestAmount = loanAmount * (interestRate / 100.0);

            // Update the loan amount and interest text views
            loanAmountText.setText("Your loan amount is: ₹" + String.format("%.2f", loanAmount));
            interestText.setText("Interest for 1 year (" + interestRate + "%): ₹" + String.format("%.2f", interestAmount));
        } else {
            loanAmountText.setText("Your loan amount is: ₹0");
            interestText.setText("Interest for 1 year (" + interestRate + "%): ₹0");
        }
    }
}
