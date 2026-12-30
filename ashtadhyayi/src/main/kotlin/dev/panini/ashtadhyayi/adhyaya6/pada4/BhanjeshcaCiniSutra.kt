package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.33 भञ्जेश्च चिणि: अभाजि, अभञ्जि. */
object BhanjeshcaCiniSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.33", text = "भञ्जेश्च चिणि",
    hindiExplanation = "चिण् परे भञ्ज् के न् का लोप विकल्प से होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640033,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false

    /** The root and the affix right after it. */
    private fun site(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (root, affix) -> root.kind == TermKind.DHATU && root.id != "abhyasa" && !affix.itProcessingPending && root.sourceDhatuId == "07.0016" && root.varnas.size == 4 && affix.upadesha == "चिण्" }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.deleteTermVarnas(requireNotNull(site(context)).first.id, 2, 1, sutra), "6.4.33 drops the न् of भञ्ज् before चिण्.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.4.33 declined.", applied = false))
}
