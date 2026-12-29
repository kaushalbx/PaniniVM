package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.189 अनोरप्रधानकनीयसी: अ॒नु॒ज्ये॒ष्ठः, one after the eldest, अ॒नु॒क॒नी॒यान्; but अनु॑ज्येष्ठः, an eldest who comes after (Kāśikā).
 */
object AnorApradhanakaniyasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.189",
    text = "अनोरप्रधानकनीयसी",
    hindiExplanation = "अनु से परे अप्रधान पद और कनीयस् अन्तोदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620189,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.first == "अनु" && (SamasaSense.APRADHANA in s.senses || s.second == "कनीयस्")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.189: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
