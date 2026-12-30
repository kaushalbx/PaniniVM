package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.74 न माङ्योगे: with माङ् the अट् of 6.4.71 and the आट् of 6.4.72 do not come: मा भवान् कार्षीत्, मा स्म करोत्, मा भवानीहिष्ट (Kāśikā). The speaker states
 * that माङ् goes with the verb.
 */
object NaMangyogeSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.74",
    text = "न माङ्योगे",
    hindiExplanation = "माङ् के योग में लुङ्, लङ् और लृङ् के अट् और आट् नहीं होते: मा भवान् कार्षीत्।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640074,
    role = SutraRole.Nishedha,
    action = SutraAction.VIDHI,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState) = context.saidWithMang() && sutra !in context.appliedSutras && "6.4.75" !in context.appliedSutras && pastLakaraEnvironment(context)

    override fun apply(context: DerivationState): DerivationChange {
        val root = context.terms.first { it.kind == TermKind.DHATU }
        return DerivationChange(context.replaceTerm(root.id, root.copy(establishedBySutras = root.establishedBySutras + sutra)), "6.4.74 bars अट् and आट् with माङ्.")
    }
}
