package com.example

import de.infix.testBalloon.framework.core.testSuite
import kotlin.test.assertEquals

val MyFirstTestSuite by testSuite {
    test("string length") {
        assertEquals(8, "Test me!".length)
    }
}
