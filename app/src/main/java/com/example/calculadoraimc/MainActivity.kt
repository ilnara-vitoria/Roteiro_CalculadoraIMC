package com.example.calculadoraimc

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etPeso: EditText
    private lateinit var etAltura: EditText
    private lateinit var btnCalcular: Button
    private lateinit var tvResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etPeso = findViewById(R.id.etPeso)
        etAltura = findViewById(R.id.etAltura)
        btnCalcular = findViewById(R.id.btnCalcular)
        tvResultado = findViewById(R.id.tvResultado)

        btnCalcular.setOnClickListener {
            calcularIMC()
        }
    }

    private fun calcularIMC() {
        val pesoText = etPeso.text.toString()
        val alturaText = etAltura.text.toString()

        if (pesoText.isEmpty() || alturaText.isEmpty()) {
            tvResultado.text = "Por favor, preencha todos os campos."
            return
        }

        val peso = pesoText.toFloatOrNull()
        val altura = alturaText.toFloatOrNull()

        if (peso == null || altura == null || altura == 0f) {
            tvResultado.text = "Dados inválidos!"
            return
        }

        val imc = peso / (altura * altura)
        val classificacao = when {
            imc < 18.5 -> "Abaixo do peso"
            imc < 24.9 -> "Peso normal"
            imc < 29.9 -> "Sobrepeso"
            imc < 34.9 -> "Obesidade grau I"
            imc < 39.9 -> "Obesidade grau II"
            else -> "Obesidade grau III"
        }

        val resultado = "Seu IMC é: %.2f\nClassificação: %s\nDesenvolvido por Ilnara Vitória"
            .format(imc, classificacao)

        tvResultado.text = resultado
    }
}
