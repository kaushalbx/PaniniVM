package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.118 क्रत्वादयश्च: सु॒क्रतुः॑, सु॒दृशी॑कः (Kāśikā).
 */
object KratvadayashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.118",
    text = "क्रत्वादयश्च",
    hindiExplanation = "बहुव्रीहि में सु के बाद क्रतु आदि शब्द आदि में उदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620118,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.first == "सु" && s.second in setOf("क्रतु", "दृशीक", "प्रतीक", "प्रतूर्ति", "हव्य", "भग")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.118: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
