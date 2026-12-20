package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.125 फणां च सप्तानाम्: so do the seven from फण् on: फण्, राज्, भ्राज्, भ्राश्, भ्लाश्, स्यम्, स्वन्: फेणतुः or पफणतुः, रेजतुः or
 * रराजतुः; not the eighth, ध्वन् (Kāśikā).
 */
object PhanamCaSaptanamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.125",
    text = "फणां च सप्तानाम्",
    hindiExplanation = "फण् आदि सात धातुओं को विकल्प से एत्व और अभ्यासलोप होता है: फेणतुः, पफणतुः।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 4,
    optional = true,
    kramaValue = 640125,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override val appliesByDefault = false

    private val roots = setOf("फणँ", "राजृँ", "टुभ्राजृँ", "टुभ्राशृँ", "टुभ्लाशृँ", "स्यमुँ", "स्वनँ")

    private fun root(context: DerivationState) = context.etvaRoot()
        ?.takeIf { sutra !in context.appliedSutras && it.listedRoot()?.upadesha in roots }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.withEtva(requireNotNull(root(context)), sutra), "6.4.125 gives the root ए and drops the abhyāsa.")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.4.125 declined: the abhyāsa stays.", applied = false))
}
