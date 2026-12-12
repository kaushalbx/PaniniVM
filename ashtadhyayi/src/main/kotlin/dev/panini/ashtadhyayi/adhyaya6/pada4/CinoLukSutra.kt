package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.sutra.*

/** 6.4.104 चिणो लुक्: the affix after चिण् is deleted by luk: अकारि. */
object CinoLukSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.104", text = "चिणो लुक्",
    hindiExplanation = "चिण् से परे प्रत्यय का लुक् होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640104,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private fun target(context: DerivationState): DerivationTerm? {
        val cin = context.terms.indexOfFirst { it.upadesha == "चिण्" }
        // The आगम, vṛddhi and guṇa read the ending's lakāra and चिण् first, so luk waits until चिण् is इ.
        if (cin < 0 || context.terms[cin].itProcessingPending || context.terms[cin].itDesignations.isNotEmpty()) return null
        return context.terms.getOrNull(cin + 1)?.takeIf { it.sourceTingAffix != null && context.effectiveContext.rupa.lakara == Lakara.LUNG }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange =
        DerivationChange(context.removeTerm(requireNotNull(target(context)).id, sutra),
            "6.4.104 deletes the ending after चिण् by luk.")
}
