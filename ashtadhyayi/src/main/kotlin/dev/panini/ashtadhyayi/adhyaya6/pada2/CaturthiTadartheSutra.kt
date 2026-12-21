package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.43 चतुर्थी तदर्थे: यूप॑दारु, कु॒ण्ड॒लहि॑रण्यम्; but कु॒बे॒र॒ब॒लिः (Kāśikā). The sense is the speaker's to state.
 */
object CaturthiTadartheSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.43",
    text = "चतुर्थी तदर्थे",
    hindiExplanation = "जिस वस्तु से वह बनता है उसके नाम से पहले चतुर्थ्यन्त पद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620043,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.purvapada == "CATURTHI" && (SamasaSense.PRAKRTI_VIKARA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.43: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
