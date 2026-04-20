package com.example.tugas3UTS

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ForgotPasswordActivity : AppCompatActivity() {

    lateinit var etEmail: EditText
    lateinit var etNewPassword: EditText
    lateinit var btnReset: Button
    lateinit var session: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)

        session = SessionManager(this)

        etEmail = findViewById(R.id.etEmail)
        etNewPassword = findViewById(R.id.etNewPassword)
        btnReset = findViewById(R.id.btnReset)

        btnReset.setOnClickListener {
            val newPass = etNewPassword.text.toString()

            if (newPass.isNotEmpty()) {
                session.updatePassword(newPass)
                Toast.makeText(this, "Password berhasil diubah", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Isi password baru", Toast.LENGTH_SHORT).show()
            }
        }
    }
}