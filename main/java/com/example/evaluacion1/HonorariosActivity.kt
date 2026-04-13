package com.example.evaluacion1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text

class HonorariosActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var sueldo by remember { mutableStateOf("") }
            var resultado by remember { mutableStateOf("") }

            Column {
                TextField(
                    value = sueldo,
                    onValueChange = { sueldo = it },
                    label = { Text("Sueldo bruto") }
                )

                Button(onClick = {
                    if (sueldo.isNotEmpty()) {
                        val emp = Honorarios(sueldo.toDouble())
                        resultado = "Líquido: ${emp.calcularLiquido()}"
                    }
                }) {
                    Text("Calcular")
                }

                Text(resultado)
            }
        }
    }
}