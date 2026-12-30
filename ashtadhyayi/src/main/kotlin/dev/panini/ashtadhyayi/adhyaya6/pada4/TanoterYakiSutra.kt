package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.44 तनोतेर्यकि: तायते, तन्यते. */
object TanoterYakiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.44", text = "तनोतेर्यकि",
    hindiExplanation = "यक् परे तन् के न् को विकल्प से आ होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640044,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false

    /** The root and the affix right after it. */
    private fun site(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (root, affix) -> root.kind == TermKind.DHATU && root.id != "abhyasa" && !affix.itProcessingPending && root.sourceDhatuId == "08.0001" && root.varnas.size == 3 && affix.upadesha == "यक्" }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarnaRange(requireNotNull(site(context)).first.id, 1, 2, listOf(Svara.AA), emptyMap(), sutra), "6.4.44 puts आ for the न् of तन् before यक्.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.4.44 declined.", applied = false))
}
