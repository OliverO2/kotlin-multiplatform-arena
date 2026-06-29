package com.example

import de.infix.testBalloon.framework.core.TestConfig
import de.infix.testBalloon.framework.core.TestSuite
import de.infix.testBalloon.framework.core.testSuite
import de.infix.testBalloon.framework.shared.TestElementName
import de.infix.testBalloon.framework.shared.TestRegistering
import de.infix.testBalloon.framework.shared.TestSuitePropertyName

@TestRegistering
fun baseTestSuiteB(
    @TestElementName name: String? = null,
    testConfig: TestConfig = TestConfig,
    @TestSuitePropertyName qualifiedPropertyName: String = ""
): Lazy<TestSuite> = testSuite(name, testConfig, qualifiedPropertyName) {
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
