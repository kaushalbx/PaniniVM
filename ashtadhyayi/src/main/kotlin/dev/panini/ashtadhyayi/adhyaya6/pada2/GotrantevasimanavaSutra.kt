package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.69 गोत्रान्तेवासिमाणवब्राह्मणेषु क्षेपे: जङ्घा॑वात्स्यः, कुमा॑रीदाक्षाः (Kāśikā).
 */
object GotrantevasimanavaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.69",
    text = "गोत्रान्तेवासिमाणवब्राह्मणेषु क्षेपे",
    hindiExplanation = "निन्दा के अर्थ में गोत्र, अन्तेवासी, माणव और ब्राह्मण से पहले का पद आद्युदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620069,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && SamasaSense.KSHEPA in s.senses && (SamasaSense.GOTRA in s.senses || SamasaSense.ANTEVASIN in s.senses || s.second in setOf("माणव", "ब्राह्मण"))

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.2.69: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
