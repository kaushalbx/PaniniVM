package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.115 प्रकृत्याऽन्तःपादमव्यपरे: within a quarter of a ṛk a pada-final ए or ओ stays before अ, unless व् or य् follows that अ:
 * ते अग्रे अश्वमायुञ्जन्, शिरो अपश्यम्; but तेऽवदन्, तेजोऽयस्मयम्. That both words stand in one quarter is stated by the speaker.
 * गो keeps its own option (6.1.122).
 */
object PrakrtyaantahpadamAvyapareSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.115",
    text = "प्रकृत्याऽन्तःपादमव्यपरे",
    hindiExplanation = "ऋक्पाद के मध्य में व्-य् से भिन्न वर्ण जिसके बाद हो ऐसे अ के परे एङ् प्रकृति से रहता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610115,
    role = SutraRole.Vidhi,
    action = SutraAction.NIYAMA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = engSandhis,
), DerivationSutra {
    private fun target(state: DerivationState) = if (!state.context.has(DerivationalEnvironment.ANTAHPADA)) null
        else state.engBeforeAt { left, right -> right.varnas.getOrNull(1) !in setOf(Vyanjana.VA, Vyanjana.YA) &&
            left.varnas != listOf(Vyanjana.GA, Svara.O) }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.keepBoundary(requireNotNull(target(context)), engSandhis, sutra),
        "6.1.115 keeps the final ए or ओ and the अ after it as they are (प्रकृत्या).")
}
