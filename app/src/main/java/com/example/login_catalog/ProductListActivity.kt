package com.example.login_catalog

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.login_catalog.adapter.ProductAdapter
import com.example.login_catalog.databinding.ActivityProductListBinding
import com.example.login_catalog.model.Product

class ProductListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductListBinding
    private lateinit var adapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = ProductAdapter { product ->
            val intent = Intent(this, ProductDetailActivity::class.java)
            intent.putExtra("id", product.id)
            intent.putExtra("name", product.name)
            intent.putExtra("price", product.price)
            intent.putExtra("desc", product.description)
            startActivity(intent)
        }

        binding.recyclerProducts.layoutManager = LinearLayoutManager(this)
        binding.recyclerProducts.adapter = adapter

        val products = listOf(
            Product(1, "Notebook", 3500.0, "Notebook 15'' Intel i5 8 GB SSD 512 GB"),
            Product(2, "Smartphone", 1999.0, "Tela 6.5'' 128 GB"),
            Product(3, "Fone Bluetooth", 399.0, "Cancelamento de ruído ativo")
        )

        adapter.submitList(products)
    }
}