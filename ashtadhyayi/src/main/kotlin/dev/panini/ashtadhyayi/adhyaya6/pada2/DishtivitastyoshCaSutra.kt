package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.31 दिष्टिवितस्त्योश्च: पञ्च॑दिष्टिः, प॒ञ्च॒दि॒ष्टिः (Kāśikā).
 */
object DishtivitastyoshCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.31",
    text = "दिष्टिवितस्त्योश्च",
    hindiExplanation = "द्विगु में दिष्टि और वितस्ति से पहले का पद विकल्प से अपना स्वर रखता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 2,
    optional = true,
    kramaValue = 620031,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.dvigu && s.second in setOf("दिष्टि", "वितस्ति")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.31: the first member keeps its accent (${s.first} + ${s.second}).")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.2.31 is optional.", applied = false))
}
