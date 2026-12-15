package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.4.11: ऋच्छत्यॄताम्. In लिट् (7.4.10 लिटि), ऋच्छ्, the root ऋ and the roots ending in ॠ take guṇa, even before the
 * kit endings that 1.1.5 would otherwise shield: आनर्छ आनर्छतुः, आर आरतुः आरुः, शशरतुः. Before णल् a vowel-final root
 * that is still ṇit takes vṛddhi instead (7.2.115): आर, शशार; the uttama णल् that 7.1.91 leaves optionally aṇit gives शशर.
 */
object RcchatyrtamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.11", text = "ऋच्छत्यॄताम्",
    hindiExplanation = "लिट् में ऋच्छ्, ऋ धातु तथा ॠकारान्त धातुओं को गुण होता है, कित् प्रत्यय परे रहते भी।",
    type = SutraType.NITYA, chapter = 7, pada = 4, optional = false, kramaValue = 740011,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = target(context) != null

    /** The root and the index of its ऋ/ॠ when 7.4.11 is still to apply. */
    internal fun target(context: DerivationState): Pair<DerivationTerm, Int>? {
        if (context.effectiveContext.rupa.lakara != Lakara.LIT || sutra in context.appliedSutras) return null
        if (context.terms.none { it.id == "abhyasa" }) return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        val source = root.sourceDhatuId?.let { DhatuPatha.find(it)?.sourceVarnas } ?: return null
        val named = source == listOf(Svara.R, Vyanjana.CA, Vyanjana.CHA) || source == listOf(Svara.R) || source.lastOrNull() == Svara.RR
        if (!named) return null
        val ending = context.terms.lastOrNull() ?: return null
        // The ending must be the final लिट् ending (3.4.82 णल्, अतुस्, उस् ...), so that 7.2.115 can be seen.
        if (ending.id == "lit" || ending.kind != TermKind.PRATYAYA ||
            (ending.upadesha in parasmaipadaTin && "3.4.82" !in context.appliedSutras)) return null
        val index = root.varnas.indexOfFirst { it == Svara.R || it == Svara.RR }
        if (index < 0) return null
        if (index == root.varnas.lastIndex && ending.upadesha == "णल्" && ending.hasEffectiveMarker(dev.panini.core.ItMarker.NIT)) return null
        return root to index
    }

    private val parasmaipadaTin = setOf("तिप्", "तस्", "झि", "सिप्", "थस्", "थ", "मिप्", "वस्", "मस्")

    // 7.4.12 शॄदॄप्रां ह्रस्वो वा: before the kit endings शॄ, दॄ, पॄ may instead shorten: विशश्रुः, विशशरुः.
    override val hasAlternatives = true

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val (root, index) = requireNotNull(target(state))
        val source = root.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha }
        if (source !in setOf("शॄ", "शॄञ्", "दॄ", "पॄ") || state.terms.last().upadesha in setOf("णल्", "थल्")) return listOf(guna(state))
        return listOf(guna(state), DerivationChange(state.replaceTermVarna(root.id, index, listOf(Svara.R), "7.4.12"),
            "7.4.12 optionally shortens the ॠ of ${root.surface} in लिट्."))
    }

    private fun guna(context: DerivationState): DerivationChange {
        val (root, index) = requireNotNull(target(context))
        // 1.1.51 उरण् रपरः: the guṇa of ऋ is अर्.
        return DerivationChange(
            context.replaceTermVarna(root.id, index, listOf(Svara.A, Vyanjana.RA), sutra),
            "7.4.11 gives ${root.surface} guṇa in लिट्.",
        )
    }
}
