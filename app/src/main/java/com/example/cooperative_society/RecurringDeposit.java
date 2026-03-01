package com.example.cooperative_society; // Change to your package name

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

public class RecurringDeposit extends AppCompatActivity {

    private EditText monthlyDepositAmount;
    private RadioGroup tenureRadioGroup;
    private TextView resultTextView;
    private Button calculateButton, continueButton;

    // Interest rates based on tenure
    private static final double INTEREST_RATE_6_MONTHS = 0.04; // 4% for 6 months
    private static final double INTEREST_RATE_12_MONTHS = 0.05; // 5% for 1 year
    private static final double INTEREST_RATE_60_MONTHS = 0.06; // 6% for 5 years

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recurring_deposit);

        monthlyDepositAmount = findViewById(R.id.monthlyDepositAmount);
        tenureRadioGroup = findViewById(R.id.tenureRadioGroup);
        resultTextView = findViewById(R.id.resultTextView);
        calculateButton = findViewById(R.id.calculateButton);
        continueButton = findViewById(R.id.continueButton);

        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateMaturityAmount();
            }
        });

        continueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                goToFDForm(); // Call the method to navigate to FD form
            }
        });
    }

    private void calculateMaturityAmount() {
        String depositInput = monthlyDepositAmount.getText().toString();

        if (depositInput.isEmpty()) {
            Toast.makeText(this, "Please enter the monthly deposit amount", Toast.LENGTH_SHORT).show();
            return;
        }

        double monthlyDeposit = Double.parseDouble(depositInput);
        int tenureMonths = getSelectedTenure();
        double interestRate = getInterestRate(tenureMonths);

        if (tenureMonths == 0) {
            Toast.makeText(this, "Please select a tenure", Toast.LENGTH_SHORT).show();
            return;
        }

        double maturityAmount = (monthlyDeposit * tenureMonths) * (1 + (interestRate * tenureMonths / 12));

        resultTextView.setText("Maturity Amount: ₹" + String.format("%.2f", maturityAmount));
    }

    private int getSelectedTenure() {
        int selectedId = tenureRadioGroup.getCheckedRadioButtonId();
        RadioButton selectedRadioButton = findViewById(selectedId);

        if (selectedRadioButton != null) {
            switch (selectedRadioButton.getText().toString()) {
                case "6 months":
                    return 6;
                case "12 months":
                    return 12;
                case "60 months":
                    return 60;
            }
        }
        return 0;
    }

    private double getInterestRate(int tenureMonths) {
        switch (tenureMonths) {
            case 6:
                return INTEREST_RATE_6_MONTHS;
            case 12:
                return INTEREST_RATE_12_MONTHS;
            case 60:
                return INTEREST_RATE_60_MONTHS;
            default:
                return 0;
        }
    }

    private void showAlert(String message) {
        new AlertDialog.Builder(this)
                .setTitle("Alert")
                .setMessage(message)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }

    private void showReminder(String maturityDate) {
        new AlertDialog.Builder(this)
                .setTitle("Maturity Reminder")
                .setMessage("Your fixed deposit will mature on: " + maturityDate)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }

    private void goToFDForm() {
        Intent intent = new Intent(RecurringDeposit.this, FD_form.class); // Replace FD_form with your actual activity class name
        startActivity(intent);
    }
}
