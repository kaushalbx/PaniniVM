package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.term
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 6.1.108 contracts a samprasāraṇa vowel and its following vowel. */
object SamprasaranacCaSutra : Sutra<DerivationState, DerivationChange>(
    "6.1.108",
    "सम्प्रसारणाच्च",
    "सम्प्रसारण के परे स्वर होने पर पूर्वरूप एकादेश होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610108,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    // This executable branch follows the implemented grah operation above.
    // A bare vocalic ṛ elsewhere is not proof of samprasāraṇa.
    private fun target(context: DerivationState): Pair<DerivationTerm, Int>? {
        for (term in context.terms) {
            if (term.kind != TermKind.DHATU) continue
            for (change in context.substitutions.asReversed()) {
                if (change.targetId != term.id || change.sutra !in setOf("6.1.15", "6.1.16", "6.1.17", "6.1.23", "6.1.24", "6.1.25", "6.1.26") ||
                    change.replacementVarnas.singleOrNull() !in setOf(Svara.R, Svara.I, Svara.U)) continue
                val index = change.sourceVarnaIndex ?: continue
                if (term.varnas.getOrNull(index) == change.replacementVarnas.single() && term.varnas.getOrNull(index + 1) is Svara)
                    return term to index
            }
        }
        return null
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (root, index) = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, index, 2,
            listOf(root.varnas[index]), mapOf(0 to 0), sutra),
            "6.1.108 retains the samprasāraṇa vowel as the pūrvarūpa of the vowel pair.")
    }
}
