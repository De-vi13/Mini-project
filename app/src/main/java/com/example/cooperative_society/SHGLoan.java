package com.example.cooperative_society; // Replace with your actual package name

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SHGLoan extends AppCompatActivity {

    private EditText depositAmountInput;
    private TextView loanAmountDisplay, interestRateDisplay, monthlyPaymentText, totalPaymentText;
    private Button calculateButton, continueButton;

    // Constants
    private static final double LOAN_AMOUNT = 500000; // Loan Amount per year
    private static final double INTEREST_RATE = 0.12; // Interest Rate (12%)
    private static final int LOAN_TERM_MONTHS = 12; // Loan term in months

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shgloan); // Ensure this matches your layout file name

        depositAmountInput = findViewById(R.id.deposit_amount_input);
        loanAmountDisplay = findViewById(R.id.loan_amount_display);
        interestRateDisplay = findViewById(R.id.interest_rate_display);
        monthlyPaymentText = findViewById(R.id.monthly_payment_text);
        totalPaymentText = findViewById(R.id.total_payment_text);
        calculateButton = findViewById(R.id.calculate_button);
        continueButton = findViewById(R.id.continue_button);

        // Calculate button click listener
        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculatePayments();
            }
        });

        // Continue button click listener
        continueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SHGLoan.this, SHGForm.class);
                startActivity(intent);
            }
        });
    }

    private void calculatePayments() {
        String depositAmountString = depositAmountInput.getText().toString();
        if (!depositAmountString.isEmpty()) {
            double depositAmount = Double.parseDouble(depositAmountString);

            // Calculate monthly payment and total payment
            double monthlyPayment = (LOAN_AMOUNT * (INTEREST_RATE / LOAN_TERM_MONTHS)) /
                    (1 - Math.pow(1 + (INTEREST_RATE / LOAN_TERM_MONTHS), -LOAN_TERM_MONTHS));
            double totalPayment = monthlyPayment * LOAN_TERM_MONTHS;

            // Update UI with calculated values
            monthlyPaymentText.setText("Monthly Payment: ₹ " + String.format("%.2f", monthlyPayment));
            totalPaymentText.setText("Total Payment: ₹ " + String.format("%.2f", totalPayment));
        } else {
            // Reset values if deposit amount is empty
            monthlyPaymentText.setText("Monthly Payment: ₹ 0");
            totalPaymentText.setText("Total Payment: ₹ 0");
        }
    }
}
