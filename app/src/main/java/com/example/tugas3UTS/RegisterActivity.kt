package com.example.tugas3UTS

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    lateinit var etUser: EditText
    lateinit var etPass: EditText
    lateinit var btnDaftar: Button
    lateinit var session: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        session = SessionManager(this)

        etUser = findViewById(R.id.etUsername)
        etPass = findViewById(R.id.etPassword)
        btnDaftar = findViewById(R.id.btnRegister)

        btnDaftar.setOnClickListener {
            val user = etUser.text.toString()
            val pass = etPass.text.toString()

            if (user.isNotEmpty() && pass.isNotEmpty()) {
                session.saveUser(user, pass)
                Toast.makeText(this, "Akun berhasil dibuat", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Isi semua data", Toast.LENGTH_SHORT).show()
            }
        }
    }
}