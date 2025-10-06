package com.example.lab2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class BeautyActivity extends AppCompatActivity {

    private Button buttonHome, buttonElectronics;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_beauty_activity); // <- correct layout

        buttonHome = findViewById(R.id.button_home);
        buttonElectronics = findViewById(R.id.button_electronics);

        // Navigate to MainActivity
        buttonHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(BeautyActivity.this, MainActivity.class));
            }
        });

        // Navigate to ElectronicsActivity
        buttonElectronics.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(BeautyActivity.this, ElectronicsActivity.class));
            }
        });
    }
}
