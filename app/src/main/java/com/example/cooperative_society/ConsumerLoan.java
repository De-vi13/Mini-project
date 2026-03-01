package com.example.cooperative_society; // Change this to your actual package name

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent; // Import this for Intent
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.cooperative_society.R;

public class ConsumerLoan extends AppCompatActivity {

    private EditText depositAmountInput;
    private TextView loanAmountDisplay;
    private TextView interestRateDisplay;
    private TextView monthlyPaymentText;
    private TextView totalPaymentText;
    private Button calculateButton;
    private Button continueButton;

    private static final double INTEREST_RATE = 0.12; // 12%

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consumer_loan); // Change to your actual layout file name

        // Initialize views
        depositAmountInput = findViewById(R.id.deposit_amount_input);
        loanAmountDisplay = findViewById(R.id.loan_amount_display); // Added for loan amount display
        interestRateDisplay = findViewById(R.id.interest_rate_display);
        monthlyPaymentText = findViewById(R.id.monthly_payment_text);
        totalPaymentText = findViewById(R.id.total_payment_text);
        calculateButton = findViewById(R.id.calculate_button);
        continueButton = findViewById(R.id.continue_button);

        // Set click listener for calculate button
        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculatePayment();
            }
        });

        // Set click listener for continue button
        continueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the ConsumerForm activity
                Intent intent = new Intent(ConsumerLoan.this, ConsumerForm.class);
                startActivity(intent);
            }
        });
    }

    private void calculatePayment() {
        String input = depositAmountInput.getText().toString();
        if (input.isEmpty()) {
            Toast.makeText(this, "Please enter a deposit amount", Toast.LENGTH_SHORT).show();
            return;
        }

        double depositAmount = Double.parseDouble(input);

        // Validate the deposit amount
        if (depositAmount >= 50000) {
            Toast.makeText(this, "Deposit amount should be less than ₹50,000", Toast.LENGTH_SHORT).show();
            return;
        }

        // Calculate total payment and monthly payment
        double totalPayment = depositAmount * (1 + INTEREST_RATE);
        double monthlyPayment = totalPayment / 12;

        // Update UI with calculated values
        loanAmountDisplay.setText(String.format("Your Loan Amount is: ₹ %.2f", depositAmount));
        interestRateDisplay.setText(String.format("Interest for 1 Year (12%%): ₹ %.2f", depositAmount * INTEREST_RATE));
        monthlyPaymentText.setText(String.format("Monthly Payment: ₹ %.2f", monthlyPayment));
        totalPaymentText.setText(String.format("Total Payment: ₹ %.2f", totalPayment));
    }
}
