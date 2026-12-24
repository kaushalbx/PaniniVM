package dev.panini.ashtadhyayi.yogavibhaga

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Nyāsa on 6.3.46 explicitly derives eka + daśa āttva from the division `āt`. */
object EkaDasaAtvaYogavibhaga : Sutra<DerivationState, DerivationChange>(
    number = "yogavibhaga:6.3.46:eka-dasa-atva", text = "आत्",
    hindiExplanation = "न्यासोक्त योगविभाग से एक और दश के संख्यासमास में आत्त्व होता है।",
    type = SutraType.UTSARGA, chapter = 6, pada = 3, optional = false, kramaValue = 630046,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override val source = SutraSource.Yogavibhaga("6.3.46", text, "काशिकाविवरणपञ्जिका (न्यास)",
        "https://sa.wikisource.org/wiki/काशिकाविवरणपञ्जिका/षष्ठोऽध्यायः/तृतीयः_पादः")

    private val eka = listOf(Svara.E, Vyanjana.KA, Svara.A)
    private val dashan = listOf(Vyanjana.DA, Svara.A, Vyanjana.SHA, Svara.A, Vyanjana.NA)

    /** एक before दशन्, whose न् 8.2.7 may have dropped, anywhere in a numeral: एकाधिक-एकादश-कोटि. */
    private fun eka(context: DerivationState): DerivationTerm? = context.terms.zipWithNext().firstOrNull { (left, right) ->
        left.compositionDomain == TermCompositionDomain.SANKHYA && right.compositionDomain == TermCompositionDomain.SANKHYA &&
            left.varnas == eka && (right.varnas == dashan || right.varnas == dashan.dropLast(1))
    }?.first

    override fun matches(context: DerivationState): Boolean = eka(context) != null

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.replaceTermVarna(requireNotNull(eka(context)).id, 2, listOf(Svara.AA), sutra),
        "Nyāsa's 6.3.46 yogavibhāga substitutes ā for the final a of eka before daśa in numeral composition.")
}
