package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.33 प्रथमचरमतयाल्पार्धकतिपयनेमाश्च: so may प्रथम, चरम, a word in तयप्, अल्प, अर्ध and कतिपय: प्रथमे, प्रथमाः; द्वितये, द्वितयाः. नेम, a sarvanāma, may there be none: नेमे, नेमाः. */
object PrathamacaramatayaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.33", text = "प्रथमचरमतयाल्पार्धकतिपयनेमाश्च",
    hindiExplanation = "प्रथम, चरम, तयप्, अल्प, अर्ध, कतिपय और नेम भी जस् परे विकल्प से।",
    type = SutraType.VIBHASHA, chapter = 1, pada = 1, optional = true, kramaValue = 110033,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false

    private val named = setOf("प्रथम", "चरम", "अल्प", "अर्ध", "कतिपय")

    private fun site(context: DerivationState) = context.stemBeforeJas()?.takeIf { it.upadesha in named || it.sourceSuffixUpadeshas.any { affix -> affix in setOf("तयप्", "अयच्") } }?.takeIf { !context.hasSamjna(it, Samjna.SARVANAMA) }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.withSamjnas(setOf(SamjnaAssignment(requireNotNull(site(context)).id, Samjna.SARVANAMA))), "1.1.33 names the stem a sarvanāma.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "1.1.33 declined.", applied = false))
}
