package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.4.12 शॄदॄप्रां ह्रस्वो वा: शॄ, दॄ and पॄ may be short before लिट्, instead of the guṇa of 7.4.11: विशश्रतुः, विशशरतुः. */
object SrdrpramHrasvoVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.12", text = "शॄदॄप्रां ह्रस्वो वा",
    hindiExplanation = "शॄ, दॄ और पॄ को लिट् में विकल्प से ह्रस्व होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 4, optional = true, kramaValue = 740012,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** Before a kit ending; before णल् and थल् the strong grade stays. */
    fun takes(source: String?, ending: DerivationTerm) = source in setOf("शॄ", "शॄञ्", "दॄ", "पॄ") && ending.upadesha !in setOf("णल्", "थल्")

    fun shorten(context: DerivationState, root: DerivationTerm, index: Int) = DerivationChange(context.replaceTermVarna(root.id, index, listOf(Svara.R), sutra),
        "7.4.12 optionally shortens the ॠ of ${root.surface} in लिट्.")

    /** 7.4.11 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.4.12 acts through 7.4.11.")
}
