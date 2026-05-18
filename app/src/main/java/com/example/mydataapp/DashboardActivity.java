package com.example.mydataapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;


public class DashboardActivity extends AppCompatActivity {

    private TextView tvWelcome;
    private EditText etNim, etNama, etProdi, etKelas, etAlamat, etEmail;
    private Button btnTambah, btnLogout;
    private ListView listViewMahasiswa;

    private SharedPreferences sharedPreferences;
    private ArrayList<Mahasiswa> listData;
    private ArrayAdapter<Mahasiswa> adapter; // Perbaiki nama dari lsitData ke adapter

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvWelcome = findViewById(R.id.tvWelcome);
        etNim = findViewById(R.id.etNim);
        etNama = findViewById(R.id.etNama);
        etProdi = findViewById(R.id.etProdi);
        etKelas = findViewById(R.id.etKelas);
        etAlamat = findViewById(R.id.etAlamat);
        etEmail = findViewById(R.id.etEmail);
        btnTambah = findViewById(R.id.btnTambah);
        btnLogout = findViewById(R.id.btnLogout);
        listViewMahasiswa = findViewById(R.id.listViewMahasiswa);

        // Inisialisasi ArrayList dan Adapter agar tidak error NullPointerException
        listData = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listData);
        listViewMahasiswa.setAdapter(adapter);

        sharedPreferences = getSharedPreferences("UserSession", Context.MODE_PRIVATE);
        String username = sharedPreferences.getString("username", "admin");
        tvWelcome.setText("Selamat Datang, " + username);

        btnTambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nim = etNim.getText().toString().trim();
                String nama = etNama.getText().toString().trim();
                String prodi = etProdi.getText().toString().trim();
                String kelas = etKelas.getText().toString().trim();
                String alamat = etAlamat.getText().toString().trim();
                String email = etEmail.getText().toString().trim();

                if (nim.isEmpty() || nama.isEmpty() || prodi.isEmpty() || kelas.isEmpty() || alamat.isEmpty() || email.isEmpty()) {
                    Toast.makeText(DashboardActivity.this, "Semua Data Form Wajib Diisi!", Toast.LENGTH_SHORT).show();
                } else {

                    Mahasiswa mhs = new Mahasiswa(nim, nama, prodi, kelas, alamat, email);
                    listData.add(mhs);
                    adapter.notifyDataSetChanged();

                    etNim.setText("");
                    etNama.setText("");
                    etProdi.setText("");
                    etKelas.setText("");
                    etAlamat.setText("");
                    etEmail.setText("");

                    Toast.makeText(DashboardActivity.this, "Data Berhasil Ditambahkan!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}