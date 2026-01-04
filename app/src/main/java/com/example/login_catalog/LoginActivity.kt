package com.example.login_catalog



import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.login_catalog.databinding.ActivityLoginBinding


class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val user = binding.editUser.text.toString()
            val pass = binding.editPass.text.toString()

            if (user == "admin" && pass == "1234") {
                val intent = Intent(this, ProductListActivity::class.java)
                startActivity(intent)
            } else {
                binding.editUser.error = "Usuário ou senha incorretos"
            }
        }
    }
}