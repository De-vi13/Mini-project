package com.example.cooperative_society;

import android.content.Context;
import android.content.SharedPreferences;

public class LanguagePreferenceManager {

    private static final String PREF_NAME = "language_pref";
    private static final String KEY_LANGUAGE = "language_key";

    // Method to set the language preference
    public static void setLanguage(Context context, String language) {
        SharedPreferences preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString(KEY_LANGUAGE, language);
        editor.apply(); // Save the selected language
    }

    // Method to get the saved language preference, default is English ("en")
    public static String getLanguage(Context context) {
        SharedPreferences preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return preferences.getString(KEY_LANGUAGE, "en");
    }
}
