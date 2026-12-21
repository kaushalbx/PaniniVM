package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.68 पापं च शिल्पिनि: पाप॑नापितः, पा॒प॒ना॒पि॒तः (Kāśikā). The sense is the speaker's to state.
 */
object PapamCaShilpiniSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.68",
    text = "पापं च शिल्पिनि",
    hindiExplanation = "कारीगर के नाम से पहले पाप का आदि विकल्प से उदात्त होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 2,
    optional = true,
    kramaValue = 620068,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.karmadharaya && s.first == "पाप" && (SamasaSense.SHILPI in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(0, sutra), "6.2.68: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.2.68 is optional.", applied = false))
}
