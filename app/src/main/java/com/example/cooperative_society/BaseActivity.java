package com.example.cooperative_society;

import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class BaseActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Apply the saved language setting
        applySavedLanguage();

        // Set smaller text size for Tamil TextViews
        setTamilTextSize(findViewById(android.R.id.content)); // Adjust text size for the entire activity
    }

    private void applySavedLanguage() {
        SharedPreferences preferences = getSharedPreferences("app_language", MODE_PRIVATE);
        String language = preferences.getString("language", "en"); // Default to English
        changeLanguage(language);
    }

    private void changeLanguage(String languageCode) {
        Locale locale = new Locale(languageCode);
        Locale.setDefault(locale);
        Configuration config = new Configuration();
        config.setLocale(locale); // Updated to use setLocale for API level 17 and above
        getResources().updateConfiguration(config, getResources().getDisplayMetrics());
    }

    private void setTamilTextSize(View view) {
        SharedPreferences preferences = getSharedPreferences("app_language", MODE_PRIVATE);
        String language = preferences.getString("language", "en");

        // Check if the current language is Tamil
        if (language.equals("ta")) { // "ta" is the language code for Tamil
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                // Set smaller text size for Tamil
                textView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10); // Set the desired smaller size
            } else if (view instanceof ViewGroup) {
                ViewGroup group = (ViewGroup) view;
                for (int i = 0; i < group.getChildCount(); i++) {
                    setTamilTextSize(group.getChildAt(i)); // Recursive call to adjust all child views
                }
            }
        }
    }
}
