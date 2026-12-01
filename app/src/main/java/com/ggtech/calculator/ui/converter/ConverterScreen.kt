package com.ggtech.calculator.ui.converter

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ggtech.calculator.core.ExpressionEvaluator

/**
 * Simple unit converter: converts between metres, kilometres, miles and feet.
 */
@Composable
fun ConverterScreen(modifier: Modifier = Modifier) {
    var metres by remember { mutableStateOf("1") }

    val value = metres.toDoubleOrNull() ?: 0.0

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = metres,
            onValueChange = { metres = it },
            label = { Text("Meters") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        ConversionRow("Kilometers", value / 1000.0)
        ConversionRow("Miles", value / 1609.344)
        ConversionRow("Feet", value * 3.280839895)
        ConversionRow("Inches", value * 39.37007874)
    }
}

@Composable
private fun ConversionRow(label: String, result: Double) {
    Column {
        Text(text = label, style = MaterialTheme.typography.labelLarge)
        Text(
            text = ExpressionEvaluator.format(result),
            style = MaterialTheme.typography.headlineSmall
        )
    }
}
