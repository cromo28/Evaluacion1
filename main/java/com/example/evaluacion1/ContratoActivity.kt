package com.example.evaluacion1

import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.appcompat.app.AppCompatActivity

class ContratoActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL

        val input = EditText(this)
        input.hint = "Sueldo bruto"

        val boton = Button(this)
        boton.text = "Calcular"

        val resultado = TextView(this)

        boton.setOnClickListener {
            if (input.text.isNotEmpty()) {
                val emp = Contrato(input.text.toString().toDouble())
                resultado.text = "Líquido: ${emp.calcularLiquido()}"
            }
        }

        val volver = Button(this)
        volver.text = "Volver"
        volver.setOnClickListener {
            finish()
        }

        layout.addView(input)
        layout.addView(boton)
        layout.addView(resultado)
        layout.addView(volver)

        setContentView(layout)
    }
}