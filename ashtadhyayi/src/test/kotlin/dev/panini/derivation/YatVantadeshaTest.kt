package dev.panini.derivation

import dev.panini.shiksha.Samjna
import kotlin.test.*

class YatVantadeshaTest {
    private val engine = KrdantaEngine()
    private fun yat(dhatu: String, meaning: DerivationalMeaning? = null) =
        engine.derive(KrdantaDerivationRequest(dhatu, Samjna.YAT, meaning = meaning))

    @Test fun `yat takes no it because val excludes y (7_2_35)`() {
        assertTrue(yat("लू").applications.none { it.sutra == "7.2.35" })
    }

    @Test fun `a guna o made before yat becomes av (6_1_79 with 6_1_80)`() {
        for ((dhatu, form) in listOf("लू" to "लव्य", "पू" to "पव्य")) {
            val result = yat(dhatu)
            assertEquals(form, result.final.surface)
            assertTrue(result.applications.any { it.sutra == "6.1.79" })
        }
    }

    @Test fun `kshi and ji take ay only in the shakya sense (6_1_81)`() {
        assertEquals("क्षय्य", yat("क्षि", DerivationalMeaning.SHAKYA).final.surface)
        assertEquals("जय्य", yat("जि", DerivationalMeaning.SHAKYA).final.surface)
        assertEquals("क्षेय", yat("क्षि").final.surface)
        assertEquals("जेय", yat("जि").final.surface)
    }

    @Test fun `kri takes ay only when set out for purchase (6_1_82)`() {
        assertEquals("क्रय्य", yat("क्री", DerivationalMeaning.KRAYARTHA).final.surface)
        assertEquals("क्रेय", yat("क्री").final.surface)
        assertEquals("चेय", yat("चि", DerivationalMeaning.SHAKYA).final.surface)
    }
}
