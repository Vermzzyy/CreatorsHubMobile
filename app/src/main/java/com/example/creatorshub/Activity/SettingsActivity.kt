package com.example.creatorshub.Activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import com.example.creatorshub.R

class SettingsActivity : Activity() {

    lateinit var logoutBtn: Button
    lateinit var editProfile: LinearLayout
    lateinit var changePassword: LinearLayout
    lateinit var faq: LinearLayout
    lateinit var contact: LinearLayout
    lateinit var browseBtn: Button
    lateinit var navHome: ImageView
    lateinit var navOrders: ImageView
    lateinit var navSettings: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        logoutBtn = findViewById(R.id.logoutBtn)
        editProfile = findViewById(R.id.editProfile)
        changePassword = findViewById(R.id.changePassword)
        faq = findViewById(R.id.faq)
        contact = findViewById(R.id.contact)

        editProfile.setOnClickListener {
            Toast.makeText(this, "Edit Profile clicked", Toast.LENGTH_SHORT).show()
        }

        changePassword.setOnClickListener {
            Toast.makeText(this, "Change Password clicked", Toast.LENGTH_SHORT).show()
        }

        faq.setOnClickListener {
            Toast.makeText(this, "FAQ clicked", Toast.LENGTH_SHORT).show()
        }

        contact.setOnClickListener {
            Toast.makeText(this, "Contact Us clicked", Toast.LENGTH_SHORT).show()
        }

        logoutBtn.setOnClickListener {

            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        navHome = findViewById(R.id.navHome)
        navOrders = findViewById(R.id.navOrders)
        navSettings = findViewById(R.id.navSettings)

        navHome.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }

        navSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
    }
}