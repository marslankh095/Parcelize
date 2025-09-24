// FirstActivity.kt
package com.app.doc_app

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.app.doc_app.databinding.ActivityFirstBinding
class FirstActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFirstBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFirstBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSend.setOnClickListener {
            val user = User(1, "Ali Khan", "Male")
            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("user_key", user)
            startActivity(intent)
        }
    }
}
