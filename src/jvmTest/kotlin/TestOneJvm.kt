import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class TestOneJvm :
    FunSpec({
        test("should succeed") {
            true shouldBe true
        }

        test("should fail") {
            true shouldBe false
        }

        context("inner suite") {
            test("nested") {
                true shouldBe true
            }
        }
    })
