package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.2.53 न्यधी च: and so do नि and अधि: न्य॑ङ् (svarita by 8.2.4), अध्यङ्. */
object NyadhiCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.53", text = "न्यधी च",
    hindiExplanation = "नि और अधि भी।",
    type = SutraType.APAVADA, chapter = 6, pada = 2, optional = false, kramaValue = 620053,
    role = SutraRole.Vidhi, action = SutraAction.VIDHI, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean = s.tatpurusha && s.second == "अच्" && s.first in setOf("नि", "अधि")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra, if (s.first == "नि") AccentType.SVARITA else AccentType.UDATTA), "6.2.53 accents ${s.first} + ${s.second}.")
    }
}
