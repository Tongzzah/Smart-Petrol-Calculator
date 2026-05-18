package com.example.smartpetrol; // Make sure this matches your project package name!

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Hide the top bar entirely for the splash screen
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Wait for 2.5 seconds (2500 milliseconds) and then open MainActivity
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, MainActivity.class);
            startActivity(intent);
            finish(); // Destroy the splash screen so the user can't press 'back' to it
        }, 2500);
    }
}