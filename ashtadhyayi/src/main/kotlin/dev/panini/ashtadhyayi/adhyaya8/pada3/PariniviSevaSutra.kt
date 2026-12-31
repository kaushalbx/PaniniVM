package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.ashtadhyayi.adhyaya6.pada1.sutAgamaSutras
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.toVarnas
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.3.70 परिनिविभ्यः सेवसितसयसिवुसहसुट्स्तुस्वञ्जाम् — after परि, नि, वि the स् of सेव्, सिव्, सह्, स्तु, स्वञ्ज्
 * becomes ष्: परिषेवते, निषेवते, विषहते; so does the सुट् of 6.1.137–6.1.139 after परि: परिष्करोति. सित and
 * सय, the words that सि makes with क्त and अच्, too: परिषित, निषित, विषित; परिषय, निषय, विषय. The अट्-intervened forms are 8.3.63 (सेव्) and 8.3.71 (the rest, optional).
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
    /** सित, सय: the root सि in just these two words. */
    private fun sitaSaya(state: DerivationState): String? = state.rootInitialSa(setOf("षिञ्"), onlyAfter = after)?.takeIf { id ->
        state.terms.filter { it.id == id || it.id !in state.samjnas.filter { s -> s.samjna == Samjna.UPASARGA }.map { s -> s.targetId } }.flatMap { it.varnas } in words }
    private val words = setOf("सित", "सय").map { it.toVarnas() }.toSet()

    override fun matches(context: DerivationState) = context.rootInitialSa(roots, onlyAfter = after) != null || sut(context) != null || sitaSaya(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val id = context.rootInitialSa(roots, onlyAfter = after) ?: sut(context) ?: requireNotNull(sitaSaya(context))
        return DerivationChange(context.replaceTermVarna(id, 0, listOf(Vyanjana.SSA), sutra),
            "8.3.70: the root's स् becomes ष् after परि/नि/वि.")
    }
}
