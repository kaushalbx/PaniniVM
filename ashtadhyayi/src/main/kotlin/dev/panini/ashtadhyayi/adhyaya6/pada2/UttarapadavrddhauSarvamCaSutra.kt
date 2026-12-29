package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.105 उत्तरपदवृद्धौ सर्वं च: स॒र्वपा॑ञ्चालकः, पू॒र्वपा॑ञ्चालकः; but स॒र्व॒भा॒सः (Kāśikā).
 */
object UttarapadavrddhauSarvamCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.105",
    text = "उत्तरपदवृद्धौ सर्वं च",
    hindiExplanation = "उत्तरपदवृद्धि वाले पद से पहले सर्व और दिशावाची शब्द अन्तोदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620105,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && (s.first == "सर्व" || s.first in SamasaSvara.dikshabdas) && SamasaSense.UTTARAPADA_VRDDHI in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.purvanta, sutra), "6.2.105: the first member is accented at its end (${s.first} + ${s.second}).")
    }
}
