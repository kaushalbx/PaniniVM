package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.78 नाभ्यस्ताच्छतुः: शतृ after a doubled root, or after जक्ष् and the six after it (6.1.6), takes no नुम्: ददत्, ददतौ, ददतः; जक्षत्, जाग्रत्. 7.1.70 asks [forbids].
 */
object NabhyastacChatuhSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.78",
    text = "नाभ्यस्ताच्छतुः",
    hindiExplanation = "अभ्यस्त अङ्ग के बाद शतृ को नुम् नहीं होता: ददत्, जाग्रत्।",
    type = SutraType.NISHEDHA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710078,
    role = SutraRole.Nishedha,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    /** The roots of the third class, which श्लु doubles, and जक्ष्, जागृ, दरिद्रा, चकास्, शास्, दीधी, वेवी. */
    fun isAbhyasta(root: String): Boolean = root in setOf("02.0066", "02.0067", "02.0068", "02.0069", "02.0070", "02.0071", "02.0072") ||
        dev.panini.dhatupatha.DhatuPatha.find(root)?.gana == dev.panini.core.DhatuGana.JUHOTYADI

    internal fun forbids(stem: DerivationTerm): Boolean = "शतृँ" in stem.sourceSuffixUpadeshas &&
        // A root with णिच् or सन् is no longer the doubled one, and has शप्: दापयन्.
        "शप्" !in stem.sourceSuffixUpadeshas && stem.sourceDhatuId?.let(::isAbhyasta) == true

    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "7.1.78 keeps 7.1.70 from the शतृ of a doubled root.")
}
