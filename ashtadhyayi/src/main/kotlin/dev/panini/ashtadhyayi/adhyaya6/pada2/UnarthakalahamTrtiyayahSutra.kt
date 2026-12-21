package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.153 ऊनार्थकलहं तृतीयायाः: मा॒षो॒नम्, वा॒क्क॒ल॒हः (Kāśikā).
 */
object UnarthakalahamTrtiyayahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.153",
    text = "ऊनार्थकलहं तृतीयायाः",
    hindiExplanation = "तृतीयान्त के बाद “कम” अर्थ वाले शब्द और कलह अन्त में उदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620153,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.purvapada == "TRTIYA" && s.second in setOf("ऊन", "विकल", "कलह")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.153: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
