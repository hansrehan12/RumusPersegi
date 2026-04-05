package com.example.persegi; // Sesuaikan dengan nama package

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    private TextView tvHasil;
    private Button btnShare;
    private String dataHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tvHasil = findViewById(R.id.tvHasil);
        btnShare = findViewById(R.id.btnShare);

        // Menerima data dari Explicit Intent
        dataHasil = getIntent().getStringExtra("EXTRA_HASIL");
        if (dataHasil != null) {
            tvHasil.setText(dataHasil);
        }

        // Penerapan Implicit Intent untuk membagikan data teks
        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent implicitIntent = new Intent();
                implicitIntent.setAction(Intent.ACTION_SEND);
                implicitIntent.putExtra(Intent.EXTRA_TEXT, "Lihat hasil perhitungan saya: \n" + dataHasil);
                implicitIntent.setType("text/plain");

                // Membuat chooser agar pengguna dapat memilih aplikasi tujuan
                Intent shareIntent = Intent.createChooser(implicitIntent, "Bagikan hasil melalui");
                startActivity(shareIntent);
            }
        });
    }
}