package com.example.labuanbajotripbooking; // Ganti dengan package Anda

import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    private LinearLayout resultContainer;
    private Button btnShare, btnWhatsApp, btnBack;
    private String bookingData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        initViews();
        displayBookingResult();
        setupClickListeners();
    }

    private void initViews() {
        resultContainer = findViewById(R.id.resultContainer);
        btnShare = findViewById(R.id.btnShare);
        btnWhatsApp = findViewById(R.id.btnWhatsApp);
        btnBack = findViewById(R.id.btnBack);
    }

    private void displayBookingResult() {
        String nama = getIntent().getStringExtra("nama");
        String email = getIntent().getStringExtra("email");
        String phone = getIntent().getStringExtra("phone");
        String paket = getIntent().getStringExtra("paket");
        String penginapan = getIntent().getStringExtra("penginapan");
        boolean sarapan = getIntent().getBooleanExtra("sarapan", false);

        bookingData = "=== KONFIRMASI BOOKING BALI TRIP ===\n\n" +
                "Nama: " + nama + "\n" +
                "Email: " + email + "\n" +
                "Phone: " + phone + "\n" +
                "Paket Trip: " + paket + "\n" +
                "Penginapan: " + penginapan + "\n" +
                "Sarapan: " + (sarapan ? "✅ Ya" : "❌ Tidak") + "\n\n" +
                "Terima kasih telah booking!";

        // Buat TextView untuk setiap field
        String[] fields = {
                "Nama Lengkap", nama,
                "Email", email,
                "No. HP", phone,
                "Paket Trip", paket,
                "Penginapan", penginapan,
                "Sarapan Pagi", sarapan ? "Ya" : "Tidak"
        };

        for (int i = 0; i < fields.length; i += 2) {
            TextView tvLabel = new TextView(this);
            tvLabel.setText(fields[i] + ":");
            tvLabel.setTextSize(16);
            tvLabel.setTextSize(Typeface.BOLD);
            tvLabel.setTextColor(getResources().getColor(android.R.color.black));
            tvLabel.setPadding(0, 20, 0, 10);

            TextView tvValue = new TextView(this);
            tvValue.setText(fields[i + 1]);
            tvValue.setTextSize(16);
            tvValue.setTextColor(getResources().getColor(android.R.color.darker_gray));
            tvValue.setPadding(0, 0, 0, 20);

            resultContainer.addView(tvLabel);
            resultContainer.addView(tvValue);
        }
    }

    private void setupClickListeners() {
        // Share Intent (Implicit)
        btnShare.setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, bookingData);
            startActivity(Intent.createChooser(shareIntent, "Bagikan Booking"));
        });

        // WhatsApp Intent (Implicit)
        btnWhatsApp.setOnClickListener(v -> {
            String whatsappUrl = "https://wa.me/6289513892128?text=" + Uri.encode(bookingData);
            Intent whatsappIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(whatsappUrl));
            startActivity(whatsappIntent);
        });

        // Kembali ke MainActivity
        btnBack.setOnClickListener(v -> finish());
    }
}