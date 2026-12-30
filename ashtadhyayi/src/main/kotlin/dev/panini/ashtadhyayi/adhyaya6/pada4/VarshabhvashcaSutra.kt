package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya7.pada1.stemBeforeSup
import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.84 वर्षाभ्वश्च: वर्षाभ्वौ, वर्षाभ्वः; पुनर्भ्वौ and काराभ्वौ by vārttikas. */
object VarshabhvashcaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.84", text = "वर्षाभ्वश्च",
    hindiExplanation = "वर्षाभू, पुनर्भू, काराभू को अजादि सुप् परे यण् होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640084,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.77", "6.1.77", "6.1.101", "6.1.102"),
), DerivationSutra {
    private val stems = setOf("वर्षाभू", "पुनर्भू", "काराभू", "दृन्भू")

    private fun site(context: DerivationState) = context.stemBeforeSup()?.takeIf { (stem, sup) -> stem.upadesha in stems && stem.varnas.last() == Svara.UU && sup.varnas.firstOrNull() is Svara &&
        !sup.itProcessingPending && sup.sourceSupAffix !in setOf(SupAffix.AM, SupAffix.SAS).takeIf { stem.upadesha == "पुनर्भू" }.orEmpty() }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && "6.4.77" !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(site(context)).first.let { context.replaceTermVarna(it.id, it.varnas.lastIndex, listOf(Vyanjana.VA), sutra) }, "6.4.84 puts व् for the ऊ before a vowel of सुप्.")
}
