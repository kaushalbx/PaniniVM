package dev.panini.derivation

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class PriorActionDerivationTest {
    private val engine = KrdantaEngine()

    @Test
    fun `nic is deleted before lyap once the root vowel is lengthened`() {
        // 1.1.5 bars guṇa of णि before ल्यप्; 7.2.116 lengthens अ; 6.4.51 then deletes णि.
        assertEquals("विभाज्य", engine.deriveSourceStem("भज्", "ल्यप्", listOf("णिच्"), listOf("वि")).surface)
    }

    @Test
    fun `nic becomes ay before lyap after a light syllable`() {
        // 6.4.56 ल्यपि लघुपूर्वात्: a मित् root and अदन्त roots keep the light vowel.
        fun stem(root: String, prefix: String) =
            engine.deriveSourceStem(root, "ल्यप्", listOf("णिच्"), listOf(prefix)).surface
        assertEquals("प्रणमय्य", stem("नम्", "प्र"))
        assertEquals("अवगमय्य", stem("गम्", "अव"))
        assertEquals("विगणय्य", stem("गण्", "वि"))
        // A heavy syllable still loses णि (6.4.51).
        assertEquals("निपात्य", stem("पत्", "नि"))
    }

    @Test
    fun `explicit lyap uses the contextual ktva replacement derivation`() {
        val lyap = assertIs<KrdantaSourceStem.Productive>(engine.deriveSourceStem(
            "युज्", "ल्यप्", listOf("णिच्"), listOf("वि"),
        ))
        val ktva = assertIs<KrdantaSourceStem.Productive>(engine.deriveSourceStem(
            "युज्", "क्त्वा", listOf("णिच्"), listOf("वि"),
        ))
        assertEquals("वियोज्य", lyap.surface)
        assertEquals(ktva.surface, lyap.surface)
    }

    @Test
    fun `lyap without its contextual prefix stays unresolved`() {
        val stem = assertIs<KrdantaSourceStem.Unresolved>(engine.deriveSourceStem("युज्", "ल्यप्"))
        assertEquals(KrdantaSourceStem.Unresolved.Reason.INVALID_AFFIX_CONTEXT, stem.reason)
    }
}
