package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.104 विभक्तिश्च: the threes of the sup, and of the tiṅ, are also विभक्ति, so that 1.3.4 keeps their final त्, थ् … स्, म्. */
object VibhaktishCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.4.104", text = "विभक्तिश्च",
    hindiExplanation = "वे तीन तीन विभक्ति भी होते हैं।",
    type = SutraType.SAMJNA, chapter = 1, pada = 4, optional = false, kramaValue = 140104,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** प्रथमा and the rest, as the grammarians before named the threes of the sup. */
    fun vibhakti(affix: SupAffix) = Vibhakti.entries[affix.ordinal / 3]
    fun names(affix: TypedAffix) = affix is SupAffix || affix is TingAffix

    /** 3.4.78 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.4.104 acts through 3.4.78.")
}
