package com.example.evaluacion1

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Column(modifier = Modifier.padding(20.dp)) {

                Button(onClick = {
                    startActivity(Intent(this@MainActivity, HonorariosActivity::class.java))
                }) {
                    Text("Ir a Honorarios")
                }

                Spacer(modifier = Modifier.height(10.dp))

                Button(onClick = {
                    startActivity(Intent(this@MainActivity, ContratoActivity::class.java))
                }) {
                    Text("Ir a Contrato")
                }
            }
        }
    }
}