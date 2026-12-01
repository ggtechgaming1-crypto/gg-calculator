package com.ggtech.calculator

import com.ggtech.calculator.core.ExpressionEvaluator
import org.junit.Assert.assertEquals
import org.junit.Test

class ExpressionEvaluatorTest {

    @Test
    fun addition_isCorrect() {
        assertEquals("4", ExpressionEvaluator.evaluateToString("2+2"))
    }

    @Test
    fun precedence_isRespected() {
        assertEquals("14", ExpressionEvaluator.evaluateToString("2+3*4"))
    }

    @Test
    fun parentheses_areRespected() {
        assertEquals("20", ExpressionEvaluator.evaluateToString("(2+3)*4"))
    }

    @Test
    fun power_isRightAssociative() {
        assertEquals("512", ExpressionEvaluator.evaluateToString("2^3^2"))
    }

    @Test
    fun divideByZero_returnsError() {
        assertEquals(
            "Cannot divide by zero",
            ExpressionEvaluator.evaluateToString("5/0")
        )
    }

    @Test
    fun constants_areEvaluated() {
        val result = ExpressionEvaluator.evaluate("pi")
        assert(result is ExpressionEvaluator.EvalResult.Success)
    }
}
