package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.88 मालादीनां च: माला॑प्रस्थः, शाला॑प्रस्थः (Kāśikā).
 */
object MaladinamCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.88",
    text = "मालादीनां च",
    hindiExplanation = "प्रस्थ से पहले माला आदि आद्युदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620088,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "प्रस्थ" && s.first in setOf("माला", "शाला", "शोणा", "द्राक्षा", "क्षौमा", "क्षामा", "काञ्ची", "एक", "काम")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.2.88: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
