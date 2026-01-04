package com.example.login_catalog



import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.login_catalog.databinding.ActivityProductDetailBinding

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Recupera dados enviados pela Intent
        val name = intent.getStringExtra("name") ?: ""
        val price = intent.getDoubleExtra("price", 0.0)
        val desc = intent.getStringExtra("desc") ?: ""

        binding.txtName.text = name
        binding.txtPrice.text = "R$ %.2f".format(price)
        binding.txtDesc.text = desc
    }
}