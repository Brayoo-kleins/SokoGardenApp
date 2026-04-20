package com.example.sokogardenapp_oryx

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class Signup : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        signup implementation
        val username = findViewById<EditText>(R.id.username)
        val email = findViewById<EditText>(R.id.email)
        val phone = findViewById<EditText>(R.id.phone)
        val password = findViewById<EditText>(R.id.password)


        val signupbutton = findViewById<Button>(R.id.signup)
        signupbutton.setOnClickListener {
            val api_url = "https://brianoryx.alwaysdata.net/api/signup"
            val data = RequestParams()
            data.put("username",username.text.toString())

            data.put("email",email.text.toString())
            data.put("phone",phone.text.toString())
            data.put("password",password.text.toString())

//            making the actual request
            val helper = ApiHelper(applicationContext)
            helper.post(api_url,data)

        }

        //        signin activity intent
        val signinActivityCall= findViewById<Button>(R.id.signin)
        signinActivityCall.setOnClickListener {
            val intent = Intent(applicationContext, Signin::class.java)
            startActivity(intent)

        }


    }
}