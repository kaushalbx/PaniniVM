package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 8.2.17 नाद्घस्य: in the Veda, a घ affix (तरप्, तमप्: 1.1.22) after a stem ending in न् takes नुट् at its start. The
 * stem's own न् has gone by 8.2.7, so the word keeps a न् before the affix: सुपथिन्तरः, दस्युहन्तमः (Kāśikā).
 * Classical speech has सुपथितरः. By the vārttikas भूरिदावन् gives the affix तुट् instead (भूरिदाव्नस्तुड् वक्तव्यः: भूरिदावत्तरः) and
 * रथिन् takes ई for its final, with no augment (ईद्रथिनः: रथीतरः).
 */
object NadGhasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.17", text = "नाद्घस्य",
    hindiExplanation = "वेद में नकारान्त शब्द से परे तरप् और तमप् को नुट् का आगम होता है, जैसे सुपथिन्तरः।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820017,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private val gha = setOf("तरप्", "तमप्")

    private fun target(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || !context.context.has(DerivationalEnvironment.CHANDAS)) return null
        val index = context.terms.indexOfFirst { it.kind == TermKind.PRATYAYA && it.upadesha in gha }
        val stem = context.terms.getOrNull(index - 1) ?: return null
        val nantah = stem.varnas.lastOrNull() == Vyanjana.NA ||
            context.substitutions.any { it.sutra == "8.2.7" && it.targetId == stem.id }
        return context.terms[index].takeIf { nantah && it.varnas.firstOrNull() == Vyanjana.TA }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val affix = requireNotNull(target(context))
        val stem = context.terms[context.terms.indexOf(affix) - 1]
        when (stem.upadesha) {
            "भूरिदावन्" -> return DerivationChange(context.replaceTermVarna(affix.id, 0, listOf(Vyanjana.TA, Vyanjana.TA), sutra),
                "8.2.17 (vārttika भूरिदाव्नस्तुड्) adds तुट् after भूरिदावन्.")
            "रथिन्" -> {
                val from = stem.varnas.indexOfLast { it is dev.panini.shiksha.Svara }
                return DerivationChange(context.replaceTermVarnaRange(stem.id, from, stem.varnas.size - from, listOf(dev.panini.shiksha.Svara.II), emptyMap(), sutra),
                    "8.2.17 (vārttika ईद्रथिनः) gives रथिन् a final ई.")
            }
        }
        return DerivationChange(context.replaceTermVarna(affix.id, 0, listOf(Vyanjana.NA, Vyanjana.TA), sutra),
            "8.2.17 adds नुट् to the start of ${affix.upadesha} after a stem ending in न्.")
    }
}
