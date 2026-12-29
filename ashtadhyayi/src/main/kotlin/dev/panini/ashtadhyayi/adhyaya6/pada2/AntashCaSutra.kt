package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.180 अन्तश्च: प्रा॒न्तः, प॒र्य॒न्तः (Kāśikā).
 */
object AntashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.180",
    text = "अन्तश्च",
    hindiExplanation = "उपसर्ग से परे अन्त अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620180,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        (s.bahuvrihi || s.tatpurusha) && s.first in SamasaSvara.upasargas && s.second == "अन्त" && s.first !in setOf("नि", "वि")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.180: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
