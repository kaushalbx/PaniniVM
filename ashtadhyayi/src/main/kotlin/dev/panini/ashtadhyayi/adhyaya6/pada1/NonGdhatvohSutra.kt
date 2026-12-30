package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.175 नोङ्धात्वोः: the case ending after the semivowel of ऊङ् or of a root is not udātta by 6.1.174, so that 8.2.4 makes it svarita: ब्र॒ह्म॒ब॒न्ध्वा॑, ख॒ल॒प्वे॑. */
object NonGdhatvohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.175", text = "नोङ्धात्वोः",
    hindiExplanation = "ऊङ् और धातु के यण् से परे विभक्ति उदात्त नहीं होती।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 1, optional = false, kramaValue = 610175,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The stem is formed with ऊङ्, or is a root in क्विप्. */
    fun bars(suffixes: Set<String>) = suffixes.any { it in setOf("ऊङ्", "क्विप्") }

    /** 6.1.174 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.175 acts through 6.1.174.")
}
