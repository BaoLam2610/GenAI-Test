package com.lambao.training

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.lambao.training.presentation.ui.AccountListFragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AccountListFragment())
                .commit()
        }
    }
}