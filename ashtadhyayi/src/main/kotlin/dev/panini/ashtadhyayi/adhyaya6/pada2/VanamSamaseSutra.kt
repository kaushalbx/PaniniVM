package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.178 वनं समासे: प्र॒व॒णे, नि॒र्व॒णे (Kāśikā).
 */
object VanamSamaseSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.178",
    text = "वनं समासे",
    hindiExplanation = "उपसर्ग के बाद वन अन्त में उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620178,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.second in setOf("वन", "वण") && s.first in SamasaSvara.upasargas

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.178: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
