package com.example.kifarusoko

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        fetch the two buttons
        val signupbutton = findViewById<Button>(R.id.signup)
        val signinbutton = findViewById<Button>(R.id.signin)
        val aboutbutton = findViewById<Button>(R.id.about)

//        set onclick listener to buttons and intent them
        signupbutton.setOnClickListener {
            val intent = Intent(applicationContext, SignUp::class.java)
            startActivity(intent)
        }
//        ======================================================================================

        signinbutton.setOnClickListener {
            val intent = Intent(applicationContext, SignIn::class.java)
            startActivity(intent)
        }
//        =====================================================================================

        aboutbutton.setOnClickListener {
            val intent = Intent(applicationContext, AboutActivity::class.java)
            startActivity(intent)
        }
//        -======================================================================================

//        fetch the progressbar and recyclerview
        val progressbar = findViewById<ProgressBar>(R.id.progressbar)
        val recyclerview = findViewById<RecyclerView>(R.id.recyclerview)

//        define api
        val api = "https://mollykifaru.alwaysdata.net/api/getproducts"

//        define helper and load products
        val helper = ApiHelper(applicationContext)
        helper.loadProducts(api, recyclerview, progressbar)



    }
}