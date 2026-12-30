package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.39 कृन्मेजन्तः: a word in a kṛt affix that ends in म्, or in an एच्, is an indeclinable: स्वादुंकारं भुङ्क्ते, भोक्तुम्; वक्षे, पिबध्यै. */
object KrnMejantahSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.39", text = "कृन्मेजन्तः",
    hindiExplanation = "मकारान्त और एजन्त कृत् से बना शब्द अव्यय होता है।",
    type = SutraType.SAMJNA, chapter = 1, pada = 1, optional = false, kramaValue = 110039,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun names(affix: KrtAffix) = affix in setOf(KrtAffix.NAMUL, KrtAffix.TUMUN) || affix.upadesha in setOf("खमुञ्", "कमुल्", "णमुल्", "तुमुन्")

    /** What the Vedic affix ends in, its markers gone: से, ध्यै, तवै. */
    fun names(sounds: List<Varna>) = sounds.lastOrNull() in setOf(Vyanjana.MA, Svara.E, Svara.O, Svara.AI, Svara.AU)

    /** 2.4.82 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.1.39 acts through 2.4.82.")
}
