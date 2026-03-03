package com.moiseeva.firstlab

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegistrationActivity : AppCompatActivity() {
    private var currentMode = "email"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registration)

        val emailButton = findViewById<TextView>(R.id.chooseEmailBtn)
        val phoneNumberButton = findViewById<TextView>(R.id.choosePhoneBtn)
        val inputEditText = findViewById<EditText>(R.id.optionEditText)
        val passwordEditText = findViewById<EditText>(R.id.passwordEditText)
        val repeatPasswordEditText = findViewById<EditText>(R.id.repeatPasswordEditText)
        val registerButton = findViewById<Button>(R.id.registerButton)

        emailButton.setOnClickListener {
            currentMode = "email"
            inputEditText.hint = "Введите email"
            inputEditText.inputType = InputType.TYPE_CLASS_TEXT
            emailButton.setTextColor(resources.getColor(android.R.color.holo_purple))
            phoneNumberButton.setTextColor(resources.getColor(android.R.color.darker_gray))
        }

        phoneNumberButton.setOnClickListener {
            currentMode = "phone"
            inputEditText.hint = "Введите номер телефона"
            inputEditText.inputType = InputType.TYPE_CLASS_PHONE
            phoneNumberButton.setTextColor(resources.getColor(android.R.color.holo_purple))
            emailButton.setTextColor(resources.getColor(android.R.color.darker_gray))
        }

        registerButton.setOnClickListener {
            val login = inputEditText.text.toString().trim()
            val pass = passwordEditText.text.toString().trim()
            val repeatPass = repeatPasswordEditText.text.toString().trim()

            if (login.isEmpty()) {
                showToast("Введите данные")
                return@setOnClickListener
            }

            if (currentMode == "email" && !login.contains("@")) {
                showToast("Email должен содержать символ @")
                return@setOnClickListener
            }

            if (currentMode == "phone" && !login.contains("+")) {
                showToast("Номер телефона должен содержать символ +")
                return@setOnClickListener
            }

            if (pass.length < 8) {
                showToast("Пароль должен содержать минимум 8 символов")
                return@setOnClickListener
            }

            if (pass != repeatPass) {
                showToast("Пароли не совпадают")
                return@setOnClickListener
            }

            PreferenceHelper.saveUser(this, login, pass, false)

            val intent = Intent(this, ContentActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}