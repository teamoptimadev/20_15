package com.example.a20_15;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    Button btnBack;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        // Initialize views
        resultText = findViewById(R.id.resultText);
        btnBack = findViewById(R.id.btnBack);

        // Get data from Intent
        String bill = getIntent().getStringExtra("bill_details");

        if (bill != null) {
            resultText.setText(bill);
        } else {
            resultText.setText("No data received");
        }

        // Back button logic
        btnBack.setOnClickListener(v -> finish());
    }
}