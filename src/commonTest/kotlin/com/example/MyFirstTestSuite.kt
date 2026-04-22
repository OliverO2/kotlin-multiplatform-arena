package com.example

import de.infix.testBalloon.framework.core.testSuite

val MyFirstTestSuite by testSuite {
    test("string length") {
        require("Test me!".length == 8)
    }
}
