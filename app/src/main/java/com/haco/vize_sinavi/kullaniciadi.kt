package com.haco.vize_sinavi

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class kullaniciadi : AppCompatActivity() {

    private lateinit var editTextUsername: EditText
    private lateinit var editTextPassword: EditText
    private lateinit var checkBoxRememberMe: CheckBox
    private lateinit var buttonLogin: Button
    private var isReturningFromActivity = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.kullanici)


        editTextUsername = findViewById(R.id.editTextUsername)
        editTextPassword = findViewById(R.id.editTextPassword)
        checkBoxRememberMe = findViewById(R.id.checkBoxRememberMe)
        buttonLogin = findViewById(R.id.buttonLogin)


        val sharedPref = getSharedPreferences("login_prefs", MODE_PRIVATE)
        val rememberedUsername = sharedPref.getString("username", "")
        val rememberedPassword = sharedPref.getString("password", "")
        val rememberMe = sharedPref.getBoolean("remember_me", false)

        if (rememberMe) {
            editTextUsername.setText(rememberedUsername)
            editTextPassword.setText(rememberedPassword)
            checkBoxRememberMe.isChecked = true
        }


        buttonLogin.setOnClickListener {
            val username = editTextUsername.text.toString()
            val password = editTextPassword.text.toString()


            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Kullanıcı adı ve şifre boş olamaz!", Toast.LENGTH_SHORT).show()
            } else {

                if (username == "haci" && password == "1234") {
                    Toast.makeText(this, "Giriş başarılı!", Toast.LENGTH_SHORT).show()


                    if (checkBoxRememberMe.isChecked) {

                        val sharedPref = getSharedPreferences("login_prefs", MODE_PRIVATE)
                        with(sharedPref.edit()) {
                            putString("username", username)
                            putString("password", password)
                            putBoolean("remember_me", true)
                            apply()
                        }
                    } else {

                        val sharedPref = getSharedPreferences("login_prefs", MODE_PRIVATE)
                        with(sharedPref.edit()) {
                            clear()
                            apply()
                        }
                    }

                    isReturningFromActivity = true
                    val intent = Intent(this, yemek::class.java)
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "Kullanıcı adı veya şifre hatalı!", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        if (isReturningFromActivity) {

            editTextUsername.setText("")
            editTextPassword.setText("")
            isReturningFromActivity = false
        }
    }
}