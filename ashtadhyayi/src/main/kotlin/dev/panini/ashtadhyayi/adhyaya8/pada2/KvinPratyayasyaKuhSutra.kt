package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.ashtadhyayi.bhaJunction
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.2.62 क्विन्प्रत्ययस्य कुः — the final of a pada whose root is one क्विन् is prescribed after takes a कवर्ग
 * substitute (Kāśikā: क्विन् प्रत्ययो यस्माद् धातोः स क्विन्प्रत्ययः). Modelled for अञ्चुँ (3.2.59), recorded on the
 * stem as its source root: प्रत्यञ्च् + सु → प्रत्यन् (8.2.23) → प्रत्यङ्.
 */
object KvinPratyayasyaKuhSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.62",
    text = "क्विन्प्रत्ययस्य कुः",
    hindiExplanation = "जिस धातु से क्विन् प्रत्यय विहित है, उस पद के अन्त्य को कवर्ग आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820062,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private val kvinRoots = setOf("अन्चुँ", "युजिँर्") // both are taught with क्विन् (3.2.59): प्राङ्, युङ्
    private val kuSubstitutes = mapOf(
        Vyanjana.NA to Vyanjana.NGA, Vyanjana.NYA to Vyanjana.NGA,
        Vyanjana.CA to Vyanjana.KA, Vyanjana.JA to Vyanjana.GA, Vyanjana.SHA to Vyanjana.KHA, // दिक्, दृक्, स्पृक् (Kāśikā)
    )

    private fun target(context: DerivationState): Pair<String, Int>? {
        // The stem at the end of the word, or before a हलादि ending that makes it a pada (1.4.17): दिक्, दिग्भ्याम्.
        val index = context.terms.indexOfLast { it.kind == TermKind.PRATIPADIKA && it.varnas.isNotEmpty() }
        val term = context.terms.getOrNull(index) ?: return null
        if (context.terms.drop(index + 1).flatMap { it.varnas }.firstOrNull().let { it != null && it !is Vyanjana }) return null
        if (context.bhaJunction() != null) return null // no pada ends before a taddhita in य्: उदीच्य, प्रतीच्य.
        val root = term.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } ?: return null
        // A stem stated to be made with क्विन् (3.2.58–59: दिश्, दृश्, स्पृश्), or the अञ्च् this rule names.
        if (root !in kvinRoots && "क्विन्" !in term.sourceSuffixUpadeshas || term.varnas.last() !in kuSubstitutes) return null
        return term.id to term.varnas.lastIndex
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (id, at) = requireNotNull(target(context))
        val source = context.terms.first { it.id == id }.varnas[at]
        val replacement = kuSubstitutes.getValue(source as Vyanjana)
        return DerivationChange(context.replaceTermVarna(id, at, listOf(replacement), sutra),
            "8.2.62 substitutes $replacement for the pada-final $source of a क्विन्-root stem.")
    }
}
