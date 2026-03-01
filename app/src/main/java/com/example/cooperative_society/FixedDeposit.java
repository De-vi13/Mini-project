package com.example.cooperative_society;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent; // Add this import
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class FixedDeposit extends AppCompatActivity {

    private EditText depositAmountEditText;
    private RadioGroup tenureRadioGroup;
    private Button calculateButton;
    private Button continueButton; // Add this
    private TextView resultTextView;

    private static final double INTEREST_RATE = 0.05; // 5% interest rate

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fixed_deposit);

        depositAmountEditText = findViewById(R.id.depositAmount);
        tenureRadioGroup = findViewById(R.id.tenureRadioGroup);
        calculateButton = findViewById(R.id.calculateButton);
        continueButton = findViewById(R.id.continueButton); // Initialize the button
        resultTextView = findViewById(R.id.resultTextView);

        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateFD();
            }
        });

        // Set OnClickListener for continueButton
        continueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                goToFDForm(); // Call method to navigate to next activity
            }
        });
    }

    private void calculateFD() {
        String depositAmountStr = depositAmountEditText.getText().toString();
        if (depositAmountStr.isEmpty()) {
            showAlert("Please enter the deposit amount.");
            return;
        }

        double depositAmount = Double.parseDouble(depositAmountStr);
        int tenure = getSelectedTenure();
        if (tenure == -1) {
            showAlert("Please select a tenure option.");
            return;
        }

        // Calculate interest and maturity amount
        double interest = depositAmount * INTEREST_RATE * tenure;
        double maturityAmount = depositAmount + interest;

        // Calculate maturity date
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.YEAR, tenure); // Use years directly for adding
        Date maturityDate = calendar.getTime();
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        String formattedDate = dateFormat.format(maturityDate);

        // Show results without penalty, just interest and maturity amount
        resultTextView.setText(String.format("Interest Amount: %.2f\nMaturity Amount: %.2f\nMaturity Date: %s", interest, maturityAmount, formattedDate));

        // Notify user for maturity
        showReminder(formattedDate);
    }

    private int getSelectedTenure() {
        int selectedId = tenureRadioGroup.getCheckedRadioButtonId();
        if (selectedId == -1) {
            return -1; // No selection
        }
        RadioButton selectedRadioButton = findViewById(selectedId);
        String tenureText = selectedRadioButton.getText().toString();

        switch (tenureText) {
            case "6 months":
                return 1; // Return 1 for 6 months (to be treated as 0.5 years in calculations)
            case "1 year":
                return 1; // Return 1 for 1 year
            case "5 years":
                return 5; // Return 5 for 5 years
            default:
                return -1; // Invalid option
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
        Intent intent = new Intent(FixedDeposit.this, FD_form.class); // Replace FDFromActivity with your actual activity class name
        startActivity(intent);
    }
}
