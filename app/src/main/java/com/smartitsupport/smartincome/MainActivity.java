package com.smartitsupport.smartincome;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextBinaryA, editTextBinaryB;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textBinarySumResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextBinaryA = findViewById(R.id.editTextBinaryA);
        editTextBinaryB = findViewById(R.id.editTextBinaryB);
        btnCalculate = findViewById(R.id.btnCalculateBinarySum);
        btnCopy = findViewById(R.id.btnCopyBinarySum);
        btnShare = findViewById(R.id.btnShareBinarySum);
        btnReset = findViewById(R.id.btnResetBinarySum);
        resultCard = findViewById(R.id.resultCardBinarySum);
        textBinarySumResult = findViewById(R.id.textBinarySumResult);

        resultCard.setVisibility(View.VISIBLE);
        textBinarySumResult.setText("Binary result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateBinarySum();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateBinarySum() {
        String aStr = editTextBinaryA.getText().toString().trim();
        String bStr = editTextBinaryB.getText().toString().trim();

        if (aStr.isEmpty() || bStr.isEmpty()) {
            Toast.makeText(this, "Enter both binary numbers.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int a = Integer.parseInt(aStr, 2);
            int b = Integer.parseInt(bStr, 2);
            int sum = a + b;
            String sumBinary = Integer.toBinaryString(sum);
            resultText = String.format("Sum: %s\nA: %s\nB: %s", sumBinary, aStr, bStr);
            textBinarySumResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid binary numbers (0/1).", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("BinarySum Result", resultText);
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
        editTextBinaryA.setText("");
        editTextBinaryB.setText("");
        resultText = "";
        textBinarySumResult.setText("Binary result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}