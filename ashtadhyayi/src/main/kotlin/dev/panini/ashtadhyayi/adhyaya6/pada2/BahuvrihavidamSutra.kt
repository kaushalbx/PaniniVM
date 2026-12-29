package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.162 बहुव्रीहाविदमेतत्तद्भ्यः प्रथमपूरणयोः क्रियागणने: इ॒दं॒प्र॒थ॒मः, ए॒त॒द्द्वि॒ती॒यः (Kāśikā).
 */
object BahuvrihavidamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.162",
    text = "बहुव्रीहाविदमेतत्तद्भ्यः प्रथमपूरणयोः क्रियागणने",
    hindiExplanation = "क्रिया गिनने में इदम्, एतद् और तद् से परे प्रथम और पूरणप्रत्ययान्त अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620162,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && SamasaSense.KRIYAGANANA in s.senses && s.first in setOf("इदम्", "एतद्", "तद्")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.162: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
