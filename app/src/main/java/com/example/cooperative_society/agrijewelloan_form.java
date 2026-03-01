package com.example.cooperative_society; // Change this to your app package name

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class agrijewelloan_form extends AppCompatActivity {

    EditText editTextApplicantName, editTextAadhar, editTextMobile, editTextAddress,
            editTextLoanAmount, editTextLoanPurpose, editTextJewelType,
            editTextWeight, editTextPurity, editTextAgricultureType,
            editTextLandArea, editTextAnnualIncome, editTextBankName,
            editTextAccountNumber, editTextIFSCCode;

    Button buttonSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agrijewelloan_form);

        // Initialize EditTexts
        editTextApplicantName = findViewById(R.id.editTextApplicantName);
        editTextAadhar = findViewById(R.id.editTextAadhar);
        editTextMobile = findViewById(R.id.editTextMobile);
        editTextAddress = findViewById(R.id.editTextAddress);
        editTextLoanAmount = findViewById(R.id.editTextLoanAmount);
        editTextLoanPurpose = findViewById(R.id.editTextLoanPurpose);
        editTextJewelType = findViewById(R.id.editTextJewelType);
        editTextWeight = findViewById(R.id.editTextWeight);
        editTextPurity = findViewById(R.id.editTextPurity);
        editTextAgricultureType = findViewById(R.id.editTextAgricultureType);
        editTextLandArea = findViewById(R.id.editTextLandArea);
        editTextAnnualIncome = findViewById(R.id.editTextAnnualIncome);
        editTextBankName = findViewById(R.id.editTextBankName);
        editTextAccountNumber = findViewById(R.id.editTextAccountNumber);
        editTextIFSCCode = findViewById(R.id.editTextIFSCCode);

        // Initialize Submit Button
        buttonSubmit = findViewById(R.id.buttonSubmit);
        buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                submitApplication();
            }
        });
    }

    private void submitApplication() {
        // Get input values
        String applicantName = editTextApplicantName.getText().toString().trim();
        String aadhar = editTextAadhar.getText().toString().trim();
        String mobile = editTextMobile.getText().toString().trim();
        String address = editTextAddress.getText().toString().trim();
        String loanAmount = editTextLoanAmount.getText().toString().trim();
        String loanPurpose = editTextLoanPurpose.getText().toString().trim();
        String jewelType = editTextJewelType.getText().toString().trim();
        String weight = editTextWeight.getText().toString().trim();
        String purity = editTextPurity.getText().toString().trim();
        String agricultureType = editTextAgricultureType.getText().toString().trim();
        String landArea = editTextLandArea.getText().toString().trim();
        String annualIncome = editTextAnnualIncome.getText().toString().trim();
        String bankName = editTextBankName.getText().toString().trim();
        String accountNumber = editTextAccountNumber.getText().toString().trim();
        String ifscCode = editTextIFSCCode.getText().toString().trim();

        // Validate inputs deeply
        if (applicantName.isEmpty() || aadhar.isEmpty() || mobile.isEmpty() ||
                address.isEmpty() || loanAmount.isEmpty() || loanPurpose.isEmpty() ||
                jewelType.isEmpty() || weight.isEmpty() || purity.isEmpty() ||
                agricultureType.isEmpty() || landArea.isEmpty() || annualIncome.isEmpty() ||
                bankName.isEmpty() || accountNumber.isEmpty() || ifscCode.isEmpty()) {

            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Additional validations
        if (!isValidAadhar(aadhar)) {
            editTextAadhar.setError("Invalid Aadhar Number");
            return;
        }

        if (!isValidMobile(mobile)) {
            editTextMobile.setError("Invalid Mobile Number");
            return;
        }

        if (!isValidLoanAmount(loanAmount)) {
            editTextLoanAmount.setError("Loan Amount must be a positive number");
            return;
        }

        if (!isValidWeight(weight)) {
            editTextWeight.setError("Weight must be a positive number");
            return;
        }

        if (!isValidPurity(purity)) {
            editTextPurity.setError("Purity must be a valid percentage");
            return;
        }

        // Here you can add code to save the application details to a database or send it to a server

        // Display success dialog
        showSuccessDialog();

        // Clear input fields after submission
        clearFields();
    }

    private boolean isValidAadhar(String aadhar) {
        return aadhar.matches("\\d{12}"); // Validates 12-digit Aadhar number
    }

    private boolean isValidMobile(String mobile) {
        return mobile.matches("\\d{10}"); // Validates 10-digit mobile number
    }

    private boolean isValidLoanAmount(String loanAmount) {
        try {
            return Double.parseDouble(loanAmount) > 0; // Ensures loan amount is a positive number
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isValidWeight(String weight) {
        try {
            return Double.parseDouble(weight) > 0; // Ensures weight is a positive number
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isValidPurity(String purity) {
        try {
            double purityValue = Double.parseDouble(purity);
            return purityValue > 0 && purityValue <= 100; // Ensures purity is between 0 and 100
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private void showSuccessDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Application Submitted")
                .setMessage("Your application has been submitted successfully! We'll contact you soon.")
                .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                })
                .setIcon(android.R.drawable.ic_dialog_info)
                .show();
    }

    private void clearFields() {
        editTextApplicantName.setText("");
        editTextAadhar.setText("");
        editTextMobile.setText("");
        editTextAddress.setText("");
        editTextLoanAmount.setText("");
        editTextLoanPurpose.setText("");
        editTextJewelType.setText("");
        editTextWeight.setText("");
        editTextPurity.setText("");
        editTextAgricultureType.setText("");
        editTextLandArea.setText("");
        editTextAnnualIncome.setText("");
        editTextBankName.setText("");
        editTextAccountNumber.setText("");
        editTextIFSCCode.setText("");
    }
}
