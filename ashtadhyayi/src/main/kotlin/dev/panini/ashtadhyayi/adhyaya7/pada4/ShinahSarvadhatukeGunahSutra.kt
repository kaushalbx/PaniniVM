package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.isShitKrt
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.21 शीङः सार्वधातुके गुणः: शी takes guṇa before every sārvadhātuka affix, also a ṅit one: शेते, शेरते, शयान. Before a tiṅ the guṇa sūtra 7.3.84 lets
 * it through; here it is given before the participle affixes.
 */
object ShinahSarvadhatukeGunahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.21",
    text = "शीङः सार्वधातुके गुणः",
    hindiExplanation = "सार्वधातुक प्रत्यय परे शीङ् धातु को गुण होता है, जैसे शयान।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740021,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState) = context.terms.getOrNull(context.terms.size - 2)?.takeIf {
        it.kind == TermKind.DHATU && it.sourceDhatuId == "02.0026" && it.varnas.lastOrNull() == Svara.II && context.terms.last().isShitKrt() && !context.terms.last().itProcessingPending }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.E), sutra).copy(stage = DerivationStage.ANGAKARYA), "7.4.21 gives शी its guṇa.")
    }
}
