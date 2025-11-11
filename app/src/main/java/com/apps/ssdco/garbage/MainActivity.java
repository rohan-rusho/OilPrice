package com.apps.ssdco.garbage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Toast;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText inputPricePerUnit;
    private SeekBar seekQuantity;
    private TextView labelQuantity;
    private AppCompatButton btnCalculateOil, btnCopyOil, btnShareOil, btnResetOil;
    private CardView resultCardOilPrice;
    private TextView textOilResult;
    private String oilResultText = "";
    private int currentQuantity = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputPricePerUnit = findViewById(R.id.inputPricePerUnit);
        seekQuantity = findViewById(R.id.seekQuantity);
        labelQuantity = findViewById(R.id.labelQuantity);
        btnCalculateOil = findViewById(R.id.btnCalculateOil);
        btnCopyOil = findViewById(R.id.btnCopyOil);
        btnShareOil = findViewById(R.id.btnShareOil);
        btnResetOil = findViewById(R.id.btnResetOil);
        resultCardOilPrice = findViewById(R.id.resultCardOilPrice);
        textOilResult = findViewById(R.id.textOilResult);

        // SeekBar with values from 1 to 20
        seekQuantity.setMax(19); // 1 + 19 = 20; progress starts at 0
        seekQuantity.setProgress(0);
        labelQuantity.setText("Select Quantity: 1 kg");

        seekQuantity.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                currentQuantity = progress + 1; // 1 to 20
                labelQuantity.setText("Select Quantity: " + currentQuantity + " kg");
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) { }
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) { }
        });

        btnCalculateOil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateTotalPrice();
            }
        });

        btnCopyOil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyOilResult();
            }
        });

        btnShareOil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareOilResult();
            }
        });

        btnResetOil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAll();
            }
        });
    }

    private void calculateTotalPrice() {
        String priceStr = inputPricePerUnit.getText().toString().trim();

        if(TextUtils.isEmpty(priceStr)) {
            Toast.makeText(this, "Please enter price per unit", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double pricePerUnit = Double.parseDouble(priceStr);
            double totalPrice = pricePerUnit * currentQuantity;
            oilResultText = String.format("Total Price for %d kg: %.2f", currentQuantity, totalPrice);
            textOilResult.setText(oilResultText);
            resultCardOilPrice.setVisibility(View.VISIBLE);
            btnCopyOil.setVisibility(View.VISIBLE);
            btnShareOil.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input. Enter a valid number.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyOilResult() {
        if (!TextUtils.isEmpty(oilResultText)) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("Oil Price Result", oilResultText);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Result copied to clipboard", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareOilResult() {
        if (!TextUtils.isEmpty(oilResultText)) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, oilResultText);
            startActivity(Intent.createChooser(shareIntent, "Share Oil Price Result"));
        }
    }

    private void resetAll() {
        inputPricePerUnit.setText("");
        seekQuantity.setProgress(0);
        labelQuantity.setText("Select Quantity: 1 kg");
        resultCardOilPrice.setVisibility(View.GONE);
        btnCopyOil.setVisibility(View.GONE);
        btnShareOil.setVisibility(View.GONE);
        oilResultText = "";
    }
}