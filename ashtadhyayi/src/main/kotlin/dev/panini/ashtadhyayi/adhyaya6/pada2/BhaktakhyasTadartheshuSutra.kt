package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.71 भक्ताख्यास्तदर्थेषु: भिक्षा॑कंसः, भाजी॑कंसः (Kāśikā). The sense is the speaker's to state.
 */
object BhaktakhyasTadartheshuSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.71",
    text = "भक्ताख्यास्तदर्थेषु",
    hindiExplanation = "भोजन का नाम, उसके लिए बनी वस्तु से पहले, आदि में उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620071,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && (SamasaSense.BHAKTA_TADARTHA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(0, sutra), "6.2.71: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
