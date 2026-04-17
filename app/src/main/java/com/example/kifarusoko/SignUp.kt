package com.example.kifarusoko

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignUp : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        fetch the 4 EditText and 1 button

        val username = findViewById<EditText>(R.id.username)
        val email = findViewById<EditText>(R.id.email)
        val phone = findViewById<EditText>(R.id.phone)
        val password = findViewById<EditText>(R.id.password)
        val signupbutton = findViewById<Button>(R.id.signup)

//        set on click listener to the button
        signupbutton.setOnClickListener {

//            define your api
            val api = "https://mollykifaru.alwaysdata.net/api/signup"

//            define empty envelope to store user inputs
            val data = RequestParams()
            data.put("username", username.text.toString().trim())
            data.put("email", email.text.toString().trim())
            data.put("phone", phone.text.toString().trim())
            data.put("password", password.text.toString().trim())

//            define your ApiHelper
            val helper = ApiHelper(applicationContext)
            helper.post(api, data)


        }




    }
}