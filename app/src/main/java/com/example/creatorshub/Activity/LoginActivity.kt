package com.example.creatorshub.Activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.example.creatorshub.R

class LoginActivity : Activity() {

    lateinit var signupLink: TextView
    lateinit var loginBtn: Button
    lateinit var emailField: EditText
    lateinit var passwordField: EditText

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        signupLink = findViewById(R.id.signupLink)
        loginBtn = findViewById(R.id.loginBtn)
        emailField = findViewById(R.id.emailField)
        passwordField = findViewById(R.id.passwordField)

        signupLink.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        loginBtn.setOnClickListener {

            val email = emailField.text.toString()
            val password = passwordField.text.toString()

            if (email.isNotEmpty() && password.isNotEmpty()) {

                startActivity(Intent(this, HomeActivity::class.java))
                finish()

            } else {

                Toast.makeText(this, "Enter email and password", Toast.LENGTH_SHORT).show()

            }
        }
    }
}