package com.example.egzaminacyjne2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private boolean odkurzaczWlaczony = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button buttonZatwierdz = findViewById(R.id.buttonZatwierdz);
        EditText editTextNumerPrania = findViewById(R.id.editTextNumerPrania);
        TextView textNumerPrania = findViewById(R.id.textNumerPrania);
        Button buttonWlacz = findViewById(R.id.buttonWlacz);
        TextView textOdkurzaczStatus = findViewById(R.id.textOdkurzaczStatus);

        buttonZatwierdz.setOnClickListener(v -> {
            String input = editTextNumerPrania.getText().toString().trim();

            if (!input.isEmpty()) {
                    int numer = Integer.parseInt(input);
                    if (numer >= 1 && numer <= 12) {
                        textNumerPrania.setText("Numer prania: " + numer);
                    } else {
                        textNumerPrania.setText("Numer prania: nieprawidłowy");
                    }
            } else {
                textNumerPrania.setText("Numer prania: nie podano");
            }
        });


        buttonWlacz.setOnClickListener(v -> {
            if (odkurzaczWlaczony) {
                odkurzaczWlaczony = false;
                buttonWlacz.setText("Włącz");
                textOdkurzaczStatus.setText("Odkurzacz wyłączony");
            } else {
                odkurzaczWlaczony = true;
                buttonWlacz.setText("Wyłącz");
                textOdkurzaczStatus.setText("Odkurzacz włączony");
            }
        });
    }
}
