package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.171 वा जाते: मा॒स॒जा॒तः, मास॑जातः; सु॒ख॒जा॒तः, सु॒खजा॑तः (Kāśikā).
 */
object VaJateSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.171",
    text = "वा जाते",
    hindiExplanation = "जाति, काल और सुख आदि से परे जात विकल्प से अन्तोदात्त होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 2,
    optional = true,
    kramaValue = 620171,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.second == "जात" && (SamasaSense.JATI in s.senses || SamasaSense.KALA in s.senses || dev.panini.ganapatha.GanaPatha.isEligibleMember(186, s.first, emptySet()))

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.171: the compound is accented at its end (${s.first} + ${s.second}).")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.2.171 is optional.", applied = false))
}
