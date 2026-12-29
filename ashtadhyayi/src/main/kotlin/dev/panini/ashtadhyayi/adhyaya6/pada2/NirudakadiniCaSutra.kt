package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.184 निरुदकादीनि च: नि॒रु॒द॒कम्, नि॒र्म॒क्षि॒कम्, प॒रि॒ह॒स्तः (Kāśikā).
 */
object NirudakadiniCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.184",
    text = "निरुदकादीनि च",
    hindiExplanation = "निरुदक आदि अन्तोदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620184,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    /** The gaṇa as the Kāśikā gives it. */
    internal val gana = setOf(
        "निस्" to "उदक", "निस्" to "उलप", "निस्" to "उपल", "निस्" to "मशक",
        "निस्" to "मक्षिक", "निस्" to "मक्षिका", "निस्" to "कालक", "निस्" to "पेष",
        "निस्" to "अजिन", "निस्" to "तरीप", "निर्" to "उदक", "निर्" to "उलप",
        "निर्" to "उपल", "निर्" to "मशक", "निर्" to "मक्षिक", "निर्" to "मक्षिका",
        "निर्" to "कालक", "निर्" to "पेष", "निर्" to "अजिन", "निर्" to "तरीप",
        "दुस्" to "तरीप", "उद्" to "अजिन", "उप" to "अजिन", "परि" to "हस्त",
        "परि" to "पाद", "परि" to "केश", "परि" to "कर्ष",
    )

    private fun governs(s: SamasaSvara): Boolean =
        s.first to s.second in gana

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.184: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
