package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.shiksha.Svara

/**
 * Sūtra 3.1.36 इजादेश्च गुरुमतोऽनृच्छः.
 * Prescribes ām periphrastic affix in Liṭ for ijc-vowel initial heavy-syllable roots.
 */
object IjashChaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.36", text = "इजादेश्च गुरुमतोऽनृच्छः",
    hindiExplanation = "इच् (इ, उ, ऋ, ऌ, ए, ओ, ऐ, औ) से प्रारम्भ होने वाली गुरुमान धातुओं से लिट् लकार में 'आम्' प्रत्यय होता है।",
    type = SutraType.NITYA, chapter = 3, pada = 1, optional = false, kramaValue = 310036,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        context.effectiveContext.rupa.lakara == Lakara.LIT &&
            context.terms.any { it.kind == TermKind.DHATU && it.id != "abhyasa" && takesIjadiAm(it) } &&
            context.allEffectiveTerms.none { it.upadesha == "आम्" }

    override fun apply(context: DerivationState): DerivationChange {
        val am = DerivationTerm("am", "आम्", TermKind.PRATYAYA, upadesha = "आम्")
        return DerivationChange(
            state = context.insertBeforeTingOrLingAugment(am),
            explanation = "3.1.36 prescribes आम् affix for ijc-initial roots in Liṭ.",
        )
    }
}

private val longVowels = setOf(Svara.AA, Svara.II, Svara.UU, Svara.RR, Svara.LL, Svara.E, Svara.AI, Svara.O, Svara.AU)

/**
 * 3.1.36: the root, as listed in the Dhātupāṭha, begins with an इच् vowel (any vowel but अ, आ), has a guru syllable
 * (1.4.11 संयोगे गुरु, 1.4.12 दीर्घं च) and is not ऋच्छ्: एध्, ईक्ष्, ऊह्. उख् and इष् are laghu and reduplicate.
 */
fun takesIjadiAm(root: DerivationTerm): Boolean {
    // ऊर्णोतेश्च प्रतिषेधो वक्तव्यः (vārttika on 3.1.36): ऊर्णुनाव.
    if (root.sourceDhatuId == "02.0034") return false
    val source = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.sourceVarnas } ?: root.varnas
    val first = source.firstOrNull() as? Svara ?: return false
    if (first == Svara.A || first == Svara.AA) return false
    if (source == listOf(Svara.R, dev.panini.shiksha.Vyanjana.CA, dev.panini.shiksha.Vyanjana.CHA)) return false
    return source.indices.any { i ->
        val vowel = source[i] as? Svara ?: return@any false
        vowel in longVowels || (source.getOrNull(i + 1).let { it != null && it !is Svara } &&
            source.getOrNull(i + 2).let { it != null && it !is Svara })
    }
}
