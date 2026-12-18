package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.3.102 निसस्तपतावनासेवने: the स् of the upasarga निस् becomes ष् before the root तप्, unless repetition
 * (आसेवन) is meant. Kāśikā: निष्टपति सुवर्णम्; but निस्तपति (repeatedly). The ष् is taught for the स् itself, so
 * 8.2.66 रुत्व does not take it first; 8.4.41 then gives ट्. Repetition is a meaning the speaker states, never read
 * from the form.
 */
object NisasTapatavAnasevaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.102",
    text = "निसस्तपतावनासेवने",
    hindiExplanation = "तप् धातु परे होने पर निस् के सकार को षकार होता है, यदि बार-बार करने का अर्थ न हो, जैसे निष्टपति।",
    type = SutraType.APAVADA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830102,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
    blocks = setOf("8.2.66"),
), DerivationSutra {
    private fun DerivationTerm.isTapRoot() = sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } == "तपँ"

    private fun target(state: DerivationState): DerivationTerm? {
        if (DerivationalEnvironment.ASEVANA in state.context.environments) return null
        for (index in 0 until state.terms.lastIndex) {
            val prefix = state.terms[index]
            if (prefix.upadesha != "निस्" || prefix.varnas.lastOrNull() != Vyanjana.SA) continue
            if (state.samjnas.none { it.targetId == prefix.id && it.samjna == Samjna.UPASARGA }) continue
            if (state.terms[index + 1].isTapRoot()) return prefix
        }
        return null
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val prefix = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(prefix.id, prefix.varnas.lastIndex, listOf(Vyanjana.SSA), sutra),
            "8.3.102 replaces the स् of निस् with ष् before तप्.")
    }
}
