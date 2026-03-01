package com.example.cooperative_society;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CropLoan extends AppCompatActivity {

    // Society Details
    private EditText editTextSocietyName, editTextSocietyRegistrationNo, editTextBlock, editTextDistrict;

    // Personal Details
    private EditText editTextAadharCard, editTextName, editTextGuardianName, editTextDOB, editTextAge, editTextMobile;
    private RadioGroup radioGroupGender;
    private RadioButton radioButtonGender;

    // Address Details
    private EditText editTextDoorNo, editTextStreetName, editTextVillageName, editTextDistrictName, editTextState, editTextPincode;

    // Loan Details
    private EditText editTextLoanAmount, editTextLoanPurpose, editTextCropType, editTextAmountRequested, editTextAreaOfLand,
            editTextPreviousCrop, editTextPreviousYield;
    private RadioGroup radioGroupLandOwnership;
    private RadioButton radioButtonLandOwnership;
    private EditText editTextBankName, editTextAccountNumber, editTextIFSCCode;

    // Patta Details
    private EditText editTextPattaNo, editTextSurveyNo, editSubDivisionNo, editTextOwnername;

    // Submit Button
    private Button buttonSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crop_loan);

        // Society Details
        editTextSocietyName = findViewById(R.id.editTextSocietyName);
        editTextSocietyRegistrationNo = findViewById(R.id.editTextSocietyRegistrationNo);
        editTextBlock = findViewById(R.id.editTextBlock);
        editTextDistrict = findViewById(R.id.editTextDistrict);

        // Personal Details
        editTextAadharCard = findViewById(R.id.editTextAadharCard);
        editTextName = findViewById(R.id.editTextName);
        editTextGuardianName = findViewById(R.id.editTextGuardianName);
        editTextDOB = findViewById(R.id.editTextDOB);
        editTextAge = findViewById(R.id.editTextAge);
        editTextMobile = findViewById(R.id.editTextMobile);
        radioGroupGender = findViewById(R.id.radioGroupGender);

        // Address Details
        editTextDoorNo = findViewById(R.id.editTextDoorNo);
        editTextStreetName = findViewById(R.id.editTextStreetName);
        editTextVillageName = findViewById(R.id.editTextVillageName);
        editTextDistrictName = findViewById(R.id.editTextDistrictName);
        editTextState = findViewById(R.id.editTextState);
        editTextPincode = findViewById(R.id.editTextPincode);

        // Loan Details
        editTextLoanAmount = findViewById(R.id.editTextLoanAmount);
        editTextLoanPurpose = findViewById(R.id.editTextLoanPurpose);
        editTextCropType = findViewById(R.id.editTextCropType);
        editTextAmountRequested = findViewById(R.id.editTextAmountRequested);
        editTextAreaOfLand = findViewById(R.id.editTextAreaOfLand);
        editTextPreviousCrop = findViewById(R.id.editTextPreviousCrop);
        editTextPreviousYield = findViewById(R.id.editTextPreviousYield);
        radioGroupLandOwnership = findViewById(R.id.radioGroupLandOwnership);
        editTextBankName = findViewById(R.id.editTextBankName);
        editTextAccountNumber = findViewById(R.id.editTextAccountNumber);
        editTextIFSCCode = findViewById(R.id.editTextIFSCCode);

        // Patta Details
        editTextPattaNo = findViewById(R.id.editTextPattaNo);
        editTextSurveyNo = findViewById(R.id.editTextSurveyNo);
        editSubDivisionNo = findViewById(R.id.editSubDivisionNo);
        editTextOwnername = findViewById(R.id.editTextOwnername);

        // Submit Button
        buttonSubmit = findViewById(R.id.buttonSubmit);

        buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateForm()) {
                    showSubmissionDialog();
                }
            }
        });
    }

    private boolean validateForm() {
        // Society Details validation
        if (TextUtils.isEmpty(editTextSocietyName.getText().toString())) {
            editTextSocietyName.setError("Society Name is required!");
            return false;
        }
        if (TextUtils.isEmpty(editTextSocietyRegistrationNo.getText().toString())) {
            editTextSocietyRegistrationNo.setError("Society Registration No is required!");
            return false;
        }

        // Personal Details validation
        if (TextUtils.isEmpty(editTextAadharCard.getText().toString())) {
            editTextAadharCard.setError("Aadhar Card No is required!");
            return false;
        }
        if (TextUtils.isEmpty(editTextName.getText().toString())) {
            editTextName.setError("Name is required!");
            return false;
        }

        // Gender validation
        int selectedGenderId = radioGroupGender.getCheckedRadioButtonId();
        if (selectedGenderId == -1) {
            Toast.makeText(this, "Please select your gender", Toast.LENGTH_SHORT).show();
            return false;
        } else {
            radioButtonGender = findViewById(selectedGenderId);
        }

        // Address Details validation
        if (TextUtils.isEmpty(editTextPincode.getText().toString())) {
            editTextPincode.setError("Pincode is required!");
            return false;
        }

        // Loan Details validation
        if (TextUtils.isEmpty(editTextLoanAmount.getText().toString())) {
            editTextLoanAmount.setError("Loan Amount is required!");
            return false;
        }

        // Land Ownership validation
        int selectedLandOwnershipId = radioGroupLandOwnership.getCheckedRadioButtonId();
        if (selectedLandOwnershipId == -1) {
            Toast.makeText(this, "Please select Land Ownership Status", Toast.LENGTH_SHORT).show();
            return false;
        } else {
            radioButtonLandOwnership = findViewById(selectedLandOwnershipId);
        }

        // Patta Details validation
        if (TextUtils.isEmpty(editTextPattaNo.getText().toString())) {
            editTextPattaNo.setError("Patta Details are required!");
            return false;
        }

        return true; // All validations passed
    }

    private void showSubmissionDialog() {
        // Show confirmation dialog on successful submission
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("Your application is submitted successfully. We'll contact you soon.")
                .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });
        AlertDialog dialog = builder.create();
        dialog.show();
    }
}
