package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.29 उच्चैरुदात्तः: a vowel spoken high is उदात्त. */
object UccairUdattahSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.29", text = "उच्चैरुदात्तः",
    hindiExplanation = "ऊँचे भाग से उच्चरित अच् उदात्त होता है।",
    type = SutraType.SAMJNA, chapter = 1, pada = 2, optional = false, kramaValue = 120029,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    val names = AccentType.UDATTA
    /** The vowel has a [high] part, a [low] part. */
    fun holds(high: Boolean, low: Boolean) = high && !low

    /** 6.1.158, 8.4.66 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.29 acts through 6.1.158, 8.4.66.")
}
