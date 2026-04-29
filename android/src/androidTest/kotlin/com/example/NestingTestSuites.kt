package com.example

import de.infix.testBalloon.framework.core.testSuite

val NestingDevice by testSuite {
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

val NestingDevice2 by testSuite("nesting device 2") {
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
