package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.30 नीचैरनुदात्तः: spoken low it is अनुदात्त. */
object NicairAnudattahSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.30", text = "नीचैरनुदात्तः",
    hindiExplanation = "नीचे भाग से उच्चरित अच् अनुदात्त होता है।",
    type = SutraType.SAMJNA, chapter = 1, pada = 2, optional = false, kramaValue = 120030,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    val names = AccentType.ANUDATTA
    /** The vowel has a [high] part, a [low] part. */
    fun holds(high: Boolean, low: Boolean) = low && !high

    /** 6.1.158, 8.4.66 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.30 acts through 6.1.158, 8.4.66.")
}
