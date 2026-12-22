package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.TermKind
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.isPadaFinalVarna
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.3.23: mo'nusvāraḥ.
 * Word-final 'm' becomes Anusvāra when followed by a consonant (hal).
 */
object MonusvarahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.23",
    text = "मोऽनुस्वारः",
    hindiExplanation = "पदान्त मकार के स्थान पर अनुस्वार होता है यदि बाद में कोई व्यञ्जन हो।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830023,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.terms.size < 2) return false
        return context.terms.any { eligible(context, it) }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val left = context.terms.first { eligible(context, it) }
        val replacement = listOf(Ayogavaha.ANUSVARA)

        return DerivationChange(
            state = context.replaceTermVarna(left.id, left.varnas.lastIndex, replacement, sutra),
            explanation = "8.3.23: Final 'm' became Anusvāra before consonant."
        )
    }

    private fun eligible(context: DerivationState, left: DerivationTerm): Boolean {
        if (!context.isPadaFinalVarna(left, left.varnas.lastIndex) || left.varnas.lastOrNull() != Vyanjana.MA) return false
        val index = context.terms.indexOfFirst { it.id == left.id }
        val right = context.terms.drop(index + 1).firstOrNull { it.varnas.isNotEmpty() } ?: return false
        // The upasarga that has joined its root (प्राम् of अम्) is no pada of its own before the kṛt affix: प्राम्य.
        if (left.id == "upasarga_1" && right.kind == TermKind.PRATYAYA) return false
        return !context.isBlockedAtBoundary(sutra, left.id, right.id) &&
            Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.HAL, right.varnas.first())
    }
}
