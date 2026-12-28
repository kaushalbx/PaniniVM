package dev.panini.derivation

import dev.panini.core.*
import dev.panini.dhatupatha.DhatuPatha
import kotlin.test.*

/** The participles in शतृ and शानच् (3.2.124), which stand for लट् and take the sign of the root's class. */
class ParticipleTest {
    private val engine = KrdantaEngine()
    private fun stem(root: String, affix: String, prayoga: Prayoga = Prayoga.KARTARI, sanadi: List<String> = emptyList()) =
        (engine.deriveSourceStem(root, affix, sanadiPratyayas = sanadi, prayoga = prayoga) as KrdantaSourceStem.Productive).surface

    @Test fun `every class of root`() {
        for ((root, form) in listOf("01.0001" to "भवत्", "01.1137" to "गच्छत्", "01.1077" to "तिष्ठत्", "01.1092" to "शृण्वत्", "02.0060" to "सत्", "03.0001" to "जुह्वत्", "03.0006" to "बिभ्रत्",
            "04.0001" to "दीव्यत्", "05.0001" to "सुन्वत्", "06.0078" to "इच्छत्", "07.0001" to "रुन्धत्", "08.0001" to "तन्वत्", "08.0010" to "कुर्वत्", "09.0001" to "क्रीणत्", "10.0001" to "चोरयत्", "10.0389" to "कथयत्"))
            assertEquals(form, stem(root, "शतृँ"), root)
        for ((root, form) in listOf("01.0002" to "एधमान", "02.0026" to "शयान", "02.0011" to "आसीन", "03.0010" to "ददान", "05.0001" to "सुन्वान", "07.0017" to "भुञ्जान", "08.0010" to "कुर्वाण", "10.0001" to "चोरयमाण"))
            assertEquals(form, stem(root, "शानच्"), root)
    }

    @Test fun `for the thing done and with a sanadi affix`() {
        for ((root, form) in listOf("08.0010" to "क्रियमाण", "03.0010" to "दीयमान", "10.0001" to "चोर्यमाण", "10.0389" to "कथ्यमान", "01.1137" to "गम्यमान"))
            assertEquals(form, stem(root, "शानच्", Prayoga.KARMANI), root)
        assertEquals("कारयत्", stem("08.0010", "शतृँ", sanadi = listOf("णिच्")))
        assertEquals("आदयत्", stem("02.0001", "शतृँ", sanadi = listOf("णिच्")))
        assertEquals("पिपठिषत्", stem("01.0381", "शतृँ", sanadi = listOf("सन्")))
    }

    /** 3.2.124 puts शतृ for the लट् of the verb, so पठत् and पठन्ति have the same stem. A fifth of the roots are tried. */
    @Test fun `the stem before satr is the stem before the third plural`() {
        // इक् is said with अधि only, and its present is disputed; धूञ् and प्रीञ् have a stem of either kind.
        val leftOut = setOf("02.0042", "10.0372", "10.0373")
        val wrong = DhatuPatha.all.filterIndexed { i, it -> i % 5 == 0 && it.id !in leftOut }.parallelStream().map { root ->
            val verb = runCatching { TingantaEngine().derive(TingantaDerivationRequest(root.id, vacana = Vacana.BAHUVACANA, pada = PadaType.PARASMAIPADA)).final.surface }.getOrNull()
            val participle = if (verb == null) null else stem(root.id, "शतृँ")
            val expected = if (verb?.endsWith("न्ति") == true) verb.dropLast(4) + "त्" else verb?.dropLast(2) + "त्"
            if (verb == null || participle == expected) null else "${root.id} $participle $verb"
        }.toList().filterNotNull()
        assertEquals(emptyList(), wrong)
    }
}
