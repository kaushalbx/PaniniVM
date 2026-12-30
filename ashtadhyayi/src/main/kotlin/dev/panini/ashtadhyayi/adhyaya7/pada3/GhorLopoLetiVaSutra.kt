package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.70 घोर्लोपो लेटि वा: दधद् रत्नानि दाशुषे, सोमो ददद् गन्धर्वाय; and दधात्, ददात्. */
object GhorLopoLetiVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.70", text = "घोर्लोपो लेटि वा",
    hindiExplanation = "लेट् परे घु संज्ञक के आ का विकल्प से लोप होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 3, optional = true, kramaValue = 730070,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.101"),
), DerivationSutra {
    override val appliesByDefault = false

    private fun root(context: DerivationState): DerivationTerm? {
        val at = context.terms.indexOfLast { it.kind == TermKind.DHATU }
        val root = context.terms.getOrNull(at) ?: return null
        return root.takeIf { context.effectiveContext.rupa.lakara == Lakara.LET && root.varnas.lastOrNull() == Svara.AA && root.gana == DhatuGana.JUHOTYADI && context.terms.any { it.id == "abhyasa" } &&
            context.samjnas.any { it.targetId == root.id && it.samjna == Samjna.GHU } && context.terms.getOrNull(at + 1)?.let { !it.itProcessingPending && it.varnas.firstOrNull() is Svara } == true }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.deleteTermVarnas(requireNotNull(root(context)).id, requireNotNull(root(context)).varnas.lastIndex, 1, sutra), "7.3.70 drops the आ of the घु root.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.3.70 declined.", applied = false))
}
