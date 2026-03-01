package com.example.cooperative_society; // Replace with your package name

import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ConsumerForm extends AppCompatActivity {

    private Button buttonSubmit, buttonUploadPayslip;
    private EditText editTextFullName, editTextAadhar, editTextMobile, editTextEmail;
    private EditText editTextEmployerName, editTextJobTitle, editTextEmploymentDuration;
    private EditText editTextIncomeSource, editTextMonthlyIncome;
    private EditText editTextBankName, editTextAccountNumber, editTextIFSCCode;
    private TextView textViewPayslip; // TextView to display the uploaded payslip file name
    private Uri payslipUri; // Uri to hold the selected PDF file

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consumer_form); // Use your XML layout file

        // Initialize the form fields
        editTextFullName = findViewById(R.id.editTextFullName);
        editTextAadhar = findViewById(R.id.editTextAadhar);
        editTextMobile = findViewById(R.id.editTextMobile);
        editTextEmail = findViewById(R.id.editTextEmail);

        editTextEmployerName = findViewById(R.id.editTextEmployerName);
        editTextJobTitle = findViewById(R.id.editTextJobTitle);
        editTextEmploymentDuration = findViewById(R.id.editTextEmploymentDuration);

        editTextIncomeSource = findViewById(R.id.editTextIncomeSource);
        editTextMonthlyIncome = findViewById(R.id.editTextMonthlyIncome);

        editTextBankName = findViewById(R.id.editTextBankName);
        editTextAccountNumber = findViewById(R.id.editTextAccountNumber);
        editTextIFSCCode = findViewById(R.id.editTextIFSCCode);

        // Initialize the buttons
        buttonSubmit = findViewById(R.id.buttonSubmit);
        buttonUploadPayslip = findViewById(R.id.buttonUploadPaySlip);
        textViewPayslip = findViewById(R.id.textViewPayslip);

        // Set an onClickListener for the Upload Payslip button
        buttonUploadPayslip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openFileChooser(); // Open file chooser to select a PDF
            }
        });

        // Set an onClickListener for the Submit button
        buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Validate form inputs
                if (validateInputs()) {
                    // Show a dialog box once the application is submitted
                    showSubmissionDialog();
                }
            }
        });
    }

    private void openFileChooser() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("application/pdf"); // Specify the type to PDF
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        startActivityForResult(Intent.createChooser(intent, "Select Payslip PDF"), 1);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            payslipUri = data.getData(); // Get the PDF file URI
            textViewPayslip.setText("Payslip Uploaded: " + payslipUri.getLastPathSegment());
        }
    }

    private boolean validateInputs() {
        // Your existing validation logic...
        // Full Name validation
        if (editTextFullName.getText().toString().trim().isEmpty()) {
            editTextFullName.setError("Full Name is required");
            return false;
        }

        // Aadhar validation (must be exactly 12 digits)
        String aadhar = editTextAadhar.getText().toString().trim();
        if (aadhar.isEmpty() || aadhar.length() != 12 || !aadhar.matches("\\d+")) {
            editTextAadhar.setError("Valid 12-digit Aadhar Number is required");
            return false;
        }

        // Mobile Number validation (must be exactly 10 digits)
        String mobile = editTextMobile.getText().toString().trim();
        if (mobile.isEmpty() || mobile.length() != 10 || !mobile.matches("\\d+")) {
            editTextMobile.setError("Valid 10-digit Mobile Number is required");
            return false;
        }

        // Email validation (must match standard email format)
        String email = editTextEmail.getText().toString().trim();
        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editTextEmail.setError("Valid Email is required");
            return false;
        }

        // Employment details validation (only required if employment fields are filled)
        if (!editTextEmployerName.getText().toString().trim().isEmpty() ||
                !editTextJobTitle.getText().toString().trim().isEmpty() ||
                !editTextEmploymentDuration.getText().toString().trim().isEmpty()) {

            if (editTextEmployerName.getText().toString().trim().isEmpty()) {
                editTextEmployerName.setError("Employer Name is required");
                return false;
            }
            if (editTextJobTitle.getText().toString().trim().isEmpty()) {
                editTextJobTitle.setError("Job Title is required");
                return false;
            }
            if (editTextEmploymentDuration.getText().toString().trim().isEmpty()) {
                editTextEmploymentDuration.setError("Employment Duration is required");
                return false;
            }
        }

        // Income validation (must be numeric and not empty)
        String income = editTextMonthlyIncome.getText().toString().trim();
        if (income.isEmpty() || !income.matches("\\d+(\\.\\d+)?")) {
            editTextMonthlyIncome.setError("Valid Monthly Income is required");
            return false;
        }

        // Bank details validation (non-empty and proper format)
        if (!editTextBankName.getText().toString().trim().isEmpty() ||
                !editTextAccountNumber.getText().toString().trim().isEmpty() ||
                !editTextIFSCCode.getText().toString().trim().isEmpty()) {

            if (editTextBankName.getText().toString().trim().isEmpty()) {
                editTextBankName.setError("Bank Name is required");
                return false;
            }
            if (editTextAccountNumber.getText().toString().trim().isEmpty()) {
                editTextAccountNumber.setError("Account Number is required");
                return false;
            }
            if (editTextIFSCCode.getText().toString().trim().isEmpty()) {
                editTextIFSCCode.setError("IFSC Code is required");
                return false;
            }
        }

        return true; // All inputs are valid
    }

    private void showSubmissionDialog() {
        // Create an AlertDialog builder
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Application Submitted");
        builder.setMessage("Your application has been submitted successfully. We will contact you soon.");
        builder.setPositiveButton("OK", null); // Dismiss the dialog when OK is clicked
        builder.show(); // Show the dialog
    }
}
