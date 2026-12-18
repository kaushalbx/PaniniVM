package dev.panini.derivation

import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import kotlin.test.*
import dev.panini.derivation.DerivationalEnvironment as E

/** सुट् in 6.1.140–6.1.157: कॄ after उप, प्रति and अप, and the forms these sūtras state, each only in its stated sense. */
class SutNipatanaTest {
    private val sandhi = SandhiEngine()
    private val kr = DhatuPatha.all.first { it.upadesha == "कॄ" && it.id.startsWith("06.") }

    /** 8.4.47 doubles a consonant as a further option; only the सुट् choice is under test. */
    private fun List<String>.leastDoubled(): Set<String> {
        val doubled = Regex("(.)्\\1")
        val least = minOf { doubled.findAll(it).count() }
        return filter { doubled.findAll(it).count() == least }.toSet()
    }

    private fun join(left: String, right: String, vararg env: E) = sandhi.joinAll(listOf(
        SandhiEngine.Pada(DerivationTerm("l", left, TermKind.PRATIPADIKA, upadesha = left)),
        SandhiEngine.Pada(DerivationTerm("r", right, TermKind.PRATIPADIKA, upadesha = right))),
        environments = env.toSet() + E.SAMASA_PURVAPADA).map { it.final.surface }.leastDoubled()

    private fun prefix(upasarga: String, verb: String, vararg env: E) = sandhi.joinAll(listOf(
        SandhiEngine.Pada(DerivationTerm("l", upasarga, TermKind.PRATIPADIKA, upadesha = upasarga), samjnas = setOf(Samjna.UPASARGA)),
        SandhiEngine.Pada(DerivationTerm("r", verb, TermKind.PRATIPADIKA, upadesha = verb, sourceDhatuId = kr.id))),
        environments = env.toSet() + E.KRIYAYOGA).map { it.final.surface }.leastDoubled()

    @Test fun `kr after upa, prati and apa (6_1_140 to 6_1_142)`() {
        assertEquals(setOf("उपस्किरति"), prefix("उप", "किरति", E.LAVANA))
        assertEquals(setOf("उपकिरति"), prefix("उप", "किरति"))
        assertEquals(setOf("प्रतिस्कीर्णम्"), prefix("प्रति", "कीर्णम्", E.HIMSA))
        assertEquals(setOf("उपस्कीर्णम्"), prefix("उप", "कीर्णम्", E.HIMSA))
        assertEquals(setOf("अपस्किरते"), prefix("अप", "किरते", E.CATUSHPAD_SHAKUNI_ALEKHANA))
        assertEquals(setOf("अपकिरते"), prefix("अप", "किरते"))
    }

    @Test fun `stated forms in their senses (6_1_143 to 6_1_150)`() {
        assertEquals(setOf("कुस्तुम्बुरु"), join("कु", "तुम्बुरु", E.JATI))
        assertEquals(setOf("अपरस्पर"), join("अपर", "पर", E.KRIYA_SATATYA))
        assertEquals(setOf("गोष्पद"), join("गो", "पद", E.SEVITA_ASEVITA_PRAMANA))
        assertEquals(setOf("गोपद"), join("गो", "पद"))
        assertEquals(setOf("आस्पद"), join("आ", "पद", E.PRATISHTHA))
        assertEquals(setOf("आश्चर्य"), join("आ", "चर्य", E.ANITYA))
        assertEquals(setOf("आचर्य"), join("आ", "चर्य"))
        assertEquals(setOf("अवस्कर"), join("अव", "कर", E.VARCASKA))
        assertEquals(setOf("अपस्कर"), join("अप", "कर", E.RATHANGA))
        assertEquals(setOf("विष्किर", "विकिर"), join("वि", "किर", E.SHAKUNI))
    }

    @Test fun `stated forms in their senses (6_1_151 to 6_1_157)`() {
        assertEquals(setOf("सुश्चन्द्र"), join("सु", "चन्द्र", E.MANTRA))
        assertEquals(setOf("प्रतिष्कश"), join("प्रति", "कश"))
        assertEquals(setOf("प्रस्कण्व"), join("प्र", "कण्व", E.RSHI))
        assertEquals(setOf("हरिश्चन्द्र"), join("हरि", "चन्द्र", E.RSHI))
        assertEquals(setOf("मस्कर"), join("मा", "कर", E.VENU))
        assertEquals(setOf("मस्करिन्"), join("मा", "करिन्", E.PARIVRAJAKA))
        assertEquals(setOf("कास्तीर"), join("का", "तीर", E.NAGARA))
        assertEquals(setOf("अजस्तुन्द"), join("अज", "तुन्द", E.NAGARA))
        assertEquals(setOf("कारस्कर"), join("कार", "कर", E.VRKSHA))
        assertEquals(setOf("पारस्कर"), join("पार", "कर", E.SAMJNA))
        assertEquals(setOf("तस्कर"), join("तद्", "कर", E.SAMJNA))
        assertEquals(setOf("बृहस्पति"), join("बृहत्", "पति", E.SAMJNA))
        assertEquals(setOf("वनस्पति"), join("वन", "पति", E.SAMJNA))
        assertEquals(setOf("प्रायश्चित्त"), join("प्राय", "चित्त", E.SAMJNA))
    }
}
