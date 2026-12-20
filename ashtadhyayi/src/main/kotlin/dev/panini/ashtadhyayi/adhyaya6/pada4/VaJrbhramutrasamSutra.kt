package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.124 वा जॄभ्रमुत्रसाम्: जॄ, भ्रम् and त्रस् do so optionally: जेरतुः or जजरतुः, भ्रेमतुः or बभ्रमतुः, त्रेसतुः or तत्रसतुः (Kāśikā).
 */
object VaJrbhramutrasamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.124",
    text = "वा जॄभ्रमुत्रसाम्",
    hindiExplanation = "जॄ, भ्रम् और त्रस् को विकल्प से एत्व और अभ्यासलोप होता है: जेरतुः, जजरतुः।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 4,
    optional = true,
    kramaValue = 640124,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override val appliesByDefault = false

    private val roots = setOf("जॄष्", "जॄ", "भ्रमुँ", "त्रसीँ")

    private fun root(context: DerivationState) = context.etvaRoot()
        ?.takeIf { sutra !in context.appliedSutras && it.listedRoot()?.upadesha in roots }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.withEtva(requireNotNull(root(context)), sutra), "6.4.124 gives the root ए and drops the abhyāsa.")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.4.124 declined: the abhyāsa stays.", applied = false))
}
