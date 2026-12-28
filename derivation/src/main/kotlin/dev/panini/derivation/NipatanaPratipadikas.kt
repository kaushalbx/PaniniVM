package dev.panini.derivation

import dev.panini.core.Linga
import dev.panini.vyakaranam.lexicon.PratipadikaEntry

/** Words a sūtra gives ready made (निपातन) or a gaṇa or vārttika states whole, each with its source. */
object NipatanaPratipadikas {
    private val BOTH = setOf(Linga.PUMS, Linga.NAPUMSAKA)

    /** The sūtra, its words, and whether they qualify a noun. */
    private val stated: List<Triple<String, List<String>, Boolean>> = listOf(
        Triple("6.1.153", listOf("प्रस्कण्व", "हरिश्चन्द्र"), false),
        Triple("6.1.156", listOf("कारस्कर"), false),
        Triple("8.3.91", listOf("कपिष्ठल"), false),
        Triple("3.3.78", listOf("अन्तर्घन"), false),
        Triple("3.3.80", listOf("उद्घन"), false),
        // क्षुब्धो मन्थः, क्षुब्धा गिरिनदी (Kāśikā).
        Triple("7.2.18", listOf("क्षुब्ध", "लग्न", "म्लिष्ट", "विरिब्ध", "फाण्ट", "बाढ"), true),
        // दरिद्रातीति दरिद्रः, with अच् of 3.1.134 (Kāśikā on 6.4.114, vārttika).
        Triple("6.4.114", listOf("दरिद्र"), true),
    )

    /** 3.1.134, the nandyādi gaṇa: नन्दन, रमण, शोभन. */
    private fun nandyadi() = dev.panini.ganapatha.NandyadiGana.members.map { (it.upadesha ?: it.text).trim() }.filter { it.endsWith("नः") || it.endsWith("णः") }.map { it.dropLast(1) }

    /** Words whose upapada the sūtra itself names: प्रियंवद and वशंवद (3.2.38), द्विषन्तप and परन्तप (3.2.39), जनमेजय (3.2.28, Kāśikā). */
    private fun withUpapada(): List<String> = listOf(Triple("वद्", "प्रिय", false), Triple("वद्", "वश", false), Triple("तप्", "द्विषत्", true), Triple("तप्", "पर", true), Triple("एज्", "जन", true), Triple("एज्", "अङ्ग", true)).flatMap { (root, before, nic) ->
        runCatching { KrtSenseEngine().deriveAll(KrtSenseRequest(root, DerivationalMeaning.KARTR, before, UpapadaRelation.KARMAN, nic = nic)) }.getOrDefault(emptyList()).filter { it.affix in setOf("खच्", "खश्") }.map { it.stem }
    }

    fun entries(): List<PratipadikaEntry> = stated.flatMap { (_, words, adjective) -> words.map { PratipadikaEntry(it, if (adjective) BOTH else setOf(Linga.PUMS)) } } +
        (nandyadi() + withUpapada()).distinct().map { PratipadikaEntry(it, BOTH) }
}
