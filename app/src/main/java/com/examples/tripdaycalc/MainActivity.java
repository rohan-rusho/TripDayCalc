package com.examples.tripdaycalc;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextBudget, editTextDays;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textTripDayCalcResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextBudget = findViewById(R.id.editTextBudget);
        editTextDays = findViewById(R.id.editTextDays);
        btnCalc = findViewById(R.id.btnCalculateTripDayCalc);
        btnCopy = findViewById(R.id.btnCopyTripDayCalc);
        btnShare = findViewById(R.id.btnShareTripDayCalc);
        btnReset = findViewById(R.id.btnResetTripDayCalc);
        resultCard = findViewById(R.id.resultCardTripDayCalc);
        textTripDayCalcResult = findViewById(R.id.textTripDayCalcResult);

        resultCard.setVisibility(View.VISIBLE);
        textTripDayCalcResult.setText("Daily allowance will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateTripDayCalc();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateTripDayCalc() {
        String budgetStr = editTextBudget.getText().toString().trim();
        String daysStr = editTextDays.getText().toString().trim();

        if (budgetStr.isEmpty() || daysStr.isEmpty()) {
            Toast.makeText(this, "Enter budget and days.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double budget = Double.parseDouble(budgetStr);
            double days = Double.parseDouble(daysStr);

            if (budget < 0 || days <= 0) {
                Toast.makeText(this, "Budget must be non-negative, days positive.", Toast.LENGTH_SHORT).show();
                return;
            }

            double allowance = budget / days;
            String example = "Example: For a trip budget of 70,000 over 14 days:\n"
                    + "70,000 ÷ 14 = 5,000 per day";
            resultText = "Daily allowance: " + format.format(allowance) + "\n\n" + example;
            textTripDayCalcResult.setText(resultText);

            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("TripDayCalc Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextBudget.setText("");
        editTextDays.setText("");
        resultText = "";
        textTripDayCalcResult.setText("Daily allowance will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}