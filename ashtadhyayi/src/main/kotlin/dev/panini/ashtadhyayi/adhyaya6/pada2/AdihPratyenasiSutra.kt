package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.27 आदिः प्रत्येनसि: कुमा॑रप्रत्येनाः (Kāśikā).
 */
object AdihPratyenasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.27",
    text = "आदिः प्रत्येनसि",
    hindiExplanation = "प्रत्येनस् से पहले कुमार का आदि उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620027,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.karmadharaya && s.first == "कुमार" && s.second == "प्रत्येनस्"

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.2.27: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
