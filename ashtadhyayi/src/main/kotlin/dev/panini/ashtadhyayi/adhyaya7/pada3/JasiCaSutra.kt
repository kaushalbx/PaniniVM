package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.Linga
import dev.panini.core.SupAffix
import dev.panini.derivation.hasCurrentAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Varnamala
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.Varna
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.3.109: jasi ca.
 * The final vowel of a 'ghi' designated stem gets guṇa substitution when followed by the plural affix 'jas'.
 */
object JasiCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.109",
    text = "जसि च",
    hindiExplanation = "जस परे होने पर घि संज्ञक अङ्ग के अन्त्य स्वर को गुण होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730109,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    nimittaScope = NimittaScope.EXTERNAL,
    dependencies = setOf("6.4.1", "1.4.7")
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if ("6.4.1" !in context.activeAdhikaras) return false
        // Neuter जस् first receives शि by 7.1.20, so this जस्-conditioned
        // guṇa does not operate in that derivation.
        if (context.effectiveContext.rupa.linga == Linga.NAPUMSAKA) return false
        if (context.terms.size < 2) return false

        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()

        // 1. ह्रस्वस्य (7.3.108): any stem in a short vowel, घि or not, so पतयः too. सखि and क्रोष्टु have 7.1.92 and 7.1.95.
        if (stem.upadesha in setOf("सखि", "क्रोष्टु")) return false

        if (stem.varnas.lastOrNull() !in setOf(Svara.I, Svara.U)) return false

        // 2. Affix must be 'jas' (upadesha) and not already substituted by shi
        return affix.hasCurrentAffix(SupAffix.JAS) && affix.varnas in setOf(
            listOf<Varna>(Vyanjana.JA, Svara.A, Vyanjana.SA),
            listOf<Varna>(Svara.A, Vyanjana.SA),
            listOf<Varna>(Vyanjana.SA, Svara.A),
        )
    }

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms[context.terms.size - 2]
        val source = stem.varnas.last() as Svara
        val replacement = requireNotNull(Varnamala.getGuna(source))

        return DerivationChange(
            state = context.replaceTermVarna(stem.id, stem.varnas.lastIndex, replacement, sutra)
                .copy(stage = DerivationStage.ANGAKARYA),
            explanation = "7.3.109: Applied guna (${replacement.toDevanagari()}) to 'ghi' stem before 'jas'."
        )
    }
}
