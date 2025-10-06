package com.example.lab2;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class ElectronicsActivity extends AppCompatActivity {

    private Button buttonHome, buttonElectronics; // buttons in this layout

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_electronics); // <- correct layout

        // Find buttons
        buttonHome = findViewById(R.id.button_home);
        buttonElectronics = findViewById(R.id.button_electronics);

        // Go back to MainActivity
        buttonHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(ElectronicsActivity.this, MainActivity.class));
            }
        });

        // Go to ElectronicsActivity (optional, can skip if already here)
        buttonElectronics.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(ElectronicsActivity.this, ElectronicsActivity.class));
            }
        });
    }
}
