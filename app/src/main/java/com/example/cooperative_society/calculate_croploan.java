package com.example.cooperative_society;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class calculate_croploan extends AppCompatActivity {

    private EditText acreInput;
    private TextView loanAmountText, interestText;
    private Button calculateButton, continueButton;

    private final double loanAmountPerAcre = 50000; // Default loan amount per acre

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculate_croploan);

        // Initialize views
        acreInput = findViewById(R.id.acre_input);
        loanAmountText = findViewById(R.id.loan_amount_text);
        interestText = findViewById(R.id.interest_text);
        calculateButton = findViewById(R.id.calculate_button);
        continueButton = findViewById(R.id.continue_button);

        // Calculate Button functionality
        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String acreStr = acreInput.getText().toString();

                if (acreStr.isEmpty()) {
                    Toast.makeText(calculate_croploan.this, "Please enter the number of acres", Toast.LENGTH_SHORT).show();
                    return;
                }

                double acres = Double.parseDouble(acreStr);

                // Calculate loan amount using the default loanAmountPerAcre
                double totalLoanAmount = acres * loanAmountPerAcre;
                loanAmountText.setText("Your loan amount is: ₹ " + totalLoanAmount);

                // Calculate interest (7% for 1 year)
                double interest = totalLoanAmount * 0.07;
                interestText.setText("Interest for 1 year (7%): ₹ " + interest);
            }
        });

        // Continue Button functionality - navigate to Crop Loan Form
        continueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Intent to navigate to the CropLoanForm activity
                Intent intent = new Intent(calculate_croploan.this, CropLoan.class);
                startActivity(intent);
            }
        });
    }
}
