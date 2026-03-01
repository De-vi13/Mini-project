package com.example.cooperative_society;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class calculate_jewelloan extends AppCompatActivity {

    private EditText gramsInput;
    private TextView loanAmountText, interestText;
    private Button calculateButton, continueButton;

    private final double loanAmountPerGram = 4800; // Loan amount per gram

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculate_jewelloan);

        // Initialize views
        gramsInput = findViewById(R.id.grams_input);
        loanAmountText = findViewById(R.id.loan_amount_text);
        interestText = findViewById(R.id.interest_text);
        calculateButton = findViewById(R.id.calculate_button);
        continueButton = findViewById(R.id.continue_button);

        // Calculate Button functionality
        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String gramsStr = gramsInput.getText().toString();

                if (gramsStr.isEmpty()) {
                    Toast.makeText(calculate_jewelloan.this, "Please enter the number of grams", Toast.LENGTH_SHORT).show();
                    return;
                }

                double grams = Double.parseDouble(gramsStr);

                // Calculate loan amount using the loanAmountPerGram
                double totalLoanAmount = grams * loanAmountPerGram;
                loanAmountText.setText("Your loan amount is: ₹ " + totalLoanAmount);

                // Calculate interest (10.50% for 1 year)
                double interest = totalLoanAmount * 0.105;
                interestText.setText("Interest for 1 year (10.50%): ₹ " + interest);
            }
        });

        // Continue Button functionality - navigate to the Jewelry Loan Form
        continueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Intent to navigate to the JewelryLoanForm activity
                Intent intent = new Intent(calculate_jewelloan.this, jewelloan_form.class);
                startActivity(intent);
            }
        });
    }
}
