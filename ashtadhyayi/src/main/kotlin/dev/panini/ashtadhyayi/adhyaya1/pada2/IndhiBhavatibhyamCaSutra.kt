package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 1.2.6 इन्धिभवतिभ्यां च: बभूव, बभूविथ; ईधे. The vārttika श्रन्थिग्रन्थिदम्भिस्वञ्जीनामिति वक्तव्यम् adds four roots: श्रेथतुः, ग्रेथतुः, देभतुः, परिषस्वजे (Kāśikā); it is for the apit
 * endings, as इन्ध् is named for its conjunct.
 */
object IndhiBhavatibhyamCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.6",
    text = "इन्धिभवतिभ्यां च",
    hindiExplanation = "इन्ध् और भू के बाद लिट् कित् होता है; श्रन्थ्, ग्रन्थ्, दम्भ् और स्वञ्ज् के बाद भी (वार्त्तिक): श्रेथतुः।",
    type = SutraType.ATIDESHA,
    chapter = 1,
    pada = 2,
    optional = false,
    kramaValue = 120006,
    role = SutraRole.Atidesha,
    action = SutraAction.ATIDESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private val namedByVarttika = setOf("09.0046", "09.0048", "09.0049", "05.0026", "01.1131")

    private fun ending(context: DerivationState): DerivationTerm? {
        if (context.effectiveContext.rupa.lakara != Lakara.LIT) return null
        val ending = context.terms.lastOrNull { it.kind == TermKind.PRATYAYA } ?: return null
        val bhu = context.terms.any { it.kind == TermKind.DHATU && (it.matchesUpadesha("भू") || it.matchesUpadesha("इन्ध्")) }
        if (bhu) return ending.takeIf { !it.hasEffectiveMarker(ItMarker.KIT) }
        val varttika = context.terms.any { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId in namedByVarttika }
        return ending.takeIf { varttika && sutra !in it.establishedBySutras && it.sourceTingAffix !in setOf(null, TingAffix.TIP, TingAffix.SIP, TingAffix.MIP) }
    }

    override fun matches(context: DerivationState) = ending(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val ending = requireNotNull(ending(context))
        val bhu = context.terms.any { it.kind == TermKind.DHATU && (it.matchesUpadesha("भू") || it.matchesUpadesha("इन्ध्")) }
        return DerivationChange(context.replaceTerm(ending.id,
            // 1.2.5's mark carries the same status, which every rule about a kit लिट् ending reads.
            if (!bhu) ending.copy(establishedBySutras = ending.establishedBySutras + sutra + "1.2.5")
            else ending.copy(sthaniProps = SthaniProperties(upadesha = ending.sthaniProps?.upadesha ?: ending.upadesha,
                itMarkers = ending.sthaniProps?.itMarkers.orEmpty() + ItMarker.KIT))), "1.2.6 makes the लिट् ending kit.")
    }
}
