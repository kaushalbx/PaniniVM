package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.78 गोतन्तियवं पाले: गोपा॑लः, यव॑पालः; but व॒त्स॒पा॒लः (Kāśikā).
 */
object GotantiyavamPaleSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.78",
    text = "गोतन्तियवं पाले",
    hindiExplanation = "पाल से पहले गो, तन्ति और यव आदि में उदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620078,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "पाल" && s.first in setOf("गो", "तन्ति", "यव")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(0, sutra), "6.2.78: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
