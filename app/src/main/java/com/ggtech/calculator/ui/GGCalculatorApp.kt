package com.ggtech.calculator.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import com.ggtech.calculator.R
import com.ggtech.calculator.ui.calculator.CalculatorScreen
import com.ggtech.calculator.ui.converter.ConverterScreen

private enum class Screen(val labelRes: Int, val icon: ImageVector) {
    Calculator(R.string.tab_calculator, Icons.Filled.Calculate),
    Converter(R.string.tab_converter, Icons.Filled.SwapHoriz)
}

@Composable
fun GGCalculatorApp() {
    var selected by remember { mutableIntStateOf(0) }
    val screens = Screen.entries

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                screens.forEachIndexed { index, screen ->
                    NavigationBarItem(
                        selected = selected == index,
                        onClick = { selected = index },
                        icon = { Icon(screen.icon, contentDescription = null) },
                        label = { Text(stringResource(screen.labelRes)) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            when (screens[selected]) {
                Screen.Calculator -> CalculatorScreen()
                Screen.Converter -> ConverterScreen()
            }
        }
    }
}
