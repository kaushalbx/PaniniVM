package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya8.pada3.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.116 अव्यादवद्यादवक्रमुरव्रतायमवन्त्ववस्युषु च: within a quarter of a ṛk the ए or ओ stays before these words too, though व् or य् follows
 * their अ: वसुभिर्नो अव्यात्, मित्रमहो अवद्यात्, ते नो अव्रताः, शतवारो अयं मणिः, ते नो अवन्तु, कुशिकासो अवस्यवः.
 */
object AvyadAvadyadSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.116",
    text = "अव्यादवद्यादवक्रमुरव्रतायमवन्त्ववस्युषु च",
    hindiExplanation = "अव्यात्, अवद्यात्, अवक्रमुः, अव्रत, अयम्, अवन्तु, अवस्यु परे होने पर भी ऋक्पाद के मध्य एङ् प्रकृति से रहता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610116,
    role = SutraRole.Vidhi,
    action = SutraAction.NIYAMA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = engSandhis,
), DerivationSutra {
    private val words = wordForms("अव्यात्", "अवद्यात्", "अवक्रमुः", "अयम्", "अवन्तु")
    private val avasyu = wordForms("अवस्युः", "अवस्यू", "अवस्यवः", "अवस्युम्", "अवस्यून्", "अवस्युना", "अवस्युभ्याम्", "अवस्युभिः",
        "अवस्यवे", "अवस्युभ्यः", "अवस्योः", "अवस्य्वोः", "अवस्यूनाम्", "अवस्यौ", "अवस्युषु", "अवस्यो")

    private fun target(state: DerivationState) = if (!state.context.has(DerivationalEnvironment.ANTAHPADA)) null
        else state.engBeforeAt { _, right -> right.isWord(words) || right.isFormOf("अव्रत", aStemForms("अव्रत")) || right.isFormOf("अवस्यु", avasyu) }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.keepBoundary(requireNotNull(target(context)), engSandhis, sutra),
        "6.1.116 keeps the final ए or ओ and the अ after it as they are (प्रकृत्या).")
}
