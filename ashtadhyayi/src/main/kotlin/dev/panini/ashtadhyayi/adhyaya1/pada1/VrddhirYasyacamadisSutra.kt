package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 1.1.73 वृद्धिर्यस्याचामादिस्तद् वृद्धम्: a word whose first vowel is आ, ऐ or औ is a वृद्ध: शाला, शालीयः.
 *
 * Vārttika: `VaNamadheyasyaVrddhasamjnaVartika`.
 */
object VrddhirYasyacamadisSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.73", text = "वृद्धिर्यस्याचामादिस्तद् वृद्धम्",
    hindiExplanation = "जिसके अचों में पहला वृद्धि हो वह वृद्ध होता है।",
    type = SutraType.SAMJNA, chapter = 1, pada = 1, optional = false, kramaValue = 110073,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun names(sounds: List<Varna>) = sounds.firstOrNull { it is Svara } in setOf(Svara.AA, Svara.AI, Svara.AU)

    /** 4.2.114 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.1.73 acts through 4.2.114.")
}
