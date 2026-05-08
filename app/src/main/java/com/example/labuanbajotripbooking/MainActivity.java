package com.example.labuanbajotripbooking; // Ganti dengan package Anda

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.labuanbajotripbooking.R;

public class MainActivity extends AppCompatActivity {

    private EditText etNama, etEmail, etPhone;
    private Spinner spinnerPaket;
    private RadioGroup rgPenginapan;
    private RadioButton rbHotel, rbResort;
    private CheckBox cbSarapan;
    private ImageView ivTripImage;
    private Button btnBooking;
    private SharedPreferences sharedPreferences;

    private String[] paketTrip = {
            "Pilih Paket Trip",
            "3 Hari 2 Malam - Rp 1.500.000",
            "5 Hari 4 Malam - Rp 2.800.000",
            "7 Hari 6 Malam - Rp 4.200.000"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        initViews();
        setupSpinner();
        loadSavedData();
        setupClickListeners();
    }

    private void initViews() {
        etNama = findViewById(R.id.etNama);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        spinnerPaket = findViewById(R.id.spinnerPaket);
        rgPenginapan = findViewById(R.id.rgPenginapan);
        rbHotel = findViewById(R.id.rbHotel);
        rbResort = findViewById(R.id.rbResort);
        cbSarapan = findViewById(R.id.cbSarapan);
        ivTripImage = findViewById(R.id.ivTripImage);
        btnBooking = findViewById(R.id.btnBooking);

        sharedPreferences = getSharedPreferences("BookingPrefs", MODE_PRIVATE);
    }

    private void setupSpinner() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                paketTrip
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPaket.setAdapter(adapter);

        spinnerPaket.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    ((TextView) view).setTextColor(getResources().getColor(android.R.color.darker_gray));
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void setupClickListeners() {
        // ImageView - Explicit Intent ke browser
        ivTripImage.setOnClickListener(v -> {
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://labanbajo.com"));
            startActivity(browserIntent);
        });

        btnBooking.setOnClickListener(v -> {
            if (validateForm()) {
                saveData();
                Intent intent = new Intent(MainActivity.this, ResultActivity.class);
                intent.putExtra("nama", etNama.getText().toString());
                intent.putExtra("email", etEmail.getText().toString());
                intent.putExtra("phone", etPhone.getText().toString());
                intent.putExtra("paket", spinnerPaket.getSelectedItem().toString());
                intent.putExtra("penginapan", getSelectedPenginapan());
                intent.putExtra("sarapan", cbSarapan.isChecked());
                startActivity(intent);
            }
        });
    }

    private boolean validateForm() {
        boolean isValid = true;

        // Validasi nama tidak boleh kosong
        if (etNama.getText().toString().trim().isEmpty()) {
            etNama.setError("Nama tidak boleh kosong!");
            isValid = false;
        }

        // Validasi email
        String email = etEmail.getText().toString().trim();
        if (email.isEmpty()) {
            etEmail.setError("Email tidak boleh kosong!");
            isValid = false;
        } else if (!email.contains("@")) {
            etEmail.setError("Email harus mengandung @");
            isValid = false;
        }

        // Validasi nomor HP (harus angka dan minimal 10 digit)
        String phone = etPhone.getText().toString().trim();
        if (phone.isEmpty()) {
            etPhone.setError("Nomor HP tidak boleh kosong!");
            isValid = false;
        } else if (!phone.matches("\\d{10,13}")) {
            etPhone.setError("Nomor HP harus 10-13 digit angka!");
            isValid = false;
        }


        // Validasi paket trip
        if (spinnerPaket.getSelectedItemPosition() == 0) {
            Toast.makeText(this, "Pilih paket trip!", Toast.LENGTH_SHORT).show();
            isValid = false;
        }

        if (!isValid) {
            Toast.makeText(this, "Mohon lengkapi form dengan benar!", Toast.LENGTH_LONG).show();
        }

        return isValid;
    }

    private String getSelectedPenginapan() {
        int selectedId = rgPenginapan.getCheckedRadioButtonId();
        if (selectedId == R.id.rbHotel) return "Hotel Bintang 3";
        else if (selectedId == R.id.rbResort) return "Resort Pantai";
        return "Belum dipilih";
    }

    private void saveData() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("last_nama", etNama.getText().toString());
        editor.putString("last_email", etEmail.getText().toString());
        editor.putString("last_phone", etPhone.getText().toString());
        editor.putInt("last_paket", spinnerPaket.getSelectedItemPosition());
        editor.putInt("last_penginapan", rgPenginapan.getCheckedRadioButtonId());
        editor.putBoolean("last_sarapan", cbSarapan.isChecked());
        editor.apply();
    }

    private void loadSavedData() {
        etNama.setText(sharedPreferences.getString("last_nama", ""));
        etEmail.setText(sharedPreferences.getString("last_email", ""));
        etPhone.setText(sharedPreferences.getString("last_phone", ""));
        spinnerPaket.setSelection(sharedPreferences.getInt("last_paket", 0));
        int penginapanId = sharedPreferences.getInt("last_penginapan", -1);
        if (penginapanId != -1) {
            rgPenginapan.check(penginapanId);
        }
        cbSarapan.setChecked(sharedPreferences.getBoolean("last_sarapan", false));
    }
}