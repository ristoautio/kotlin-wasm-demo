package org.example.kotlinwasm

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource

import kotlinwasmdemo.composeapp.generated.resources.Res
import kotlinwasmdemo.composeapp.generated.resources.compose_multiplatform
import org.jetbrains.skia.skottie.Logger
import kotlin.time.measureTime

fun test() {
    js("""
    console.log('Hello from Kotlin/JS!');
""")
}

fun isPrimeNumber(number: Int): Boolean {
    js("""
    console.log('Checking if', number, 'is a prime number');   
    
        if (number <= 1) return false;
        for (let i = 2; i < number; i++) {
            if (number % i === 0) return false;
        }
        return true;
""")
}

class Utility {
    companion object {
        fun checkIfPrime(number: Int): Boolean {
            if (number <= 1) return false
            for (i in 2 until number) {
                if (number % i == 0) return false
            }
            return true
        }
    }
}


@Composable
fun App() {
    MaterialTheme {
        var showContent by remember { mutableStateOf(false) }
        var content by remember { mutableStateOf("") }
        var jsInput by remember { mutableStateOf("") }
        var wasmInput by remember { mutableStateOf("") }

        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text("Hello from Kotlin")

            Row {

                PrimeInput(jsInput, onInputChange = { jsInput = it }, onButtonClick = {
                    showContent = false
                    test()
                    val number = jsInput.toIntOrNull() ?: 0
                    var isPrime = false
                    val duration = measureTime {
                        isPrime = isPrimeNumber(number)
                    }
                    content = "JS: number is $number, is prime: $isPrime (in ${duration.inWholeMilliseconds} ms)"
                    showContent = true
                })

                PrimeInput(wasmInput, onInputChange = { wasmInput = it }, onButtonClick = {
                    showContent = false
                    val number = wasmInput.toIntOrNull() ?: 0

                    var isPrime = false
                    val duration = measureTime {
                        isPrime = Utility.checkIfPrime(number)
                    }

                    content = "WASM: number is $number, is prime: $isPrime (in ${duration.inWholeMilliseconds} ms)"
                    showContent = true
                })
            }


            AnimatedVisibility(showContent) {
                Text(content)
            }

        }
    }



}