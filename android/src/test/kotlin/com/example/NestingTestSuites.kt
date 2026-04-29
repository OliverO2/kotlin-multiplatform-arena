package com.example

import de.infix.testBalloon.framework.core.testSuite

val NestingHost by testSuite {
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

val NestingHost2 by testSuite("nesting host 2") {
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
