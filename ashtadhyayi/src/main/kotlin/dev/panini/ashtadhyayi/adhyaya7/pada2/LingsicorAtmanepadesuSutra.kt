package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.42 लिङ्सिचोरात्मनेपदेषु, with वॄतो वा from 7.2.38: वृषीष्ट, वरिषीष्ट; आस्तीर्षीष्ट, आस्तरिषीष्ट; अवृत, अवरिष्ट, अवरीष्ट (Kāśikā).
 */
object LingsicorAtmanepadesuSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.42",
    text = "लिङ्सिचोरात्मनेपदेषु",
    hindiExplanation = "वृ और ॠकारान्त धातुओं के बाद आत्मनेपद के लिङ् और सिच् को विकल्प से इट् आगम होता है: वरिषीष्ट, वृषीष्ट; अवरिष्ट, अवृत।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720042,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.IT_PROCESSING,
), DerivationSutra {
    private fun index(context: DerivationState): Int? = context.atmanepadaLingSic()?.takeIf { at ->
        val root = context.terms[at - 1]
        val upadesha = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha
        sutra !in context.terms[at].establishedBySutras && (upadesha in setOf("वृङ्", "वृञ्") || root.varnas.last() == Svara.RR)
    }

    override val hasAlternatives = true

    override fun matches(context: DerivationState) = index(context) != null

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> = state.withAndWithoutIt(requireNotNull(index(state)), sutra, itFirst = true)
}
