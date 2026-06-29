package com.example

import de.infix.testBalloon.framework.core.testSuite

val Dependent1TestSuite by testSuite {
    test("t-top 1") {
    }

    testSuite("middle") {
        test("t-middle 1") {
        }

        testSuite("lower") {
            test("t-lower 1") {
            }
        }
    }
}
