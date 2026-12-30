package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.2.52 अनिगन्तोऽञ्चतौ वप्रत्यये: a gati that does not end in an इक् keeps its accent before अञ्च् in an affix व्: प्राङ्, पराङ्; but प्र॒त्यङ्. */
object AnigantoAncatauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.52", text = "अनिगन्तोऽञ्चतौ वप्रत्यये",
    hindiExplanation = "इक् में अन्त न होने वाला गति व-प्रत्ययान्त अञ्च् से पहले अपना स्वर रखता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 2, optional = false, kramaValue = 620052,
    role = SutraRole.Vidhi, action = SutraAction.VIDHI, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean = s.tatpurusha && s.second == "अच्" && s.first in SamasaSvara.upasargas && !s.firstEndsInIk

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.52 accents ${s.first} + ${s.second}.")
    }
}
