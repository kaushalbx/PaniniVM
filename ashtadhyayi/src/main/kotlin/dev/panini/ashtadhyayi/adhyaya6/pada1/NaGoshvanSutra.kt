package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.182 न गोश्वन्साववर्णराडङ्क्रुङ्कृद्भ्यः: no udātta by 6.1.168 ff. on the ending after गो, श्वन्, a stem with अ or आ before सु, राज्, अञ्च्, क्रुञ्च् or कृत्: गवा॑, शुना॑, येभ्यः॑, राजा॑. */
object NaGoshvanSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.182", text = "न गोश्वन्साववर्णराडङ्क्रुङ्कृद्भ्यः",
    hindiExplanation = "गो, श्वन्, सु परे अवर्णान्त, राज्, अञ्च्, क्रुञ्च् और कृत् से परे विभक्ति उदात्त नहीं होती।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 1, optional = false, kramaValue = 610182,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private val named = setOf("गो", "श्वन्", "राज्", "अञ्च्", "क्रुञ्च्", "कृत्")

    /** [last] is the last vowel of the [stem], a word of one vowel. */
    fun bars(stem: String, last: Varna): Boolean = stem in named || last in setOf(Svara.A, Svara.AA) && stem.toVarnas().last() is Svara

    /** 6.1.168, 6.1.169 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.182 acts through 6.1.168, 6.1.169.")
}
