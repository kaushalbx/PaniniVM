package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 2.4.50 विभाषा लुङ्लृङोः: before लुङ् and लृङ् इङ् is optionally गाङ्, after which the affix is ṅit (1.2.1), so 6.4.66 gives ई:
 * अध्यगीष्ट or अध्यैष्ट, अध्यगीष्यत or अध्यैष्यत (Kāśikā).
 */
object VibhashaLunglrngohSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.50",
    text = "विभाषा लुङ्लृङोः",
    hindiExplanation = "लुङ् और लृङ् परे रहते इङ् को विकल्प से गाङ् आदेश होता है: अध्यगीष्ट, अध्यैष्ट।",
    type = SutraType.VIBHASHA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240050,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    /** The mark on an इङ् that stays, so that the आट् of 6.4.72 can wait for this choice. */
    private const val DECLINED = "2.4.50:na"

    override val hasAlternatives = true

    private fun root(context: DerivationState) = context.rootForAdesha("02.0041")?.takeIf {
        DECLINED !in it.establishedBySutras && it.varnas == listOf(Svara.I) && context.effectiveContext.requestedSanadi.isEmpty() &&
            context.effectiveContext.rupa.lakara in setOf(Lakara.LUNG, Lakara.LRNG) &&
            !dev.panini.ashtadhyayi.adhyaya6.pada4.CinvadSutra.withholdsAdesha(context)
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = applyAll(context).first()

    private fun gang(context: DerivationState) = DerivationChange(
        context.replaceRootWithForm(requireNotNull(root(context)), "गा", ItStatus.ANIT, sutra), "2.4.50 replaces इङ् with गाङ्.")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        requireNotNull(root(state)).let { root ->
            listOf(DerivationChange(state.replaceTerm(root.id, root.copy(establishedBySutras = root.establishedBySutras + DECLINED)),
                "2.4.50 is optional: इङ् stays."), gang(state))
        }
}
