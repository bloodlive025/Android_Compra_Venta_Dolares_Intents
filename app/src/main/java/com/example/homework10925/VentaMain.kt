package com.example.homework10925

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.homework10925.databinding.ActivityVentaMainBinding

class VentaMain : AppCompatActivity() {
    private lateinit var binding: ActivityVentaMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContentView(R.layout.activity_venta_main)
        val currency = intent.getStringExtra("currency")
        val buyPrice = intent.getDoubleExtra("sell_price", 0.0)

        binding = ActivityVentaMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvCurrency.text="Ingrese el monto a cambiar de $currency"

        /*
        val etAmount: EditText = findViewById(R.id.et_amount)
        val btnCalculate: Button = findViewById(R.id.btn_calculate)
        val tvResult: TextView = findViewById(R.id.tv_result)
        val btnBack: Button = findViewById(R.id.btn_back)
*/
        binding.btnCalculateVenta.setOnClickListener {
            if (binding.etAmountVenta.text.toString().isEmpty()) {
                Toast.makeText(this, "Ingrese la cantidad de $currency a vender", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val etAmount = binding.etAmountVenta.text.toString()
            val amount = etAmount.toDouble()
            val monto = amount * buyPrice
            val message = "Monto en $currency que se debe recibir: $monto"
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
            binding.tvResultVenta.text = message
        }

        binding.btnBackVenta.setOnClickListener {
            finish()
        }
    }
}