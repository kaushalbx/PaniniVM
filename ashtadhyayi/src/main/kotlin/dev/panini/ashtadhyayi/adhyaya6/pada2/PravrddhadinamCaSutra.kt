package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.147 प्रवृद्धादीनां च: प्र॒वृ॒द्धं यानम्, अ॒व॒हि॒तः, ख॒ट्वा॒रू॒ढः, क॒वि॒श॒स्तः (Kāśikā).
 */
object PravrddhadinamCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.147",
    text = "प्रवृद्धादीनां च",
    hindiExplanation = "प्रवृद्ध आदि का क्तान्त उत्तरपद अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620147,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    /** The gaṇa as the Kāśikā gives it. */
    internal val gana = setOf(
        "प्र" to "वृद्ध", "प्र" to "युक्त", "अव" to "हित", "खट्वा" to "आरूढ",
        "कवि" to "शस्त",
    )

    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.first to s.second in gana

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.147: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
