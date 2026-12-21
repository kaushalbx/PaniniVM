package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.62 ग्रामः शिल्पिनि: ग्राम॑नापितः, ग्रा॒म॒ना॒पि॒तः; but ग्रा॒म॒र॒थ्या (Kāśikā). The sense is the speaker's to state.
 */
object GramahShilpiniSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.62",
    text = "ग्रामः शिल्पिनि",
    hindiExplanation = "कारीगर के नाम से पहले ग्राम विकल्प से अपना स्वर रखता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 2,
    optional = true,
    kramaValue = 620062,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.first == "ग्राम" && (SamasaSense.SHILPI in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.62: the first member keeps its accent (${s.first} + ${s.second}).")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.2.62 is optional.", applied = false))
}
