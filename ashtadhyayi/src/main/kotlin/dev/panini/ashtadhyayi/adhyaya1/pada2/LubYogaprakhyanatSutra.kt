package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.54 लुब्योगाप्रख्यानात्: nor the लुप्, for no one thinks of a relation in वरणाः. */
object LubYogaprakhyanatSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.54", text = "लुब्योगाप्रख्यानात्",
    hindiExplanation = "लुप् भी नहीं, क्योंकि सम्बन्ध प्रतीत नहीं होता।",
    type = SutraType.PARIBHASHA, chapter = 1, pada = 2, optional = false, kramaValue = 120054,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** A name may be taken as it stands, with no affix lost in it. */
    val underivedNames = true

    /** 1.2.51 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.54 acts through 1.2.51.")
}
