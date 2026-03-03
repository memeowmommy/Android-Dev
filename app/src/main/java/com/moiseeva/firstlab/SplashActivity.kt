package com.moiseeva.firstlab

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val (login, pass, autoLogin) = PreferenceHelper.getUser(this)

        Handler(Looper.getMainLooper()).postDelayed({
            val intent = when {
                //  данные и галочка
                login != null && pass != null && autoLogin ->
                    Intent(this, ContentActivity::class.java)

                // данные без галочки
                login != null && pass != null ->
                    Intent(this, LoginActivity::class.java)

                // нет данных
                else -> Intent(this, RegistrationActivity::class.java)
            }
            startActivity(intent)
            finish()
        }, 2000)
    }
}