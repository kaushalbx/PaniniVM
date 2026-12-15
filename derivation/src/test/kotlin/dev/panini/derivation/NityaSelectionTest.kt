package dev.panini.derivation

import dev.panini.ashtadhyayi.vakya.ParaNimitta
import dev.panini.ashtadhyayi.vakya.Karya
import dev.panini.ashtadhyayi.vakya.Sthana
import dev.panini.ashtadhyayi.vakya.Sthani
import dev.panini.ashtadhyayi.vakya.Vakya
import dev.panini.ashtadhyayi.vakya.VakyaSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType
import dev.panini.sutra.SutraVisibility
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * परनित्यान्तरङ्गापवादानामुत्तरोत्तरं बलीयः: a nitya rule (कृताकृतप्रसङ्गी) overrides the para rule, which its
 * application makes inapplicable. When both stay applicable, para (1.4.2) stands.
 */
class NityaSelectionTest {
    private fun state() = DerivationState(terms = listOf(DerivationTerm("term", "अइ", TermKind.PRATIPADIKA)))

    /** The earlier rule: इ → उ wherever इ stands second. */
    private val nitya = Stated(Rule("6.4.10", 640010, at = 1, from = Svara.I, to = Svara.U), Vakya(Sthani(Sthana.ANTYA), null, Karya.ADESHA, "test"))

    @Test fun `a nitya rule applies before the para rule it makes inapplicable`() {
        // The later rule needs the इ that the earlier one replaces.
        val anitya = Stated(Rule("6.4.90", 640090, at = 0, from = Svara.A, to = Svara.AA, needs = Svara.I), Vakya(Sthani(Sthana.UPADHA), null, Karya.DIRGHA, "test"))
        val result = engine(nitya, anitya).derive(state())
        assertEquals("अउ", result.final.surface)
        assertEquals(listOf("6.4.10"), result.applications.map { it.sutra })
    }

    @Test fun `para stands when both rules stay applicable`() {
        val para = Stated(Rule("6.4.90", 640090, at = 0, from = Svara.A, to = Svara.AA), Vakya(Sthani(Sthana.UPADHA), null, Karya.DIRGHA, "test"))
        val result = engine(nitya, para).derive(state())
        assertEquals("आउ", result.final.surface)
        assertEquals(listOf("6.4.90", "6.4.10"), result.applications.map { it.sutra })
    }

    /** An antaraṅga rule (nimitta inside the aṅga) applies before a para rule whose nimitta is the next affix. */
    @Test fun `antaranga outranks para`() {
        val inner = Stated(Rule("6.4.10", 640010, at = 1, from = Svara.I, to = Svara.U), Vakya(Sthani(Sthana.ANTYA), null, Karya.ADESHA, "test"))
        val outer = Stated(Rule("6.4.90", 640090, at = 0, from = Svara.A, to = Svara.AA), Vakya(Sthani(Sthana.UPADHA), ParaNimitta(), Karya.DIRGHA, "test"))
        val result = engine(inner, outer).derive(state())
        assertEquals(listOf("6.4.10", "6.4.90"), result.applications.map { it.sutra })
    }

    /** येन नाप्राप्ते यो विधिरारभ्यते स तस्य बाधकः: the narrower sentence blocks the wider one, though the wider is para. */
    @Test fun `a sentence within another is its apavada`() {
        val utsarga = Stated(Rule("6.4.90", 640090, at = 1, from = Svara.I, to = Svara.U),
            Vakya(Sthani(Sthana.ANTYA, antya = setOf(Svara.I)), null, Karya.ADESHA, "test"))
        val apavada = Stated(Rule("6.4.10", 640010, at = 1, from = Svara.I, to = Svara.E),
            Vakya(Sthani(Sthana.ANTYA, antya = setOf(Svara.I), upadha = setOf(Svara.A)), null, Karya.ADESHA, "test"))
        val result = engine(utsarga, apavada).derive(state())
        assertEquals("अए", result.final.surface)
        assertEquals(listOf("6.4.10"), result.applications.map { it.sutra })
    }

    /** These sentences are abstract (no root, no affix): they order the rules, so the sentence prefilter is off. */
    private fun engine(vararg rules: DerivationSutra) = DerivationEngine(rules.toList(), prefilterBySentence = false)

    private class Stated(rule: Rule, override val vakya: Vakya) : DerivationSutra by rule, VakyaSutra

    private class Rule(
        override val sutra: String,
        override val krama: Int,
        private val at: Int,
        private val from: Varna,
        private val to: Varna,
        private val needs: Varna? = null,
    ) : DerivationSutra {
        override val stage = SutraStage.ANGAKARYA
        override val optional = false
        override val type = SutraType.NITYA
        override val role: SutraRole = SutraRole.Vidhi
        override val action = SutraAction.ADESHA
        override val scope = SutraScope.DERIVATION
        override val nimittaScope = NimittaScope.INTERNAL
        override val priority = SutraPriority.NORMAL
        override val visibility = SutraVisibility.NORMAL
        override val blocks = emptySet<String>()
        override val traceTemplate: String? = null

        override fun matches(context: DerivationState): Boolean {
            val varnas = context.terms.single().varnas
            return varnas.getOrNull(at) == from && (needs == null || needs in varnas)
        }

        override fun apply(context: DerivationState) =
            DerivationChange(context.replaceTermVarna("term", at, listOf(to), sutra), "$sutra: $from → $to")
    }
}
