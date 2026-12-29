package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.85 घोषादिषु च: दाक्षि॑घोषः, दाक्षि॑ह्रदः, आश्र॑ममुनिः (Kāśikā).
 */
object GhoshadishuCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.85",
    text = "घोषादिषु च",
    hindiExplanation = "घोष आदि से पहले का पद आद्युदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620085,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second in setOf("घोष", "कट", "पल्वल", "ह्रद", "बदरी", "पिङ्गल", "पिशङ्ग", "शाल", "रक्षा", "शिल्पिन्", "अश्वत्थ", "तृण", "शाल्मली", "मुनि", "प्रेक्षा", "कूट") && !s.karmadharaya

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.2.85: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
