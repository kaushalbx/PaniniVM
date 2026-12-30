package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.57 अचः परस्मिन् पूर्वविधौ: what came for a vowel by reason of what follows counts as that vowel for a rule on what precedes: कथयति, not काथयति; अवधीत्. */
object AcahParasminPurvavidhauSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.57", text = "अचः परस्मिन् पूर्वविधौ",
    hindiExplanation = "पर के कारण हुआ अच् का आदेश पूर्व के कार्य में स्थानिवत् होता है।",
    type = SutraType.ATIDESHA, chapter = 1, pada = 1, optional = false, kramaValue = 110057,
    role = SutraRole.Atidesha, action = SutraAction.ATIDESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The अ that 6.4.48 dropped, or the णि that 6.4.51 dropped, still stands between for a rule on what is before it. */
    fun standsBetween(context: DerivationState, lopa: String) = lopa in context.appliedSutras

    /** 7.2.116, 7.3.86, 7.3.52 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.1.57 acts through 7.2.116, 7.3.86, 7.3.52.")
}
