package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toDirgha
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.3.111: ḍhralope pūrvasya dīrgho'ṇaḥ.
 * When 'ḍh' or 'r' has been elided, the preceding short 'aṇ' vowel (a, i, u) becomes long (dīrgha).
 */
object DhralopePurvasyaDirghonahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.3.111",
    text = "ढ्रलोपे पूर्वस्य दीर्घोऽणः",
    hindiExplanation = "ढ-कार तथा र-कार का लोप होने पर पूर्व 'अण्' (अ, इ, उ) का दीर्घ आदेश होता है (उदा. पुना रमते, हरी रमते)।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630111,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SANDHI,
), DerivationSutra {

    override fun matches(context: DerivationState): Boolean {
        // 6.3.112 is the apavāda for the अ of सह् and वह्.
        if (SahivahorodavarnasyaSutra.target(context) != null) return false
        return target(context) != null
    }

    override fun apply(context: DerivationState): DerivationChange {
        val (targetTerm, index) = requireNotNull(target(context))
        val source = targetTerm.varnas[index] as Svara
        val replacement = source.toDirgha()

        return DerivationChange(
            state = context.replaceTermVarna(targetTerm.id, index, listOf(replacement), sutra),
            explanation = "6.3.111: Lengthened preceding aṇ vowel after ḍh/r lopa."
        )
    }

    private val anVowels = setOf(Svara.A, Svara.I, Svara.U)

    private fun target(context: DerivationState) = context.substitutions.asReversed()
        .filter { it.sutra in setOf("8.3.13", "8.3.14") && it.replacement.isEmpty() }
        .firstNotNullOfOrNull { deletion ->
            val deletedIndex = deletion.sourceVarnaIndex ?: return@firstNotNullOfOrNull null
            val termIndex = context.terms.indexOfFirst { it.id == deletion.targetId }
            if (termIndex < 0) return@firstNotNullOfOrNull null
            val preceding = if (deletedIndex > 0) context.terms[termIndex] to (deletedIndex - 1)
            else context.terms.take(termIndex).lastOrNull { it.varnas.isNotEmpty() }
                ?.let { it to it.varnas.lastIndex }
            preceding?.takeIf { (term, index) -> term.varnas.getOrNull(index) in anVowels }
        }
}
