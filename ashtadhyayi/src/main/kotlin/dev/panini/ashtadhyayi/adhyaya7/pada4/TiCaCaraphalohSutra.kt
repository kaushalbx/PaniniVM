package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.4.89 ति च: the अ of चर् and फल् is उ before an affix in त्: चूर्तिः, प्रफुल्तिः, प्रफुल्ताः. */
object TiCaCaraphalohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.89", text = "ति च",
    hindiExplanation = "तकारादि प्रत्यय परे चर् और फल् के अ को उ होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 4, optional = false, kramaValue = 740089,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun root(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (root, affix) ->
        root.kind == TermKind.DHATU && root.id != "abhyasa" && root.sourceDhatuId in caraPhalIds && Svara.A in root.varnas &&
            affix.kind == TermKind.PRATYAYA && !affix.itProcessingPending && affix.varnas.firstOrNull() == Vyanjana.TA && affix.sourceTingAffix == null &&
            !dev.panini.ashtadhyayi.adhyaya7.pada2.ArdhadhatukasyedValadehSutra.matches(context) }?.first

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(root(context)).let { context.replaceTermVarna(it.id, it.varnas.indexOf(Svara.A), listOf(Svara.U), sutra) }, "7.4.89 puts उ for the अ of the root before त्.")
}
