package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.47 अहीने द्वितीया: क॒ष्टश्रि॑तः, ग्राम॑गतः; but का॒न्ता॒रा॒ती॒तः (Kāśikā). The sense is the speaker's to state.
 */
object AhineDvitiyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.47",
    text = "अहीने द्वितीया",
    hindiExplanation = "क्तान्त से पहले द्वितीयान्त पद अपना स्वर रखता है, जब अलग होना न कहा जाए।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620047,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.purvapada == "DVITIYA" && (SamasaSense.KTANTA in s.senses) && !(SamasaSense.HINA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.47: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
