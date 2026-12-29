package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.131 वर्ग्यादयश्च: अ॒र्जु॒न॒वर्ग्यः॑, वा॒सु॒दे॒व॒पक्ष्यः॑; but प॒र॒म॒व॒र्ग्यः (Kāśikā).
 */
object VargyadayashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.131",
    text = "वर्ग्यादयश्च",
    hindiExplanation = "कर्मधारय से भिन्न तत्पुरुष में वर्ग्य आदि आद्युदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620131,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && !s.karmadharaya && s.second in setOf("वर्ग्य", "पूग्य", "गण्य", "पक्ष्य")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.131: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
