// SecondActivity.kt
package com.app.doc_app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.app.doc_app.databinding.ActivitySecondBinding
class SecondActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySecondBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val user = intent.getParcelableExtra<User>("user_key")
        user?.let {
            binding.txtResult.text = "ID: ${it.id}, Name: ${it.name}, Gender: ${it.gender}"
        }
    }
}
