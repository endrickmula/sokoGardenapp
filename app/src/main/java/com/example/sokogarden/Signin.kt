package com.example.sokogarden

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.sokogarden.ApiHelper
import com.example.sokogarden.R
import com.loopj.android.http.RequestParams

class Signin : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars =  insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // find the views by ID
        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)
        val signin_btn = findViewById<Button>(R.id.signin)

        // set button onclick listener
        signin_btn.setOnClickListener{
            // set API Endpoint
            val api = "https://endrick.alwaysdata.net/api/signin"

            // add the user input text to RequestParams that is email and password
            val data = RequestParams()

            //add the user input into the variables data
            data.put("email",email.text.toString().trim())
            data.put("password", password.text.toString().trim())

            //access the helper and post the data
            //create an instance for the helper class
            val helper = ApiHelper(applicationContext)
            helper.post(api, data)
        }
    }
}