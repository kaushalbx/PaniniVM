package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.38 वो विधूनने जुक्: when it means fanning (`VIDHUNANA`), वै (पै ओवै शोषणे) takes जुक् before णि: पक्षेणोपवाजयति; but आवापयति केशान्
 * (Kāśikā).
 */
object VoVidhunaneJukSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.38",
    text = "वो विधूनने जुक्",
    hindiExplanation = "पंखा झलने के अर्थ में णि परे रहते वै को जुक् आगम होता है: वाजयति।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730038,
    role = SutraRole.Apavada,
    action = SutraAction.AGAMA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) && !it.itProcessingPending }
        if (nic < 1 || DerivationalEnvironment.VIDHUNANA !in context.effectiveContext.environments) return null
        return context.terms[nic - 1].takeIf(::governs)
    }

    /** वै, still with its ऐ: the आ of 6.1.45 is put in here with the augment. */
    internal fun governs(term: DerivationTerm): Boolean = term.sourceDhatuId == "01.1070" && term.varnas.lastOrNull() == Svara.AI

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        val long = context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.AA), "6.1.45")
        return DerivationChange(long.addTerm(DerivationTerm(id = "${root.id}-juk", surface = "जुँक्", upadesha = "जुँक्", kind = TermKind.AGAMA,
            createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA, augmentTargetId = root.id)), "7.3.38 introduces जुक् after वै before णि.")
    }
}
