package com.example.labuanbajotripbooking;;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        Button btnPandawa = findViewById(R.id.btnpandawa);
        Button btnTanahLot = findViewById(R.id.btnTanahLot);
        Button btnGunungBatur = findViewById(R.id.btnGunungBatur);
        Button btnBooking = findViewById(R.id.btnBooking);

        // Detail Wisata - Implicit Intent ke Web
        btnPandawa.setOnClickListener(v -> openWeb("https://id.wikipedia.org/wiki/Pantai_Pandawa"));
        btnTanahLot.setOnClickListener(v -> openWeb("https://id.wikipedia.org/wiki/Tanah_Lot"));
        btnGunungBatur.setOnClickListener(v -> openWeb("https://id.wikipedia.org/wiki/Gunung_Batur"));

        // Ke Booking Form
        btnBooking.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, MainActivity.class));
        });
    }

    private void openWeb(String url) {
        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(browserIntent);
    }
}