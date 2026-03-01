package com.example.cooperative_society; // Replace with your actual package name

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.cooperative_society.R;

public class jewelloan_form extends AppCompatActivity {

    private EditText editTextApplicantName, editTextAadhar, editTextMobile, editTextAddress;
    private EditText editTextLoanAmount, editTextLoanPurpose;
    private EditText editTextJewelType, editTextWeight, editTextPurity;
    private EditText editTextBankName, editTextAccountNumber, editTextIFSCCode;
    private Button buttonSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jewel_loan); // Make sure the layout name matches

        // Initialize EditText fields
        editTextApplicantName = findViewById(R.id.editTextApplicantName);
        editTextAadhar = findViewById(R.id.editTextAadhar);
        editTextMobile = findViewById(R.id.editTextMobile);
        editTextAddress = findViewById(R.id.editTextAddress);
        editTextLoanAmount = findViewById(R.id.editTextLoanAmount);
        editTextLoanPurpose = findViewById(R.id.editTextLoanPurpose);
        editTextJewelType = findViewById(R.id.editTextJewelType);
        editTextWeight = findViewById(R.id.editTextWeight);
        editTextPurity = findViewById(R.id.editTextPurity);
        editTextBankName = findViewById(R.id.editTextBankName);
        editTextAccountNumber = findViewById(R.id.editTextAccountNumber);
        editTextIFSCCode = findViewById(R.id.editTextIFSCCode);
        buttonSubmit = findViewById(R.id.buttonSubmit);

        // Set OnClickListener for the Submit button
        buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                submitApplication();
            }
        });
    }

    private void submitApplication() {
        // Validate all fields
        if (TextUtils.isEmpty(editTextApplicantName.getText().toString())) {
            editTextApplicantName.setError("Name is required");
            return;
        }

        String aadhar = editTextAadhar.getText().toString();
        if (TextUtils.isEmpty(aadhar) || aadhar.length() != 12) {
            editTextAadhar.setError("Aadhar Card No must be 12 digits");
            return;
        }

        String mobile = editTextMobile.getText().toString();
        if (TextUtils.isEmpty(mobile) || mobile.length() != 10) {
            editTextMobile.setError("Mobile No must be 10 digits");
            return;
        }

        if (TextUtils.isEmpty(editTextAddress.getText().toString())) {
            editTextAddress.setError("Address is required");
            return;
        }

        String loanAmount = editTextLoanAmount.getText().toString();
        if (TextUtils.isEmpty(loanAmount) || Integer.parseInt(loanAmount) <= 0) {
            editTextLoanAmount.setError("Valid Loan Amount is required");
            return;
        }

        if (TextUtils.isEmpty(editTextLoanPurpose.getText().toString())) {
            editTextLoanPurpose.setError("Purpose of Loan is required");
            return;
        }

        if (TextUtils.isEmpty(editTextJewelType.getText().toString())) {
            editTextJewelType.setError("Type of Jewel is required");
            return;
        }

        if (TextUtils.isEmpty(editTextWeight.getText().toString())) {
            editTextWeight.setError("Weight is required");
            return;
        }

        if (TextUtils.isEmpty(editTextPurity.getText().toString())) {
            editTextPurity.setError("Purity is required");
            return;
        }

        if (TextUtils.isEmpty(editTextBankName.getText().toString())) {
            editTextBankName.setError("Bank Name is required");
            return;
        }

        if (TextUtils.isEmpty(editTextAccountNumber.getText().toString())) {
            editTextAccountNumber.setError("Account Number is required");
            return;
        }

        if (TextUtils.isEmpty(editTextIFSCCode.getText().toString())) {
            editTextIFSCCode.setError("IFSC Code is required");
            return;
        }

        // If all validations are passed
        showSuccessDialog();
    }

    private void showSuccessDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Application Submitted");
        builder.setMessage("Your application is submitted successfully! We'll contact you later.");
        builder.setPositiveButton("OK", null);
        builder.show();
    }
}
