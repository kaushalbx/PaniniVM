package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.48 तृतीया कर्मणि: व॒ज्रह॑तः, दात्र॑लूना (Kāśikā). The sense is the speaker's to state.
 */
object TrtiyaKarmaniSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.48",
    text = "तृतीया कर्मणि",
    hindiExplanation = "कर्मवाची क्तान्त से पहले तृतीयान्त पद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620048,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.purvapada == "TRTIYA" && (SamasaSense.KTANTA in s.senses) && (SamasaSense.KARMANI in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.48: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
