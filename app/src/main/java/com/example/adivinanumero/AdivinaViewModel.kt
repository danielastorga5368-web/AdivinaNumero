package com.example.adivinanumero

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlin.random.Random

class AdivinaViewModel : ViewModel() {

    var randomNumber by mutableStateOf(0)
    var userInput by mutableStateOf("")
    var mensaje by mutableStateOf("")
    var win by mutableStateOf(false)

    init {
        restartGame()
    }

    fun restartGame() {
        randomNumber = Random.nextInt(1, 101)
        userInput = ""
        mensaje = "la larva"
        win = false
    }

    fun onInputChange(newText: String) {
        if (newText.all { it.isDigit() }) {
            userInput = newText
        } else if (newText.isEmpty()) {
            userInput = ""
        }
    }

    fun checkGuess() {
        val guess = userInput.toIntOrNull()
        if (guess == null) {
            mensaje = "Dime un número válido"
            return
        }

        when {
            guess < randomNumber -> mensaje = "Muy bajo"
            guess > randomNumber -> mensaje = "Muy alto"
            else -> {
                mensaje = "TOMA el número era $randomNumber !!!!!!!!!!!!!!"
                win = true
            }
        }
    }
}