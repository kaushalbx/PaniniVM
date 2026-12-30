package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.100 तङानावात्मनेपदम्: but तङ् (त to महिङ्) and आन (शानच्, कानच्) are आत्मनेपद. */
object TanganavAtmanepadamSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.4.100", text = "तङानावात्मनेपदम्",
    hindiExplanation = "तङ् और आन आत्मनेपद होते हैं।",
    type = SutraType.SAMJNA, chapter = 1, pada = 4, optional = false, kramaValue = 140100,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The nine from त to महिङ्, which 3.4.78 names last. */
    fun names(affix: TingAffix) = affix.ordinal >= TingAffix.TA.ordinal
    fun names(affix: KrtAffix) = affix in setOf(KrtAffix.SHANAC, KrtAffix.KANAC)

    /** 3.4.78 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.4.100 acts through 3.4.78.")
}
