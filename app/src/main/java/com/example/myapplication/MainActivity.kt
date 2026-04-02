package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Menghubungkan variabel dengan ID yang ada di XML
        val etUsername = findViewById<EditText>(R.id.Username)
        val etPassword = findViewById<EditText>(R.id.Password)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        // 2. Memberikan aksi ketika tombol Login diklik
        btnLogin.setOnClickListener {
            // Mengambil teks yang diketik oleh user
            val username = etUsername.text.toString()
            val password = etPassword.text.toString()

            // 3. Validasi Sederhana
            if (username.isEmpty() || password.isEmpty()) {
                // Jika inputan kosong
                Toast.makeText(this, "Username dan Password tidak boleh kosong!", Toast.LENGTH_SHORT).show()
            } else if (username == "admin" && password == "12345") {
                // Jika username dan password BENAR (Hardcode sederhana)
                Toast.makeText(this, "Login Berhasil! Selamat Datang.", Toast.LENGTH_SHORT).show()
            } else {
                // Jika username dan password SALAH
                Toast.makeText(this, "Username atau Password salah!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
