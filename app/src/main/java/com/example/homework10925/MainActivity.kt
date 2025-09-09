package com.example.homework10925

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homework10925.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
///////////////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////////////
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
/////////////////////////////////////////////////////////////////////
////////////////////////////////////////////////////////////////////
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //Configurar el spinner con opciones de dolares o Euros
        val currencies = arrayOf("Dolares", "Euros")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, currencies)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCurrency.adapter = adapter
/////////////////////////////////////////////////////////////////////


        // Listener para el botón de ir a comprar
        binding.btnGoToBuy.setOnClickListener {
            if (binding.etBuyPrice.text.toString().isEmpty() || binding.etSellPrice.text.toString().isEmpty()) {
                Toast.makeText(this, "Debe llenar los campos de precio de compra y venta", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val currency = binding.spinnerCurrency.selectedItem.toString()
            val buyPrice = binding.etBuyPrice.text.toString().toDouble()
            val sellPrice= binding.etSellPrice.text.toString().toDouble()
            val intent = Intent(this, ComprarMain::class.java)
            intent.putExtra("currency",currency)
            intent.putExtra("buy_price",buyPrice)
            intent.putExtra("sell_price",sellPrice)
            startActivity(intent)

        }

        // Listener para el botón de ir a vender
        binding.btnGoToSell.setOnClickListener {
            if (binding.etBuyPrice.text.toString().isEmpty() || binding.etSellPrice.text.toString().isEmpty()) {
                Toast.makeText(this, "Debe llenar los campos de precio de compra y venta", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val currency = binding.spinnerCurrency.selectedItem.toString()
            val buyPrice = binding.etBuyPrice.text.toString().toDouble()
            val sellPrice = binding.etSellPrice.text.toString().toDouble()
            val intent = Intent(this, VentaMain::class.java)
            intent.putExtra("currency", currency)
            intent.putExtra("buy_price", buyPrice)
            intent.putExtra("sell_price", sellPrice)
            startActivity(intent)
        }

    }
}