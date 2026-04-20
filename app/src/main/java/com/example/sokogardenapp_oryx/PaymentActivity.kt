package com.example.sokogardenapp_oryx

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

//        retrieving product details from the payment activity
        val  productName: TextView = findViewById<TextView>(R.id.product_name)
        val productCost: TextView = findViewById<TextView>(R.id.product_cost)
        val productPhoto: ImageView = findViewById<ImageView>(R.id.product_photo)


//        retrieving product details from the intent
        val name = intent.getStringExtra("product_name")
        val cost = intent.getIntExtra("product_cost",0)
        val image = intent.getStringExtra("product_photo")

//        replacing the template values with real values
        productName.text = name
        productCost.text = "Ksh $cost"


//        loading image
        val imageUrl = "https://brianoryx.alwaysdata.net/static/images/${image}"

        //Load image using Glide, Load Faster with Glide
        Glide.with(applicationContext)
            .load(imageUrl )
            .placeholder(R.drawable.ic_launcher_background) // Make sure you have a placeholder image
            .into(productPhoto)

//        retrieving phone number from edit text
        val phoneNumber = findViewById<EditText>(R.id.phone)


//        retrieve purchase button
        val payButton = findViewById<Button>(R.id.pay)

//        making the actual request
        payButton.setOnClickListener {
//            set api endpoint
            val api_url = "https://brianoryx.alwaysdata.net/api/mpesa_payment"

//            getting user details
            val phone = phoneNumber.text.toString().trim()

//            using request params to store data in key-value pair
            val data = RequestParams()
            data.put("amount",cost)
            data.put("phone",phone)


//            access api helper
            val helper = ApiHelper(applicationContext)
            helper.post(api_url,data)
        }
    }
}