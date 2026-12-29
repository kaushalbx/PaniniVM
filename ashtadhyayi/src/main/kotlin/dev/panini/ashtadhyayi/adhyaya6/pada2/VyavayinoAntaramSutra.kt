package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.166 व्यवायिनोऽन्तरम्: व॒स्त्रा॒न्त॒रः, with a cloth between; but आ॒त्मान्त॑रः (Kāśikā).
 */
object VyavayinoAntaramSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.166",
    text = "व्यवायिनोऽन्तरम्",
    hindiExplanation = "बीच में पड़ने वाली वस्तु के नाम से परे अन्तर अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620166,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.second == "अन्तर" && SamasaSense.VYAVAYIN in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.166: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
