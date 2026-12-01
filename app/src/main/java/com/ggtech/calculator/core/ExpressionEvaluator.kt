package com.ggtech.calculator.core

import java.util.Locale

/**
 * A small, dependency-free arithmetic expression evaluator.
 *
 * Supports: + - * / % ^ , unary minus, parentheses, constants (pi, e)
 * and functions (sin, cos, tan, log, ln, sqrt, abs).
 *
 * Uses a recursive-descent parser and returns a [Result] so that callers can
 * surface errors without throwing.
 */
object ExpressionEvaluator {

    sealed interface EvalResult {
        data class Success(val value: Double) : EvalResult
        data class Failure(val message: String) : EvalResult
    }

    fun evaluate(expression: String): EvalResult {
        return try {
            val parser = Parser(expression)
            val value = parser.parseExpression()
            parser.skipWhitespace()
            if (!parser.isAtEnd()) {
                return EvalResult.Failure("Unexpected '${parser.current()}'")
            }
            if (value.isNaN() || value.isInfinite()) {
                return EvalResult.Failure("Result is not a number")
            }
            EvalResult.Success(value)
        } catch (e: ArithmeticException) {
            EvalResult.Failure(e.message ?: "Math error")
        } catch (e: IllegalArgumentException) {
            EvalResult.Failure(e.message ?: "Invalid expression")
        }
    }

    fun evaluateToString(expression: String): String =
        when (val result = evaluate(expression)) {
            is EvalResult.Success -> format(result.value)
            is EvalResult.Failure -> result.message
        }

    fun format(value: Double): String {
        if (value == value.toLong().toDouble() && !value.toString().contains('E')) {
            return value.toLong().toString()
        }
        return String.format(Locale.US, "%.10g", value).trimEnd('0').trimEnd('.')
    }

    private class Parser(private val input: String) {
        private var pos = 0

        fun parseExpression(): Double {
            var value = parseTerm()
            while (true) {
                skipWhitespace()
                when {
                    match('+') -> value += parseTerm()
                    match('-') -> value -= parseTerm()
                    else -> return value
                }
            }
        }

        private fun parseTerm(): Double {
            var value = parsePower()
            while (true) {
                skipWhitespace()
                when {
                    match('*') -> value *= parsePower()
                    match('/') -> {
                        val divisor = parsePower()
                        if (divisor == 0.0) throw ArithmeticException("Cannot divide by zero")
                        value /= divisor
                    }

                    match('%') -> {
                        val divisor = parsePower()
                        if (divisor == 0.0) throw ArithmeticException("Cannot divide by zero")
                        value %= divisor
                    }

                    else -> return value
                }
            }
        }

        private fun parsePower(): Double {
            val base = parseUnary()
            skipWhitespace()
            if (match('^')) {
                return Math.pow(base, parsePower())
            }
            return base
        }

        private fun parseUnary(): Double {
            skipWhitespace()
            return when {
                match('-') -> -parseUnary()
                match('+') -> parseUnary()
                else -> parsePrimary()
            }
        }

        private fun parsePrimary(): Double {
            skipWhitespace()
            if (match('(')) {
                val value = parseExpression()
                skipWhitespace()
                if (!match(')')) throw IllegalArgumentException("Missing ')'")
                return value
            }

            if (isAtEnd()) throw IllegalArgumentException("Unexpected end of input")

            val c = current()
            if (c.isDigit() || c == '.') return parseNumber()
            if (c.isLetter()) return parseIdentifier()

            throw IllegalArgumentException("Unexpected '$c'")
        }

        private fun parseNumber(): Double {
            val start = pos
            while (!isAtEnd() && (current().isDigit() || current() == '.')) pos++
            // Scientific notation: 1e3, 2.5E-4
            if (!isAtEnd() && (current() == 'e' || current() == 'E')) {
                val save = pos
                pos++
                if (!isAtEnd() && (current() == '+' || current() == '-')) pos++
                if (!isAtEnd() && current().isDigit()) {
                    while (!isAtEnd() && current().isDigit()) pos++
                } else {
                    pos = save
                }
            }
            val token = input.substring(start, pos)
            return token.toDoubleOrNull() ?: throw IllegalArgumentException("Invalid number '$token'")
        }

        private fun parseIdentifier(): Double {
            val start = pos
            while (!isAtEnd() && (current().isLetterOrDigit())) pos++
            val name = input.substring(start, pos).lowercase(Locale.US)

            when (name) {
                "pi" -> return Math.PI
                "e" -> return Math.E
            }

            skipWhitespace()
            if (!match('(')) throw IllegalArgumentException("Unknown symbol '$name'")
            val arg = parseExpression()
            skipWhitespace()
            if (!match(')')) throw IllegalArgumentException("Missing ')' after $name")

            return when (name) {
                "sin" -> Math.sin(Math.toRadians(arg))
                "cos" -> Math.cos(Math.toRadians(arg))
                "tan" -> Math.tan(Math.toRadians(arg))
                "sqrt" -> {
                    if (arg < 0) throw IllegalArgumentException("sqrt of negative number")
                    Math.sqrt(arg)
                }

                "log" -> Math.log10(arg)
                "ln" -> Math.log(arg)
                "abs" -> Math.abs(arg)
                else -> throw IllegalArgumentException("Unknown function '$name'")
            }
        }

        fun skipWhitespace() {
            while (!isAtEnd() && current().isWhitespace()) pos++
        }

        fun isAtEnd(): Boolean = pos >= input.length

        fun current(): Char = input[pos]

        private fun match(expected: Char): Boolean {
            if (!isAtEnd() && current() == expected) {
                pos++
                return true
            }
            return false
        }
    }
}
