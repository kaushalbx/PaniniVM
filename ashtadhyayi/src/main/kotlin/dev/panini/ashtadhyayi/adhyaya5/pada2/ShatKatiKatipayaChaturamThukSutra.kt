package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 5.2.51: षट्कतिकतिपयचतुरां थुक्।
 *
 * Vārttika: `CaturashChayatauVartika`.
 */
object ShatKatiKatipayaChaturamThukSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.2.51", text = "षट्कतिकतिपयचतुरां थुक्",
    hindiExplanation = "पूरणार्थे षष् और चतुर् के बाद थुक् आगम होता है।",
    type = SutraType.APAVADA, chapter = 5, pada = 2, optional = false, kramaValue = 520051,
    role = SutraRole.Apavada, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION,
    stage = dev.panini.sutra.SutraStage.PRATYAYA_SELECTION,
    blocks = setOf("5.2.48", "5.2.49"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.samjnas.any { it.samjna == Samjna.PURANA } &&
        context.terms.singleOrNull()?.varnas in supportedBases

    private val supportedBases: Set<List<Varna>> = setOf(
        listOf(Vyanjana.CA, Svara.A, Vyanjana.TA, Svara.U, Vyanjana.RA),
        listOf(Vyanjana.SSA, Svara.A, Vyanjana.SSA),
        "कति".toVarnas(), "कतिपय".toVarnas(),
    )

    override fun apply(context: DerivationState): DerivationChange {
        val target = context.terms.single()
        val thuk = DerivationTerm(
            id = "purana_thuk",
            surface = "थुँक्",
            kind = TermKind.AGAMA,
            upadesha = "थुँक्",
            createdBySutra = sutra,
            itProcessingPhase = dev.panini.derivation.ItProcessingPhase.RAW_UPADESHA,
        )
        val dat = DerivationTerm(
            id = "purana_dat",
            surface = "डट्",
            kind = TermKind.PRATYAYA,
            upadesha = "डट्",
            createdBySutra = sutra,
            itProcessingPhase = dev.panini.derivation.ItProcessingPhase.RAW_UPADESHA,
        )
        return DerivationChange(
            context.copy(terms = listOf(target, thuk, dat)),
            "$text: ${target.surface} के पूरणार्थक डट् में थुक् आगम।",
        )
    }
}
