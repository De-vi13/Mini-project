package com.example.cooperative_society;

import android.Manifest;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.util.Calendar;

public class FD_form extends AppCompatActivity {

    private static final int REQUEST_CAMERA_PERMISSION = 100;
    private static final int REQUEST_IMAGE_CAPTURE = 101;

    private EditText dateOfApplying, aadharNo, accountNo, memberId, customerName, guardianName;
    private CheckBox selfOnly, eitherOrSurvivor, formerOrSurvivor, anyOneOrSurvivor, jointly;
    private CheckBox individual, individualStaff, seniorCitizen, institution, governmentOrg, cooperativeSociety, partnerFirm;
    private Button uploadPhoto, submitButton;
    private ImageView photoPreview;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fd_form);

        // Initialize fields
        dateOfApplying = findViewById(R.id.dateOfApplying);
        aadharNo = findViewById(R.id.aadharNo);
        accountNo = findViewById(R.id.accountNo);
        memberId = findViewById(R.id.memberId);
        customerName = findViewById(R.id.customerName);
        guardianName = findViewById(R.id.guardianName);
        selfOnly = findViewById(R.id.selfOnly);
        eitherOrSurvivor = findViewById(R.id.eitherOrSurvivor);
        formerOrSurvivor = findViewById(R.id.formerOrSurvivor);
        anyOneOrSurvivor = findViewById(R.id.anyOneOrSurvivor);
        jointly = findViewById(R.id.jointly);
        individual = findViewById(R.id.individual);
        individualStaff = findViewById(R.id.individualStaff);
        seniorCitizen = findViewById(R.id.seniorCitizen);
        institution = findViewById(R.id.institution);
        governmentOrg = findViewById(R.id.governmentOrg);
        cooperativeSociety = findViewById(R.id.cooperativeSociety);
        partnerFirm = findViewById(R.id.partnerFirm);
        uploadPhoto = findViewById(R.id.uploadPhoto);
        submitButton = findViewById(R.id.submitButton);
        photoPreview = findViewById(R.id.photo_preview); // Add ImageView to display uploaded photo

        // Date Picker for Date of Applying
        dateOfApplying.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final Calendar calendar = Calendar.getInstance();
                int day = calendar.get(Calendar.DAY_OF_MONTH);
                int month = calendar.get(Calendar.MONTH);
                int year = calendar.get(Calendar.YEAR);

                DatePickerDialog datePickerDialog = new DatePickerDialog(FD_form.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                                dateOfApplying.setText(dayOfMonth + "/" + (monthOfYear + 1) + "/" + year);
                            }
                        }, year, month, day);
                datePickerDialog.show();
            }
        });

        // Upload Photo Button Functionality
        uploadPhoto.setOnClickListener(v -> {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.CAMERA},
                        REQUEST_CAMERA_PERMISSION);
            } else {
                openCamera();
            }
        });

        // Submit Button Functionality
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateForm()) {
                    // Show confirmation dialog if form is valid
                    new AlertDialog.Builder(FD_form.this)
                            .setTitle("Application Submitted")
                            .setMessage("Your application is submitted, we will contact you soon.")
                            .setPositiveButton("OK", null)
                            .show();
                }
            }
        });
    }

    // Method to open the camera
    private void openCamera() {
        Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (cameraIntent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(cameraIntent, REQUEST_IMAGE_CAPTURE);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_IMAGE_CAPTURE && resultCode == RESULT_OK) {
            Bundle extras = data.getExtras();
            Bitmap imageBitmap = (Bitmap) extras.get("data");
            photoPreview.setImageBitmap(imageBitmap);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openCamera();
            } else {
                Toast.makeText(this, "Camera permission is required to take photos", Toast.LENGTH_SHORT).show();
            }
        }
    }

    // Validation Method
    private boolean validateForm() {
        boolean isValid = true;

        // Validate Date of Applying
        if (dateOfApplying.getText().toString().trim().isEmpty()) {
            dateOfApplying.setError("Please select a date.");
            isValid = false;
        }

        // Validate Aadhar Number (Check if it's 12 digits)
        String aadhar = aadharNo.getText().toString().trim();
        if (aadhar.isEmpty() || aadhar.length() != 12) {
            aadharNo.setError("Please enter a valid 12-digit Aadhar number.");
            isValid = false;
        }

        // Validate Account Number
        if (accountNo.getText().toString().trim().isEmpty()) {
            accountNo.setError("Please enter the account number.");
            isValid = false;
        }

        // Validate Member ID
        if (memberId.getText().toString().trim().isEmpty()) {
            memberId.setError("Please enter the member ID.");
            isValid = false;
        }

        // Validate Customer Name
        if (customerName.getText().toString().trim().isEmpty()) {
            customerName.setError("Please enter the customer's name.");
            isValid = false;
        }

        // Validate Guardian Name
        if (guardianName.getText().toString().trim().isEmpty()) {
            guardianName.setError("Please enter the guardian's name.");
            isValid = false;
        }

        // Validate Nomination CheckBoxes
        if (!selfOnly.isChecked() && !eitherOrSurvivor.isChecked() && !formerOrSurvivor.isChecked() &&
                !anyOneOrSurvivor.isChecked() && !jointly.isChecked()) {
            Toast.makeText(this, "Please select a nomination option.", Toast.LENGTH_LONG).show();
            isValid = false;
        }

        // Validate Account Type CheckBoxes
        if (!individual.isChecked() && !individualStaff.isChecked() && !seniorCitizen.isChecked() &&
                !institution.isChecked() && !governmentOrg.isChecked() && !cooperativeSociety.isChecked() && !partnerFirm.isChecked()) {
            Toast.makeText(this, "Please select an account type.", Toast.LENGTH_LONG).show();
            isValid = false;
        }

        return isValid;
    }
}
