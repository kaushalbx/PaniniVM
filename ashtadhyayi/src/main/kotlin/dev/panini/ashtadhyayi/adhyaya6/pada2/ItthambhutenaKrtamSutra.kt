package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.149 इत्थंभूतेन कृतमिति च: सु॒प्त॒प्र॒ल॒पि॒तम्, प्र॒म॒त्त॒गी॒तम् (Kāśikā).
 */
object ItthambhutenaKrtamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.149",
    text = "इत्थंभूतेन कृतमिति च",
    hindiExplanation = "ऐसी दशा वाले ने किया, इस अर्थ में क्तान्त उत्तरपद अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620149,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && SamasaSense.KTANTA in s.senses && SamasaSense.ITTHAMBHUTA in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.149: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
