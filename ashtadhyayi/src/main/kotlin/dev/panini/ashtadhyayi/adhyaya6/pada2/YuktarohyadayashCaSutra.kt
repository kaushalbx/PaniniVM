package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.81 युक्तारोह्यादयश्च: युक्ता॑रोही, क्षीर॑होता, भगि॑नीभर्ता, पात्रे॑समिताः (Kāśikā).
 */
object YuktarohyadayashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.81",
    text = "युक्तारोह्यादयश्च",
    hindiExplanation = "युक्तारोहिन् आदि समास आद्युदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620081,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    /** The gaṇa as the Kāśikā gives it. */
    internal val gana = setOf(
        "युक्त" to "आरोहिन्", "आगत" to "रोहिन्", "आगत" to "योधिन्", "आगत" to "वञ्चिन्",
        "आगत" to "नर्दिन्", "आगत" to "प्रहारिन्", "आगत" to "मत्स्या", "क्षीर" to "होतृ",
        "भगिनी" to "भर्तृ", "ग्राम" to "गोदुह्", "अश्व" to "त्रिरात्र", "गर्ग" to "त्रिरात्र",
        "व्युष्ट" to "त्रिरात्र", "शण" to "पाद", "सम" to "पाद", "एकशिति" to "पाद्",
        "पात्रे" to "समित",
    )

    private fun governs(s: SamasaSvara): Boolean =
        s.first to s.second in gana

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.2.81: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
