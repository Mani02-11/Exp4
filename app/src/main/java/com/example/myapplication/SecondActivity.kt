package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    private lateinit var txtDetails: TextView
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        txtDetails = findViewById(R.id.txtDetails)
        btnBack = findViewById(R.id.btnBack)

        val name = intent.getStringExtra("name")
        val usn = intent.getStringExtra("usn")
        val email = intent.getStringExtra("email")
        val mobile = intent.getStringExtra("mobile")
        val course = intent.getStringExtra("course")

        txtDetails.text = """
👤 Name        : $name

🆔 USN         : $usn

📧 Email       : $email

📱 Mobile      : $mobile

🎓 Course      : $course
""".trimIndent()

        btnBack.setOnClickListener {
            finish()
        }
    }
}