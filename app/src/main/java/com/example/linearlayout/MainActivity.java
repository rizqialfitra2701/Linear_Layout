package com.example.linearlayout;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etNama, etPassword, etUlangPassword;
    Button btnKlik;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNama = findViewById(R.id.etNama);
        etPassword = findViewById(R.id.etPassword);
        etUlangPassword = findViewById(R.id.etUlangPassword);
        btnKlik = findViewById(R.id.btnKlik);

        btnKlik.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nama = etNama.getText().toString().trim();
                String password = etPassword.getText().toString().trim();
                String ulangPassword = etUlangPassword.getText().toString().trim();

                if (nama.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Nama tidak boleh kosong!", Toast.LENGTH_SHORT).show();
                } else if (password.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Password tidak boleh kosong!", Toast.LENGTH_SHORT).show();
                } else if (!password.equals(ulangPassword)) {
                    Toast.makeText(MainActivity.this, "Password tidak sama!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Login Berhasil! Halo " + nama, Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}