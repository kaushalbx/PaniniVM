package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.145 सूपमानात् क्तः: सु॒कृ॒तम्, श॒श॒प्लु॒तम् (Kāśikā). The sense is the speaker's to state.
 */
object SupamanatKtahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.145",
    text = "सूपमानात् क्तः",
    hindiExplanation = "सु और उपमान के बाद क्तान्त अन्त में उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620145,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && (SamasaSense.KTANTA in s.senses) && (s.first == "सु" || s.purvapada == "UPAMANA")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.145: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
