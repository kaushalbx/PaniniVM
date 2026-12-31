package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.Lakara
import dev.panini.ashtadhyayi.says
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.derivation.WholeAffixDesignationPolicy
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.4.106: hi is elided after suffix-final u not preceded by a consonant cluster. In the Veda only by choice (vārttika छन्दसि वेति वक्तव्यम्): आतनुहि यातुधानान्. */
object UtashCaPratyayadAsamyogapurvatSutra : Sutra<DerivationState, DerivationChange>(
    "6.4.106",
    "उतश्च प्रत्ययादसंयोगपूर्वात्",
    "असंयोगपूर्व उकारान्त प्रत्यय के परे हि का लुक् होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640106,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.effectiveContext.rupa.lakara != Lakara.LOT || context.terms.lastOrNull()?.varnas != imperativeHiVarnas) return false
        if (!context.hiAngaSettled() || context.appliedSutras.any { it == "6.4.102" || it == "6.4.103" }) return false
        val preceding = context.terms.dropLast(1).filter { it.varnas.isNotEmpty() }
        val suffix = preceding.lastOrNull() ?: return false
        if (suffix.kind != TermKind.PRATYAYA || suffix.varnas.lastOrNull() != Svara.U) return false
        val varnas = preceding.flatMap { it.varnas }.dropLast(1)
        return !(varnas.lastOrNull() is Vyanjana && varnas.getOrNull(varnas.lastIndex - 1) is Vyanjana)
    }
    override val hasAlternatives = true

    override fun applyAll(state: DerivationState) = listOfNotNull(apply(state),
        DerivationChange(state.blockSutra(sutra, sutra), "6.4.106 leaves hi in the Veda.").takeIf { state.says(DerivationalEnvironment.CHANDAS) })

    override fun apply(context: DerivationState) = DerivationChange(
        context.replaceWholeAffix(context.terms.last().id, "", sutra, WholeAffixDesignationPolicy.Consume),
        "6.4.106 elides hi after non-cluster-preceded suffix-final u.",
    )
}
