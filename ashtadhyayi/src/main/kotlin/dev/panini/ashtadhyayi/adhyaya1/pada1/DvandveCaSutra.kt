package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.31 द्वन्द्वे च: nor in a dvandva: पूर्वापराणाम्, कतरकतमानाम्. */
object DvandveCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.31", text = "द्वन्द्वे च",
    hindiExplanation = "द्वन्द्व में भी नहीं।",
    type = SutraType.NISHEDHA, chapter = 1, pada = 1, optional = false, kramaValue = 110031,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun bars(context: DerivationState) = context.effectiveContext.samasaType == SamasaType.DVANDVA

    /** 1.1.27 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.1.31 acts through 1.1.27.")
}
