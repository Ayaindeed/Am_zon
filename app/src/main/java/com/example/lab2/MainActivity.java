package com.example.lab2;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import android.view.View;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    private int startCount = 0, stopCount = 0, resumeCount = 0, pauseCount = 0, destroyCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Setup category buttons
        CardView clothingBtn = findViewById(R.id.card_clothing);
        CardView electronicsBtn = findViewById(R.id.card_electronics);
        CardView homeBtn = findViewById(R.id.card_home);
        CardView beautyBtn = findViewById(R.id.card_beauty);


        clothingBtn.setOnClickListener(v -> openActivity(ClothingActivity.class));
        electronicsBtn.setOnClickListener(v -> openActivity(ElectronicsActivity.class));
        homeBtn.setOnClickListener(v -> openActivity(HomeActivity.class));
        beautyBtn.setOnClickListener(v -> openActivity(BeautyActivity.class));
    }

    private void openActivity(Class<?> cls) {
        Intent intent = new Intent(MainActivity.this, cls);
        startActivity(intent);
    }

    @Override
    protected void onStart() {
        super.onStart();
        startCount++;
        Toast.makeText(this, "onStart called " + startCount + " times", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        resumeCount++;
        Toast.makeText(this, "onResume called " + resumeCount + " times", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onPause() {
        super.onPause();
        pauseCount++;
        Toast.makeText(this, "onPause called " + pauseCount + " times", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onStop() {
        super.onStop();
        stopCount++;
        Toast.makeText(this, "onStop called " + stopCount + " times", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        destroyCount++;
        Toast.makeText(this, "onDestroy called " + destroyCount + " times", Toast.LENGTH_SHORT).show();
    }
}
