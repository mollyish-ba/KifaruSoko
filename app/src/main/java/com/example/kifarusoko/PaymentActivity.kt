package com.example.kifarusoko

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        fetch the 3 textviews, 1 imageview, 1 edittext, 1 button
            val product_name = findViewById<TextView>(R.id.product_name)
            val product_cost = findViewById<TextView>(R.id.product_cost)
            val product_description = findViewById<TextView>(R.id.product_description)
            val product_photo = findViewById<ImageView>(R.id.product_photo)
            val phone = findViewById<EditText>(R.id.phone)
            val purchasebutton = findViewById<Button>(R.id.purchase)

//        receive product details coming from main activity
            val productname = intent.getStringExtra("product_name")
            val productdescription = intent.getStringExtra("product_description")
            val productphoto = intent.getStringExtra("product_photo")
            val productcost = intent.getIntExtra("product_cost", 0)

//        assign the views the actual data

            product_name.text = productname
            product_cost.text = "Ksh $productcost"
            product_description.text = productdescription

//        we will put the image later
        val imageUrl = "https://mollykifaru.alwaysdata.net/static/images/${productphoto}"

        //Load image using Glide, Load Faster with Glide
        Glide.with(applicationContext)
            .load(imageUrl )
            .placeholder(R.drawable.ic_launcher_background) // Make sure you have a placeholder image
            .into(product_photo)


//        mpesa payment logic
        purchasebutton.setOnClickListener {
//            define your api
            val api = "https://mollykifaru.alwaysdata.net/api/mpesa_payment"

//            create empty envelope
            val data = RequestParams()
                data.put("phone", phone.text.toString().trim())
                data.put("amount", productcost)

//            define helper and post
            val helper = ApiHelper(applicationContext)
            helper.post(api, data)

        }


    }
}