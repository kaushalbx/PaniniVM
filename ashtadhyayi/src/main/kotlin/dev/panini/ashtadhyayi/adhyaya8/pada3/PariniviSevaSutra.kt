package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.ashtadhyayi.adhyaya6.pada1.sutAgamaSutras
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.3.70 परिनिविभ्यः सेवसितसयसिवुसहसुट्स्तुस्वञ्जाम् — after परि, नि, वि the स् of सेव्, सिव्, सह्, स्तु, स्वञ्ज्
 * becomes ष्: परिषेवते, निषेवते, विषहते; so does the सुट् of 6.1.137–6.1.139 after परि: परिष्करोति. सित/सय
 * (nominals) are not modelled. The अट्-intervened forms are 8.3.63 (सेव्) and 8.3.71 (the rest, optional).
 */
object PariniviSevaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.70",
    text = "परिनिविभ्यः सेवसितसयसिवुसहसुट्स्तुस्वञ्जाम्",
    hindiExplanation = "परि, नि, वि से परे सेव्, सिव्, सह्, स्तु, स्वञ्ज् आदि के सकार को षकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830070,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private val roots = setOf("षेवृँ", "षिवुँ", "षहँ", "ष्टुञ्", "ष्वन्जँ")
    private val after = setOf("परि", "नि", "वि")
    // सुट्: the augment स् that 6.1.137–6.1.139 put before कृ.
    private fun sut(state: DerivationState): String? =
        if (state.appliedSutras.none { it in sutAgamaSutras }) null
        else (0 until state.terms.lastIndex).firstNotNullOfOrNull { i ->
            val verb = state.terms[i + 1]
            verb.id.takeIf { state.terms[i].upadesha == "परि" && verb.varnas.take(2) == listOf(Vyanjana.SA, Vyanjana.KA) }
        }
    override fun matches(context: DerivationState) = context.rootInitialSa(roots, onlyAfter = after) != null || sut(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val id = context.rootInitialSa(roots, onlyAfter = after) ?: requireNotNull(sut(context))
        return DerivationChange(context.replaceTermVarna(id, 0, listOf(Vyanjana.SSA), sutra),
            "8.3.70: the root's स् becomes ष् after परि/नि/वि.")
    }
}
