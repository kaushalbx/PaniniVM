package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.core.SupAffix
import dev.panini.derivation.hasCurrentAffix
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.1.17: jasaḥ śī.
 * Replaces the nominative plural affix 'jas' with 'śī' after a pronoun (sarvanāma) ending in 'a'.
 * This is an Apavāda to the general rule 6.1.102 (prathamayoḥ pūrvasavarṇaḥ).
 */
object JasahShiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.17",
    text = "जसः शी",
    hindiExplanation = "अकारान्त सर्वनाम के बाद 'जस' के स्थान पर 'शी' आदेश होता है।",
    type = SutraType.APAVADA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710017,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
    nimittaScope = NimittaScope.EXTERNAL,
    dependencies = setOf("6.4.1", "1.1.27", "1.1.55")
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if ("6.4.1" !in context.activeAdhikaras) return false
        if (context.terms.size < 2) return false
        // In the Veda 7.1.50 is asked first, once the जस् is ready: पूर्वासः.
        if ((dev.panini.derivation.DerivationalEnvironment.CHANDAS in context.effectiveContext.environments) && !context.terms.last().hasShedMarkers()) return false

        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()

        val isTyadadi = stem.upadesha in setOf("त्यद्", "तद्", "यद्", "एतद्", "किम्", "इदम्")
        val isSarvanama = isTyadadi || context.samjnas.any { it.targetId == stem.id && it.samjna == Samjna.SARVANAMA }
        val endsInA = stem.varnas.lastOrNull() == Svara.A

        if (affix.varnas == listOf(Svara.II) || affix.upadesha == "शी" || "7.1.50" in context.appliedSutras || context.appliedSutras.any { it in dev.panini.ashtadhyayi.adhyaya1.pada1.sarvanamaBarredBeforeJas }) return false

        // Original jas provenance survives substitution, but does not permit
        // this rule to reselect the am already prescribed by 7.1.28.
        val isProcessedJas = affix.sourceSupAffix == SupAffix.JAS &&
            affix.varnas == listOf(Svara.A, Vyanjana.SA)
        return isSarvanama && endsInA && (affix.hasCurrentAffix(SupAffix.JAS) || isProcessedJas)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val affix = context.terms.last()
        return DerivationChange(
            state = context.replaceWholeAffix(affix.id, listOf(Vyanjana.SHA, Svara.II), sutra, dev.panini.derivation.WholeAffixDesignationPolicy.FreshUpadesha, upadesha = "शी"),
            explanation = "7.1.17: Substituted 'śī' for 'jas' after pronoun stem."
        )
    }
}
