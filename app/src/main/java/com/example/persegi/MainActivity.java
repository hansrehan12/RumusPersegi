package com.example.persegi; // Sesuaikan dengan nama package

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText edtSisi;
    private Button btnLuas, btnKeliling;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtSisi = findViewById(R.id.edtSisi);
        btnLuas = findViewById(R.id.btnLuas);
        btnKeliling = findViewById(R.id.btnKeliling);

        // Aksi untuk tombol Hitung Luas
        btnLuas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prosesPerhitungan("Luas");
            }
        });

        // Aksi untuk tombol Hitung Keliling
        btnKeliling.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prosesPerhitungan("Keliling");
            }
        });
    }

    private void prosesPerhitungan(String jenisPerhitungan) {
        String inputSisi = edtSisi.getText().toString().trim();

        // Validasi input kosong
        if (inputSisi.isEmpty()) {
            edtSisi.setError("Panjang sisi tidak boleh kosong");
            return;
        }

        double sisi = Double.parseDouble(inputSisi);
        double hasil = 0;
        String pesanHasil = "";

        if (jenisPerhitungan.equals("Luas")) {
            hasil = sisi * sisi;
            pesanHasil = "Luas Persegi dengan sisi " + sisi + " adalah " + hasil;
        } else if (jenisPerhitungan.equals("Keliling")) {
            hasil = 4 * sisi;
            pesanHasil = "Keliling Persegi dengan sisi " + sisi + " adalah " + hasil;
        }

        // Penerapan Explicit Intent untuk berpindah Activity dan membawa data
        Intent explicitIntent = new Intent(MainActivity.this, ResultActivity.class);
        explicitIntent.putExtra("EXTRA_HASIL", pesanHasil);
        startActivity(explicitIntent);
    }
}