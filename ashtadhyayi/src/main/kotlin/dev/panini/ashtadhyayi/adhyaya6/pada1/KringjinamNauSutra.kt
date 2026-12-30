package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.48 क्रीङ्जीनां णौ: क्री, इङ् and जि have आ for their एच् before णि: क्रापयति, अध्यापयति, जापयति. */
object KringjinamNauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.48", text = "क्रीङ्जीनां णौ",
    hindiExplanation = "क्री, इङ् और जि के एच् को णि परे आ होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610048,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.2.115", "7.3.36"),
), DerivationSutra {
    private fun root(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (root, nic) -> nic.matchesAffix(SanadiAffix.NIC) && !nic.itProcessingPending && root.kind == TermKind.DHATU && root.id != "abhyasa" &&
        root.sourceDhatuId in setOf("09.0001", "02.0041", "01.0642", "01.1096") && root.varnas.lastOrNull() in setOf(Svara.I, Svara.II) }?.first

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(root(context)).let { context.replaceTermVarna(it.id, it.varnas.lastIndex, listOf(Svara.AA), sutra) }, "6.1.48 gives the root a final आ before णि.")
}
