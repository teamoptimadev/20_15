package com.example.a20_15;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    CheckBox chkRice, chkOil, chkSugar, chkMilk;
    Button btnCalculate;
    TextView textBill;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        chkRice = findViewById(R.id.chkRice);
        chkOil = findViewById(R.id.chkOil);
        chkSugar = findViewById(R.id.chkSugar);
        chkMilk = findViewById(R.id.chkMilk);

        btnCalculate = findViewById(R.id.btnCalculate);
        textBill = findViewById(R.id.textBill);

        btnCalculate.setOnClickListener(v -> {
            int total = 0;

            if (chkRice.isChecked()) total += 50;
            if (chkOil.isChecked()) total += 100;
            if (chkSugar.isChecked()) total += 40;
            if (chkMilk.isChecked()) total += 30;

            if (total == 0) {
                textBill.setText("Please select at least one item.");
                return;
            }

            double gst = total * 0.18;
            double finalAmount = total + gst;

            String bill =
                    "Total (before GST): ₹" + total + "\n" +
                            "GST (18%): ₹" + String.format("%.2f", gst) + "\n" +
                            "Final Amount: ₹" + String.format("%.2f", finalAmount);

            // 🔥 SEND DATA TO SECOND ACTIVITY
            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            intent.putExtra("bill_details", bill);
            startActivity(intent);
        });
    }
}
