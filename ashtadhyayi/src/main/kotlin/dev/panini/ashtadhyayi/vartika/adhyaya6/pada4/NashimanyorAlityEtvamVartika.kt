package dev.panini.ashtadhyayi.vartika.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 6.4.120: नश् before the अङ् of लुङ् and मन् before the वुन् of 3.1.150 have ए outside लिट् too: अनेशम्, मेनका (which 3.1.150 gives ready-made). The usual अनशत् stands beside it. */
object NashimanyorAlityEtvamVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:6.4.120:nashi-manyoh", text = "नशिमन्योरलिट्येत्वं वक्तव्यम्",
    hindiExplanation = "नश् और मन् के अकार को लिट् से अन्यत्र भी एकार होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640120,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val source = SutraSource.Vartika("6.4.120", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/6/6.4.120.htm")
    private fun site(state: DerivationState): DerivationTerm? {
        val at = state.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val root = state.terms.getOrNull(at)?.takeIf { it.varnas.size == 3 && it.varnas[1] == Svara.A } ?: return null
        val affix = state.terms.getOrNull(at + 1)?.takeIf { !it.itProcessingPending } ?: return null
        return root.takeIf { root.varnas == NASH && affix.upadesha == "अङ्" }
    }
    private val NASH = "नश्".toVarnas()
    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null
    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(requireNotNull(site(context)).id, 1, listOf(Svara.E), sutra), "$text: ए for the अ of the root.")
    override val appliesByDefault = false
    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "$number declined.", applied = false))
}
