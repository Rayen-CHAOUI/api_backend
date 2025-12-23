// MainActivity.kt
package com.example.api_backend

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer

class MainActivity : AppCompatActivity() {

    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Views
        val emailEditText = findViewById<EditText>(R.id.email)
        val passwordEditText = findViewById<EditText>(R.id.password)
        val loginButton = findViewById<Button>(R.id.loginBtn)

        // Login button click
        loginButton.setOnClickListener {
            Toast.makeText(this, "Button clicked", Toast.LENGTH_SHORT).show()
            viewModel.login(
                emailEditText.text.toString(),
                passwordEditText.text.toString()
            )
        }

        // Observe login result
        viewModel.loginResult.observe(this, Observer { response ->
            if (response.success) {

                Toast.makeText(
                    this,
                    "Login successful",
                    Toast.LENGTH_SHORT
                ).show()

                // Navigate to RankingActivity
                val intent = Intent(this, RankingActivity::class.java)
                intent.putExtra("USER_ID", response.user_id)
                intent.putExtra("ROLE", response.role)
                startActivity(intent)

                finish()

            } else {
                Toast.makeText(
                    this,
                    "Invalid credentials",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }
}