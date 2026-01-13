package com.example.intentpraktikum;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class JajarGenjangActivity extends AppCompatActivity {

    private TextInputLayout tilAlas, tilTinggi;
    private TextInputEditText etAlas, etTinggi;
    private TextView tvHasil, tvRumus;
    private MaterialButton btnHitung, btnReset;

    private final DecimalFormat df = new DecimalFormat("#,##0.##",
            new DecimalFormatSymbols(new Locale("in", "ID")));

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jajar_genjang);

        tilAlas = findViewById(R.id.tilAlas);
        tilTinggi = findViewById(R.id.tilTinggi);
        etAlas = findViewById(R.id.etAlas);
        etTinggi = findViewById(R.id.etTinggi);
        tvHasil = findViewById(R.id.tvHasil);
        tvRumus = findViewById(R.id.tvRumus);
        btnHitung = findViewById(R.id.btnHitung);
        btnReset = findViewById(R.id.btnReset);

        // Bersihkan error saat user mengetik
        TextWatcher clearErrorWatcher = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                tilAlas.setError(null);
                tilTinggi.setError(null);
            }
            @Override public void afterTextChanged(Editable s) {}
        };
        etAlas.addTextChangedListener(clearErrorWatcher);
        etTinggi.addTextChangedListener(clearErrorWatcher);

        btnHitung.setOnClickListener(v -> hitungLuas());
        btnReset.setOnClickListener(v -> resetForm());

        // Tampilan awal
        tvHasil.setText("0");
        tvRumus.setText("L = alas × tinggi");
    }

    private void hitungLuas() {
        String sAlas = etAlas.getText() != null ? etAlas.getText().toString().trim() : "";
        String sTinggi = etTinggi.getText() != null ? etTinggi.getText().toString().trim() : "";

        boolean valid = true;

        if (sAlas.isEmpty()) {
            tilAlas.setError("Alas tidak boleh kosong");
            valid = false;
        }
        if (sTinggi.isEmpty()) {
            tilTinggi.setError("Tinggi tidak boleh kosong");
            valid = false;
        }
        if (!valid) return;

        double alas, tinggi;

        try {
            // dukung input koma/ titik
            alas = Double.parseDouble(sAlas.replace(",", "."));
        } catch (Exception e) {
            tilAlas.setError("Format angka tidak valid");
            return;
        }

        try {
            tinggi = Double.parseDouble(sTinggi.replace(",", "."));
        } catch (Exception e) {
            tilTinggi.setError("Format angka tidak valid");
            return;
        }

        if (alas <= 0) {
            tilAlas.setError("Alas harus > 0");
            return;
        }
        if (tinggi <= 0) {
            tilTinggi.setError("Tinggi harus > 0");
            return;
        }

        double luas = alas * tinggi;

        tvHasil.setText(df.format(luas));
        tvRumus.setText("L = " + df.format(alas) + " × " + df.format(tinggi));
    }

    private void resetForm() {
        etAlas.setText("");
        etTinggi.setText("");
        tilAlas.setError(null);
        tilTinggi.setError(null);

        tvHasil.setText("0");
        tvRumus.setText("L = alas × tinggi");

        etAlas.requestFocus();
    }
}
