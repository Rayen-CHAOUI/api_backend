package com.example.api_backend

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.material3.Button

class LoginActivity : AppCompatActivity() {

    private val viewModel by viewModels<AuthViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)
        val btn = findViewById<Button>(R.id.loginBtn)

        btn.setOnClickListener {
            viewModel.login(email.text.toString(), password.text.toString())
        }

        viewModel.loginResult.observe(this) {
            if (it.success) {
                startActivity(
                    Intent(this, RankingActivity::class.java)
                        .putExtra("USER_ID", it.user_id)
                )
            }
        }
    }
}
