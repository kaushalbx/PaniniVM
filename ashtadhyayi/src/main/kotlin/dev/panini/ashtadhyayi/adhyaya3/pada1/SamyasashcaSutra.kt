package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.72 संयसश्च: संयस्यति, संयसति; with any other upasarga only आयस्यति. */
object SamyasashcaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.72", text = "संयसश्च",
    hindiExplanation = "सम्-पूर्वक यस् से विकल्प से श्यन् होता है।",
    type = SutraType.VIBHASHA, chapter = 3, pada = 1, optional = true, kramaValue = 310072,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("3.1.69"),
), DerivationSutra {
    override val appliesByDefault = false

    override fun matches(context: DerivationState) = context.effectiveContext.upasargas == listOf("सम्") && YasoAnupasargatSutra.beforeEnding(context)

    override fun apply(context: DerivationState) = DerivationChange(YasoAnupasargatSutra.withShap(context), "3.1.72 leaves the root its शप् after सम्.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "3.1.72 declined: श्यन् follows.", applied = false))
}
