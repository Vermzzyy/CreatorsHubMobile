package com.example.creatorshub.Activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.creatorshub.R

class RegisterActivity : Activity() {
    lateinit var loginLink: TextView

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        loginLink = findViewById(R.id.loginLink)

        loginLink.setOnClickListener {

            startActivity(Intent(this, LoginActivity::class.java))

        }

    }
}