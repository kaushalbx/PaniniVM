package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.WholeAffixDesignationPolicy
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.4.105: the hi ending is elided after an a-final aṅga. */
object AtoHehSutra : Sutra<DerivationState, DerivationChange>(
    "6.4.105",
    "अतो हेः",
    "अकारान्त अङ्ग के परे हि का लुक् होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640105,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        context.effectiveContext.rupa.lakara == Lakara.LOT &&
            // 6.4.22 असिद्धवदत्राभात्: the ज of 6.4.36 is asiddha to 6.4.105, so जहि keeps हि.
            "6.4.36" !in context.appliedSutras && context.appliedSutras.none { it == "6.4.102" || it == "6.4.103" } && context.hiAngaSettled() &&
            context.terms.lastOrNull()?.varnas == imperativeHiVarnas &&
            context.terms.dropLast(1).lastOrNull { it.varnas.isNotEmpty() }?.varnas?.lastOrNull() == Svara.A

    override fun apply(context: DerivationState) = DerivationChange(
        context.replaceWholeAffix(context.terms.last().id, "", sutra, WholeAffixDesignationPolicy.Consume),
        "6.4.105 elides hi after an a-final aṅga.",
    )
}
