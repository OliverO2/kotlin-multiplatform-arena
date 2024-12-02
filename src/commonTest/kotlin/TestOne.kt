import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class TestOne : FunSpec({
    test("should succeed") {
        true shouldBe true
    }

    test("should fail") {
        true shouldBe false
    }
})
