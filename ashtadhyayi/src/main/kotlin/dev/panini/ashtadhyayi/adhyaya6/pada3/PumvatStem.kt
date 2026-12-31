package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.3.43–6.3.45 before तरप्, तमप्, रूपप् and कल्पप्: the forms of [stem], a feminine in ई or ऊ, each with the sūtra that gives it. A shortened ङी goes before the masculine stem
 * (पुंवद्भावाद् ह्रस्वत्वं खिद्घादिकेषु, Kāśikā on 6.3.42): ब्राह्मणितरा, पट्वितरा. One from an उगित् affix may stay long, be short, or be as in the masculine: श्रेयसीतरा,
 * श्रेयसितरा, श्रेयस्तरा. ऊ, and ई in a word of one syllable, may be shortened: ब्रह्मबन्धुतरा, स्त्रितरा. Null: none of the three speaks of it (आमलकी, लक्ष्मी).
 */
internal fun beforeGha(stem: List<Varna>): List<Pair<List<Varna>, String>>? {
    fun short(to: Svara) = stem.dropLast(1) + to
    val ugit = listOf("यसी", "उषी", "ुषी", "वती", "मती", "न्ती").firstOrNull { stem.toDevanagari().endsWith(it) }
    return when {
        stem.lastOrNull() == Svara.UU -> listOf(short(Svara.U) to "6.3.44", stem to "6.3.44")
        stem.lastOrNull() != Svara.II -> null
        stem.count { it is Svara } == 1 -> if (stem.toDevanagari() == "श्री") null else listOf(short(Svara.I) to "6.3.44", stem to "6.3.44")
        ugit != null -> listOf(short(Svara.I) to "6.3.45", stem to "6.3.45", when (ugit) {
            "यसी" -> stem.dropLast(1)
            "उषी", "ुषी" -> stem.dropLast(3) + "वत्".toVarnas() // 8.2.72
            "न्ती" -> stem.dropLast(3) + Vyanjana.TA
            else -> stem.dropLast(1)
        } to "6.3.35")
        inMasculine(stem) == stem -> null
        else -> listOf(short(Svara.I) to "6.3.43")
    }
}

/** What a feminine stem in टाप्, ङीप् or ङीष् was before the affix came: दर्शनीय, पटु (4.1.44), and श्येत, एत (4.1.39). */
internal fun inMasculine(stem: List<Varna>): List<Varna> = when {
    stem.toDevanagari() in onlyFeminine -> stem
    stem.toDevanagari() in colours -> colours.getValue(stem.toDevanagari()).toVarnas()
    // पाचिका, मद्रिका: the इ is there only for the टाप् (7.3.44).
    stem.takeLast(3) == listOf(Svara.I, Vyanjana.KA, Svara.AA) -> stem.dropLast(3) + Svara.A + Vyanjana.KA + Svara.A
    stem.lastOrNull() == Svara.AA -> stem.dropLast(1) + Svara.A
    stem.lastOrNull() == Svara.II && stem.getOrNull(stem.size - 2) == Vyanjana.VA && stem.getOrNull(stem.size - 3) is Vyanjana -> stem.dropLast(2) + Svara.U
    stem.lastOrNull() == Svara.II -> stem.dropLast(1) + Svara.A
    else -> stem
}

/**
 * 6.3.37–6.3.41: the feminines that stay as they are before the affixes of 6.3.35 and क्यङ्, with the sūtra that says so: मद्रिकाकल्पा (क् before the last vowel), दत्तापाशा and
 * पञ्चमीपाशा (a name, an ordinal), माथुरीपाशा (a taddhita with वृद्धि), दीर्घकेशीपाशा (ई after a part of the body), कठीपाशा (a class). That a word is a name, a class or
 * made by such a taddhita is stated.
 */
internal fun staysFeminine(stem: DerivationTerm, state: DerivationState): String? {
    val long = stem.varnas.lastOrNull() == Svara.II
    return when {
        stem.varnas.takeLast(3) == listOf(Svara.I, Vyanjana.KA, Svara.AA) -> "6.3.37"
        state.says(DerivationalEnvironment.SAMJNA) || stem.surface in ordinals -> "6.3.38"
        state.says(DerivationalEnvironment.VRDDHI_NIMITTA_TADDHITA) -> "6.3.39"
        long && bodyParts.any { stem.varnas.size > it.size && stem.varnas.takeLast(it.size) == it } -> "6.3.40"
        long && state.says(DerivationalEnvironment.JATI) -> "6.3.41"
        else -> null
    }
}

private val ordinals = setOf("द्वितीया", "तृतीया", "चतुर्थी", "पञ्चमी", "षष्ठी", "सप्तमी", "अष्टमी", "नवमी", "दशमी", "एकादशी", "द्वादशी", "त्रयोदशी", "चतुर्दशी")

private val bodyParts = listOf("केशी", "मुखी", "नखी", "उदरी", "नासिकी", "कण्ठी", "अङ्गी", "गात्री").map { it.toVarnas() }

/** Words in ई that name nothing masculine: लक्ष्मीतरा, तन्त्रीतरा, स्त्रीतरा (6.3.44). */
private val onlyFeminine = setOf("लक्ष्मी", "तन्त्री", "स्त्री", "श्री", "आमलकी", "कुवली")

private val colours = mapOf("एनी" to "एत", "श्येनी" to "श्येत", "हरिणी" to "हरित", "रोहिणी" to "रोहित", "लोहिनी" to "लोहित")
