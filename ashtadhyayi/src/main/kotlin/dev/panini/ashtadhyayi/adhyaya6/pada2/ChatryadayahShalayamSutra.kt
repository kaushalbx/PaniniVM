package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.86 छात्र्यादयः शालायाम्: छात्रि॑शाला, ऐलि॑शाला (Kāśikā).
 */
object ChatryadayahShalayamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.86",
    text = "छात्र्यादयः शालायाम्",
    hindiExplanation = "शाला से पहले छात्रि आदि आद्युदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620086,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "शाला" && s.first in setOf("छात्रि", "ऐलि", "भाण्डि", "व्याडि", "आपिशलि", "आखण्डि", "आपारि", "गौमि")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.2.86: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
