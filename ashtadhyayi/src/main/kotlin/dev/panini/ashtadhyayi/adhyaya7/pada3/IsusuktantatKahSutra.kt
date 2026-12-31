package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.51 इसुसुक्तान्तात्कः: after इस्, उस्, उक् and त् the ठ becomes क, not इक: धानुष्क, हौतृक, पैतृक.
 *
 * Vārttika: `DoshaUpasankhyanamVartika`.
 */
object IsusuktantatKahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.51", text = "इसुसुक्तान्तात्कः",
    hindiExplanation = "इस्, उस्, उक् और त् से अन्त होने वाले के बाद ठ को क होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 3, optional = false, kramaValue = 730051,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("7.3.50"),
), DerivationSutra {
    private val uk = setOf(Svara.U, Svara.UU, Svara.R, Svara.RR)
    private val isus = setOf(listOf(Svara.I, Vyanjana.SA), listOf(Svara.U, Vyanjana.SA))

    private fun isIsusuktanta(stem: DerivationTerm) = stem.varnas.lastOrNull() in uk || stem.varnas.lastOrNull() == Vyanjana.TA || stem.varnas.takeLast(2) in isus || dev.panini.ashtadhyayi.vartika.adhyaya7.pada3.DoshaUpasankhyanamVartika.names(stem)

    private fun target(state: DerivationState): TaddhitaJunction? = state.taddhitaJunction()?.takeIf { it.affix.varnas == listOf(Vyanjana.TTHA, Svara.A) && isIsusuktanta(it.stem) }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.replaceWholeAffix(id = at.affix.id, varnas = listOf(Vyanjana.KA, Svara.A), sutra = sutra, policy = WholeAffixDesignationPolicy.Consume), "7.3.51 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
