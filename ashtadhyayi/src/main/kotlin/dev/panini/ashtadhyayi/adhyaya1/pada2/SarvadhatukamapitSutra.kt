package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.4 सार्वधातुकमपित्: कुरुतः, कुर्वन्ति, चिनुतः; but करोति, करोषि. */
object SarvadhatukamapitSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.4", text = "सार्वधातुकमपित्",
    hindiExplanation = "पित् से भिन्न सार्वधातुक ङित् के समान होता है।",
    type = SutraType.ATIDESHA, chapter = 1, pada = 2, optional = false, kramaValue = 120004,
    role = SutraRole.Vidhi, action = SutraAction.ATIDESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun makesNgit(affix: DerivationTerm, sarvadhatuka: Boolean) = sarvadhatuka && !affix.hasEffectiveMarker(ItMarker.P)

    /** the rules that ask for a kit or ṅit affix asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.4 acts through the rules that ask for a kit or ṅit affix.")
}
