package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.102 कुसूलकूपकुम्भशालं बिले: कु॒सू॒लबि॑लम्, कू॒पबि॑लम्; but स॒र्प॒बि॒लम् (Kāśikā).
 */
object KusulakupaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.102",
    text = "कुसूलकूपकुम्भशालं बिले",
    hindiExplanation = "बिल से पहले कुसूल, कूप, कुम्भ और शाला का अन्त उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620102,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "बिल" && s.first in setOf("कुसूल", "कूप", "कुम्भ", "शाला")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.purvanta, sutra), "6.2.102: the first member is accented on its last vowel (${s.first} + ${s.second}).")
    }
}
