package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.4.134: allopo 'naḥ.
 * The vowel 'a' of an 'an'-ending stem is elided before weak (bha) vowel affixes.
 */
object AllopoAnahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.134",
    text = "अल्लोपोऽनः",
    hindiExplanation = "अनन्त अङ्ग के अकार का लोप होता है अच्-आदि भ-प्रत्यय परे होने पर।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640134,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DERIVATION,
    stage = dev.panini.sutra.SutraStage.ANGAKARYA,
    nimittaScope = NimittaScope.BOTH,
    dependencies = setOf("6.4.1", "1.4.18"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.terms.size < 2) return false
        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()

        // śi is sarvanāmasthāna, not a weak bha affix. In particular, a
        // śas -> śi substitution retains that grammatical identity even
        // though the term id still records its original sup slot.
        if (affix.upadesha == "शि") return false

        if (stem.varnas.takeLast(2) != an) return false

        // 6.4.137: na saṃyogād vamantāt - Elision of 'a' is blocked after conjuncts ending in v/m (ātmanā, brahmaṇā, karmaṇā)
        if (afterClusterInVaOrMa(stem)) return false

        // 2. Affix must start with a vowel (ac-adi bha affix)
        val isVowelAffix = affix.varnas.firstOrNull() is Svara
        val isBhaVowelAffix = isVowelAffix && affix.id in setOf(
            "sup-ta", "sup-nge", "sup-ngasi", "sup-ngas", "sup-os-6", "sup-os-7", "sup-am-6", "sup-sas" // ङि: 6.4.136
        )
        // The ई of ङीप् makes the stem भ too (1.4.18): राज्ञी.
        if (affix.upadesha in setOf("ङीप्", "ङीष्", "ङीन्") && affix.varnas == listOf(Svara.II)) return true
        // आह्निक: 6.4.145 keeps the ṭi of अहन् before a taddhita, and its अ goes by this sūtra.
        return isBhaVowelAffix || isVowelAffix && context.isBlockedAtBoundary("6.4.144", stem.id, affix.id) && stem.upadesha == "अहन्"
    }

    /** 6.4.137 न संयोगाद्वमन्तात्: आत्मना, यज्वना. */
    internal fun afterClusterInVaOrMa(stem: dev.panini.derivation.DerivationTerm) = stem.varnas.takeLast(4).let { it.size == 4 && it[0] is Vyanjana && it[1] in setOf(Vyanjana.VA, Vyanjana.MA) } ||
        stem.varnas.takeLast(3) == listOf(Vyanjana.VA, Svara.A, Vyanjana.NA)

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms[context.terms.size - 2]

        return DerivationChange(
            state = context.deleteTermVarnas(stem.id, stem.varnas.lastIndex - 1, 1, sutra)
                .copy(stage = DerivationStage.PADA_FORMED),
            explanation = "6.4.134: Elided the vowel 'a' of an-stem before weak vowel affix."
        )
    }

    private val an: List<Varna> = listOf(Svara.A, Vyanjana.NA)
}
