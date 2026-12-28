package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationTerm
import dev.panini.shiksha.*

/*
 * Words a sūtra names (पतिपुत्रपृष्ठ…, अव्यादवद्यात्…). A finished word is known by the stem it was derived from, or, where it is given
 * only as a form, by being a form of that stem; a longer word that merely begins alike (पतिव्रता, कृति) is not meant.
 */

/** A final स्, रुँ or visarga, and a final म् or anusvāra, are one ending here. */
private fun List<Varna>.withPlainEnding(): List<Varna> = when (lastOrNull()) {
    Vyanjana.SA, Vyanjana.RA -> dropLast(1) + Ayogavaha.VISARGA
    Ayogavaha.ANUSVARA -> dropLast(1) + Vyanjana.MA
    Vyanjana.DA -> dropLast(1) + Vyanjana.TA
    else -> this
}

internal fun wordForms(vararg words: String): Set<List<Varna>> = words.mapTo(mutableSetOf()) { it.toVarnas().withPlainEnding() }

/** The case forms of a masculine, neuter or feminine stem in अ. */
internal fun aStemForms(stem: String): Set<List<Varna>> = wordForms(*listOf("", "ः", "ौ", "ाः", "म्", "ान्", "ेन", "ेण", "ाभ्याम्", "ैः",
    "ाय", "ेभ्यः", "ात्", "स्य", "योः", "ानाम्", "ाणाम्", "े", "ेषु", "ानि", "ाणि", "ा", "ाम्", "या", "ाभिः", "ायै", "ाभ्यः", "ायाः",
    "ायाम्", "ासु").map { stem + it }.toTypedArray())

internal fun DerivationTerm.isWord(words: Set<List<Varna>>) = varnas.withPlainEnding() in words

internal fun DerivationTerm.isFormOf(stem: String, forms: Set<List<Varna>>) = upadesha == stem || isWord(forms)
