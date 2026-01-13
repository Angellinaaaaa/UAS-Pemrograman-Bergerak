package com.example.intentpraktikum;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textview.MaterialTextView;

import java.util.Locale;

public class LuasTrapesiumActivity extends AppCompatActivity {

    private TextInputEditText etA, etB, etTinggi;
    private MaterialTextView tvHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_luas_trapesium);

        etA = findViewById(R.id.etA);
        etB = findViewById(R.id.etB);
        etTinggi = findViewById(R.id.etTinggi);
        tvHasil = findViewById(R.id.tvHasil);

        Button btnHitung = findViewById(R.id.btnHitung);
        Button btnReset = findViewById(R.id.btnReset);

        btnHitung.setOnClickListener(v -> hitung());
        btnReset.setOnClickListener(v -> reset());
    }

    private void hitung() {
        String aStr = etA.getText() != null ? etA.getText().toString().trim() : "";
        String bStr = etB.getText() != null ? etB.getText().toString().trim() : "";
        String tStr = etTinggi.getText() != null ? etTinggi.getText().toString().trim() : "";

        if (TextUtils.isEmpty(aStr)) {
            etA.setError("Sisi a wajib diisi");
            etA.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(bStr)) {
            etB.setError("Sisi b wajib diisi");
            etB.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(tStr)) {
            etTinggi.setError("Tinggi wajib diisi");
            etTinggi.requestFocus();
            return;
        }

        try {
            double a = Double.parseDouble(aStr);
            double b = Double.parseDouble(bStr);
            double t = Double.parseDouble(tStr);

            if (a <= 0 || b <= 0 || t <= 0) {
                Toast.makeText(this, "Nilai harus > 0", Toast.LENGTH_SHORT).show();
                return;
            }

            double luas = 0.5 * (a + b) * t;
            tvHasil.setText(String.format(Locale.getDefault(), "Luas = %.2f", luas));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Input tidak valid. Gunakan angka.", Toast.LENGTH_SHORT).show();
        }
    }

    private void reset() {
        etA.setText("");
        etB.setText("");
        etTinggi.setText("");
        tvHasil.setText("Luas = -");
        etA.requestFocus();
    }
}
