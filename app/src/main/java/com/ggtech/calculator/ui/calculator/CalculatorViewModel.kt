package com.ggtech.calculator.ui.calculator

import androidx.lifecycle.ViewModel
import com.ggtech.calculator.core.ExpressionEvaluator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class CalculatorUiState(
    val expression: String = "",
    val result: String = "0",
    val history: List<HistoryEntry> = emptyList()
)

data class HistoryEntry(
    val expression: String,
    val result: String
)

class CalculatorViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CalculatorUiState())
    val uiState: StateFlow<CalculatorUiState> = _uiState.asStateFlow()

    fun onKey(key: String) {
        when (key) {
            "AC" -> clear()
            "DEL" -> delete()
            "=" -> equals()
            "()" -> appendParentheses()
            else -> append(key)
        }
    }

    private fun append(token: String) {
        _uiState.update { it.copy(expression = it.expression + token) }
    }

    private fun appendParentheses() {
        _uiState.update { state ->
            val open = state.expression.count { it == '(' }
            val close = state.expression.count { it == ')' }
            val next = if (open > close && !state.expression.endsWith("(")) ")" else "("
            state.copy(expression = state.expression + next)
        }
    }

    private fun clear() {
        _uiState.update { it.copy(expression = "", result = "0") }
    }

    private fun delete() {
        _uiState.update { state ->
            if (state.expression.isEmpty()) state
            else state.copy(expression = state.expression.dropLast(1))
        }
    }

    private fun equals() {
        val current = _uiState.value.expression
        if (current.isBlank()) return

        when (val result = ExpressionEvaluator.evaluate(current)) {
            is ExpressionEvaluator.EvalResult.Success -> {
                val formatted = ExpressionEvaluator.format(result.value)
                _uiState.update { state ->
                    state.copy(
                        result = formatted,
                        history = listOf(HistoryEntry(current, formatted)) + state.history
                    )
                }
            }

            is ExpressionEvaluator.EvalResult.Failure -> {
                _uiState.update { it.copy(result = result.message) }
            }
        }
    }
}
