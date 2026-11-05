package com.example.praktikum5app_intent;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnOpenSecond;
    Button btnOpenBrowser;
    Button btnCircleArea;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Button untuk membuka SecondActivity
        btnOpenSecond = findViewById(R.id.btnOpenSecond);

        btnOpenSecond.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    SecondActivity.class
            );
            startActivity(intent);
        });

        // Button untuk membuka browser
        btnOpenBrowser = findViewById(R.id.btnOpenBrowser);

        btnOpenBrowser.setOnClickListener(v -> {
            Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://www.unipma.ac.id")
            );
            startActivity(intent);
        });

        // Button untuk menghitung luas lingkaran
        btnCircleArea = findViewById(R.id.btnCircleArea);

        btnCircleArea.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    CircleAreaActivity.class
            );
            startActivity(intent);
        });
    }
}
