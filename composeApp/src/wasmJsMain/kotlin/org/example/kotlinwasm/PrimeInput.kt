package org.example.kotlinwasm

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PrimeInput(input: String, onInputChange: (String) -> Unit, onButtonClick: () -> Unit) {
        Column(modifier = Modifier.padding(4.dp)) {
            TextField(input, onValueChange = onInputChange)
            Button(onClick = {
                onButtonClick()
            }) {
                Text("Click me!")
            }
        }
}