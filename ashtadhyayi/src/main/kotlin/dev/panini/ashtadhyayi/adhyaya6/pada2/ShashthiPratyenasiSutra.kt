package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.60 षष्ठी प्रत्येनसि: राज॑प्रत्येनाः, रा॒ज॒प्र॒त्ये॒नाः (Kāśikā).
 */
object ShashthiPratyenasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.60",
    text = "षष्ठी प्रत्येनसि",
    hindiExplanation = "प्रत्येनस् से पहले षष्ठ्यन्त राजन् विकल्प से अपना स्वर रखता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 2,
    optional = true,
    kramaValue = 620060,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.type == dev.panini.core.SamasaType.TATPURUSA && s.first == "राजन्" && s.second == "प्रत्येनस्"

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.60: the first member keeps its accent (${s.first} + ${s.second}).")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.2.60 is optional.", applied = false))
}
