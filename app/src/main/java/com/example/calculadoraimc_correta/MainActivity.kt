package com.example.calculadoraimc_correta

import android.content.Intent // IMPORTANTE: Precisamos disso
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Declara os campos no topo para usar no onCreate e onResume
    private lateinit var editTextAltura: EditText
    private lateinit var editTextPeso: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Pegar os componentes
        editTextAltura = findViewById(R.id.RecebeAltura)
        editTextPeso = findViewById(R.id.RecebePeso)
        val buttonCalcular = findViewById<Button>(R.id.BTNcalc)
        val buttonLimpar = findViewById<Button>(R.id.BTNlimpar)

        buttonCalcular.setOnClickListener {
            val alturaflt = editTextAltura.text.toString().toFloatOrNull()
            val pesoflt = editTextPeso.text.toString().toFloatOrNull()

            // 2. Validação (continua igual)
            if (alturaflt == null || alturaflt <= 0f) {
                Toast.makeText(this, "Por favor, insira uma Altura válida!", Toast.LENGTH_LONG).show()
                editTextAltura.requestFocus()
            } else if (pesoflt == null || pesoflt <= 0f) {
                Toast.makeText(this, "Por favor, insira um Peso válido!", Toast.LENGTH_LONG).show()
                editTextPeso.requestFocus()
            } else {



                // 3. Calcular
                val imc = pesoflt / (alturaflt * alturaflt)
                val cat = when {
                    imc < 18.5 -> "Magro (Abaixo do peso)"
                    imc < 25.0 -> "Normal"
                    imc < 30.0 -> "Sobrepeso"
                    imc < 35.0 -> "Obesidade (Grau I)"
                    imc < 40.0 -> "Obesidade (Grau II)"
                    else -> "Obesidade (Grau III ou Mórbida)"
                }

                // 4. Criar a "Intenção" de abrir a nova tela (MainActivity2)
                val intent = Intent(this, MainActivity2::class.java)

                // 5. "Embrulhar" os dados para enviar junto
                intent.putExtra("EXTRA_IMC_VALOR", imc)
                intent.putExtra("EXTRA_IMC_CATEGORIA", cat)

                // 6. Iniciar a nova tela
                startActivity(intent)

                // --- FIM DA MUDANÇA ---
            }
        }

        buttonLimpar.setOnClickListener {
            limparCampos()
        }
    }

    // REQUISITO 5: Limpar os campos ao voltar para esta tela
    override fun onResume() {
        super.onResume()
        limparCampos()
    }


    private fun limparCampos() {
        editTextAltura.text.clear()
        editTextPeso.text.clear()
        editTextAltura.requestFocus() // Põe o cursor no primeiro campo
    }
}