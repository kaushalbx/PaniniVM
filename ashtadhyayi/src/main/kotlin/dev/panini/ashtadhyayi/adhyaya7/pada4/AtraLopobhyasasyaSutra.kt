package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.4.58 अत्र लोपोऽभ्यासस्य: where 7.4.54–7.4.57 apply the abhyāsa is dropped: मित्सति, ईप्सति, धिप्सति, मोक्षते. */
object AtraLopobhyasasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.58", text = "अत्र लोपोऽभ्यासस्य",
    hindiExplanation = "7.4.54 से 7.4.57 तक के विषय में अभ्यास का लोप होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 4, optional = false, kramaValue = 740058,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun drop(state: DerivationState) = state.removeTerm("abhyasa", sutra)

    /** 7.4.54 to 7.4.57 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.4.58 acts through 7.4.54 to 7.4.57.")
}
