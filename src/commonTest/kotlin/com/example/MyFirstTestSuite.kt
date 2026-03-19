package com.example

import de.infix.testBalloon.framework.core.testSuite

val MyFirstTestSuite by testSuite {
    test("string length") {
        assert("Test me!".length == 7)
    }
}
