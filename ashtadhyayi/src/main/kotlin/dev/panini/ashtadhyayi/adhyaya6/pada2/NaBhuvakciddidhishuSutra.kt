package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.19 न भूवाक्चिद्दिधिषु: भू॒प॒तिः, वा॒क्प॒तिः, चि॒त्प॒तिः (Kāśikā). The sense is the speaker's to state.
 */
object NaBhuvakciddidhishuSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.19",
    text = "न भूवाक्चिद्दिधिषु",
    hindiExplanation = "भू, वाच्, चित् और दिधिषू पर वह नियम नहीं लगता, समास अन्त में उदात्त रहता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620019,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "पति" && (SamasaSense.AISHVARYA in s.senses) && s.first in setOf("भू", "वाच्", "चित्", "दिधिषू")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.19: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
