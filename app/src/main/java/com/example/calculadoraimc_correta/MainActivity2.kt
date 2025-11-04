package com.example.calculadoraimc_correta

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

// ATENÇÃO: O nome da classe é "MainActivity2",
// para bater com o nome do arquivo que você criou
class MainActivity2 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Carrega o layout da sua nova tela
        setContentView(R.layout.activity_main2) // Usando o nome do XML que você criou

        // 2. Pegar os componentes da tela de resultado
        val tvValor = findViewById<TextView>(R.id.tvResultadoValor)
        val tvCategoria = findViewById<TextView>(R.id.tvResultadoCategoria)
        val btnVoltar = findViewById<Button>(R.id.btnVoltar)

        // 3. Receber os dados enviados pela MainActivity (do "Intent")
        val imc = intent.getFloatExtra("EXTRA_IMC_VALOR", 0.0f)
        val categoria = intent.getStringExtra("EXTRA_IMC_CATEGORIA")

        // 4. Mostrar os dados na tela
        tvValor.text = String.format("%.2f", imc)
        tvCategoria.text = categoria

        // 5. Fazer o botão "Voltar" funcionar
        btnVoltar.setOnClickListener {
            // 'finish()' simplesmente fecha esta activity
            // e volta para a tela anterior (a MainActivity)
            finish()
        }
    }
}