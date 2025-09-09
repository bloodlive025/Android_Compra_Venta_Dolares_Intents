package com.example.homework10925

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.homework10925.databinding.ActivityComprarMainBinding

class ComprarMain : AppCompatActivity() {
    private lateinit var binding: ActivityComprarMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContentView(R.layout.activity_comprar_main)
        val currency = intent.getStringExtra("currency")
        val buyPrice = intent.getDoubleExtra("buy_price", 0.0)

        binding = ActivityComprarMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        /*
        val etAmount: EditText = findViewById(R.id.et_amount)
        val btnCalculate: Button = findViewById(R.id.btn_calculate)
        val tvResult: TextView = findViewById(R.id.tv_result)
        val btnBack: Button = findViewById(R.id.btn_back)
*/
        binding.btnCalculate.setOnClickListener {
            if (binding.etAmount.text.toString().isEmpty()) {
                Toast.makeText(this, "Ingrese la cantidad de $currency a comprar", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val etAmount = binding.etAmount.text.toString()
            val amount = etAmount.toDouble()
            val monto = amount * buyPrice
            val message = "Monto que se debe recibir: $monto"
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
            binding.tvResult.text = message
        }

        binding.btnBack.setOnClickListener {
            finish()
        }
    }
}