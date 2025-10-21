package com.example.adivinanumero

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.adivinanumero.ui.theme.AdivinaNumeroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AdivinaNumeroTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GuessGame(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun GuessGame(
    viewModel: AdivinaViewModel = viewModel(),
    modifier: Modifier = Modifier
) {

    Column() {
        Text(text = "Dime un número entre 1 y 100")

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = viewModel.userInput,
            onValueChange = { viewModel.onInputChange(it) },
            label = { Text("Dime el número") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { viewModel.checkGuess() }) {
            Text("Adivinar")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = viewModel.mensaje)

        Spacer(modifier = Modifier.height(16.dp))

        if (viewModel.win) {
            Button(onClick = { viewModel.restartGame() }) {
                Text("Jugar de nuevo")
            }
        }
    }
}