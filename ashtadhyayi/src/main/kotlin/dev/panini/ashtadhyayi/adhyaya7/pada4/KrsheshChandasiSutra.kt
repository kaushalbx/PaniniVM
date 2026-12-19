package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.4.64 कृषेश्छन्दसि: in the Veda, before यङ्, the abhyāsa of कृष् keeps its क्: करीकृष्यते (Siddhānta-kaumudī, Nyāsa;
 * रीक् by 7.4.90). Classical speech has चरीकृष्यते.
 */
object KrsheshChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.64",
    text = "कृषेश्छन्दसि",
    hindiExplanation = "वेद में यङ् परे रहते कृष् धातु के अभ्यास के कवर्ग को चवर्ग नहीं होता, जैसे करीकृष्यते।",
    type = SutraType.NISHEDHA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740064,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    /** The abhyāsa of कृष् before यङ् in the Veda, still with its क्. */
    fun forbids(context: DerivationState): Boolean {
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return false
        val abhyasa = context.terms.firstOrNull { it.id == "abhyasa" } ?: return false
        val upadesha = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha
        return upadesha == "कृषँ" && context.context.has(dev.panini.derivation.DerivationalEnvironment.CHANDAS) &&
            context.allEffectiveTerms.any { it.upadesha == "यङ्" } &&
            abhyasa.varnas.firstOrNull() == Vyanjana.KA
    }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && forbids(context)

    override fun apply(context: DerivationState): DerivationChange {
        val abhyasa = context.terms.first { it.id == "abhyasa" }
        return DerivationChange(context.retainTermVarna(abhyasa.id, 0, Vyanjana.KA, sutra), "7.4.64: in the Veda the abhyāsa of कृष् keeps क्.")
    }
}
