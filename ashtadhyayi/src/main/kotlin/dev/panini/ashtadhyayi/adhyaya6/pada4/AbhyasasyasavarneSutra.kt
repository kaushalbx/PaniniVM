package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.shiksha.Samjna
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varnamala
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.4.78 अभ्यासस्यासवर्णे: the इ or उ that ends an abhyāsa takes इयङ् or उवङ् before a vowel that is not savarṇa with
 * it: इ + एष → इयेष, उ + ओख → उवोख. Before a savarṇa vowel 6.1.101 joins them instead (ईषतुः).
 */
object AbhyasasyasavarneSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.78", text = "अभ्यासस्यासवर्णे",
    hindiExplanation = "अभ्यास के इवर्ण और उवर्ण को असवर्ण अच् परे रहते इयङ् और उवङ् आदेश होते हैं।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640078,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
), DerivationSutra {
    private fun target(context: DerivationState): Int? {
        val index = context.terms.indexOfFirst { it.id == "abhyasa" }
        if (index < 0) return null
        // In आंससत् the abhyāsa is the second syllable, and its root has lost the first (6.1.2).
        if (context.terms.any { it.id == "ajadi" }) return null
        val abhyasa = context.terms[index]
        if (context.samjnas.none { it.targetId == abhyasa.id && it.samjna == Samjna.ABHYASA }) return null
        val last = abhyasa.varnas.lastOrNull() as? Svara ?: return null
        if (last !in setOf(Svara.I, Svara.II, Svara.U, Svara.UU)) return null
        val root = context.terms.getOrNull(index + 1)?.takeIf { it.kind == TermKind.DHATU } ?: return null
        val next = root.varnas.firstOrNull() as? Svara ?: return null
        return if (Varnamala.areSavarna(last, next)) null else index
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val abhyasa = context.terms[requireNotNull(target(context))]
        val last = abhyasa.varnas.last() as Svara
        val replacement = if (last == Svara.I || last == Svara.II) listOf(Svara.I, Vyanjana.YA) else listOf(Svara.U, Vyanjana.VA)
        return DerivationChange(context.replaceTermVarna(abhyasa.id, abhyasa.varnas.lastIndex, replacement, sutra),
            "6.4.78 gives the abhyāsa ${if (replacement[1] == Vyanjana.YA) "इयङ्" else "उवङ्"} before a non-savarṇa vowel.")
    }
}
