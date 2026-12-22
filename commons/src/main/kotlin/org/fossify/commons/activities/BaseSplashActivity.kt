package org.fossify.commons.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

abstract class BaseSplashActivity : AppCompatActivity() {
    abstract fun initActivity()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        initActivity()
    }
}
