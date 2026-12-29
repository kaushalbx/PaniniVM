package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.103 दिक्शब्दा ग्रामजनपदाख्यानचानराटेषु: पू॒र्वप॑ञ्चालाः, अ॒प॒रकृ॑ष्णमृत्तिका, पू॒र्वचा॑नराटम् (Kāśikā).
 */
object DikshabdaGramajanapadaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.103",
    text = "दिक्शब्दा ग्रामजनपदाख्यानचानराटेषु",
    hindiExplanation = "ग्राम, जनपद और आख्यान के नाम से तथा चानराट से पहले दिशावाची शब्द अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620103,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.first in SamasaSvara.dikshabdas && (SamasaSense.GRAMA_JANAPADA_AKHYANA in s.senses || s.second == "चानराट")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.purvanta, sutra), "6.2.103: the first member is accented at its end (${s.first} + ${s.second}).")
    }
}
