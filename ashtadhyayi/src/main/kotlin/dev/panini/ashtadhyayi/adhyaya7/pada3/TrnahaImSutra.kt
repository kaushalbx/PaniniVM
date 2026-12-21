package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.92 तृणह इम्: तृणेढि, तृणेक्षि, तृणेह्मि, अतृणेट्; but तृणहानि before a vowel and तृण्ढः before an apit affix (Kāśikā).
 * The इ of the augment stands after the अ of श्नम् and joins it by 6.1.87.
 */
object TrnahaImSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.92",
    text = "तृणह इम्",
    hindiExplanation = "श्नम् वाले तृह् को हलादि पित् सार्वधातुक परे इम् आगम होता है: तृणेढि, अतृणेट्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730092,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val rupa = context.effectiveContext.rupa
        val ending = context.terms.last().sourceTingAffix ?: return null
        if (ending !in setOf(TingAffix.TIP, TingAffix.SIP, TingAffix.MIP)) return null
        val pitHaladi = when (rupa.lakara) {
            Lakara.LAT -> true
            Lakara.LOT -> ending == TingAffix.TIP // हि is apit (3.4.87), and आनि begins with a vowel.
            Lakara.LANG -> ending != TingAffix.MIP // अम् (3.4.101)
            else -> false
        }
        return context.terms.firstOrNull { it.kind == TermKind.DHATU && it.sourceDhatuId == "07.0018" && it.varnas.size == 5 && it.varnas[3] == Svara.A }?.takeIf { pitHaladi }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, 3, listOf(Svara.E), sutra).copy(stage = maxOf(context.stage, DerivationStage.ANGAKARYA)),
            "7.3.92 puts इम् after the अ of श्नम्, and अ + इ is ए (6.1.87).")
    }
}
