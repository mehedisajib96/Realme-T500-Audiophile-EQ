package com.mehedisajib.t500eq

import org.junit.Assert.assertEquals
import org.junit.Test

class EqMathTest {
    @Test fun clampsBandGain() {
        assertEquals(12f, EqMath.sanitizeBandGain(20f))
        assertEquals(-12f, EqMath.sanitizeBandGain(-20f))
    }

    @Test fun offsetsLargestPositiveBoostWithHeadroom() {
        assertEquals(-7f, EqMath.suggestedPreampDb(listOf(2f, 6f, -3f)))
    }

    @Test fun flatCurveReservesOneDb() {
        assertEquals(-1f, EqMath.suggestedPreampDb(emptyList()))
    }
}
