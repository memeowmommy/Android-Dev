package com.moiseeva.firstlab

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val loginInput = findViewById<EditText>(R.id.loginEditText)
        val passInput = findViewById<EditText>(R.id.passwordEditText)
        val rememberMe = findViewById<CheckBox>(R.id.rememberMeCheckbox)
        val loginBtn = findViewById<Button>(R.id.loginButton)

        loginBtn.setOnClickListener {
            val inputLogin = loginInput.text.toString().trim()
            val inputPass = passInput.text.toString().trim()
            val (savedLogin, savedPass, _) = PreferenceHelper.getUser(this)

            if (inputLogin.isEmpty()) {
                showToast("Введите логин")
                return@setOnClickListener
            }

            if (!inputLogin.contains("@") && !inputLogin.contains("+")) {
                showToast("Логин должен быть email (@) или телефоном (+)")
                return@setOnClickListener
            }

            if (inputPass.isEmpty()) {
                showToast("Введите пароль")
                return@setOnClickListener
            }

            if (inputLogin == savedLogin && inputPass == savedPass) {
                PreferenceHelper.updateAutoLogin(this, rememberMe.isChecked)

                startActivity(Intent(this, ContentActivity::class.java))
                finish()
            } else {
                showToast("Неверный логин или пароль")
            }
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}