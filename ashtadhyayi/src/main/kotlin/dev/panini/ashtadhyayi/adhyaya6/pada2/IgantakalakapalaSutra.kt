package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.29 इगन्तकालकपालभगालशरावेषु द्विगौ: पञ्चा॑रत्निः, पञ्च॑मास्यः, पञ्च॑कपालः (Kāśikā). The sense is the speaker's to state.
 */
object IgantakalakapalaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.29",
    text = "इगन्तकालकपालभगालशरावेषु द्विगौ",
    hindiExplanation = "द्विगु में इक् पर समाप्त, कालवाची, और कपाल, भगाल, शराव से पहले की संख्या अपना स्वर रखती है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620029,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.dvigu && s.first != "बहु" && s.second !in setOf("दिष्टि", "वितस्ति") && (s.second in setOf("कपाल", "भगाल", "शराव") || (SamasaSense.KALA in s.senses) || s.secondEndsInIk)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.29: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
