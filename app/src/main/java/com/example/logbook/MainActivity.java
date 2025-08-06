package com.example.logbook; // ĐÃ SỬA LẠI CHO ĐÚNG PACKAGE CỦA BẠN

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText editTextValue = findViewById(R.id.editTextValue);
        Spinner spinnerFrom = findViewById(R.id.spinnerFrom);
        Spinner spinnerTo = findViewById(R.id.spinnerTo);
        Button buttonConvert = findViewById(R.id.buttonConvert);
        TextView textViewResult = findViewById(R.id.textViewResult);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.length_units, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFrom.setAdapter(adapter);
        spinnerTo.setAdapter(adapter);

        buttonConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String inputValueStr = editTextValue.getText().toString();
                if (inputValueStr.isEmpty()) {
                    editTextValue.setError("Please enter a value");
                    return;
                }
                try {
                    double inputValue = Double.parseDouble(inputValueStr);
                    String fromUnit = spinnerFrom.getSelectedItem().toString();
                    String toUnit = spinnerTo.getSelectedItem().toString();
                    double result = convertLength(inputValue, fromUnit, toUnit);
                    textViewResult.setText(String.format(Locale.US, "%.4f %s", result, toUnit));
                } catch (NumberFormatException e) {
                    editTextValue.setError("Please enter a valid number");
                }
            }
        });
    }

    private double convertLength(double value, String fromUnit, String toUnit) {
        double valueInMetres;
        switch (fromUnit) {
            case "Millimetre": valueInMetres = value / 1000.0; break;
            case "Mile": valueInMetres = value * 1609.34; break;
            case "Foot": valueInMetres = value * 0.3048; break;
            default: valueInMetres = value; break;
        }

        double result;
        switch (toUnit) {
            case "Millimetre": result = valueInMetres * 1000.0; break;
            case "Mile": result = valueInMetres / 1609.34; break;
            case "Foot": result = valueInMetres / 0.3048; break;
            default: result = valueInMetres; break;
        }
        return result;
    }
}