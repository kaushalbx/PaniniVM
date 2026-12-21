package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.4.83 विदो लटो वा: वेद, विदतुः, विदुः, वेत्थ, विदथुः, विद, वेद, विद्व, विद्म beside वेत्ति, वित्तः, विदन्ति (Kāśikā). The latter are given first.
 */
object VidoLatoVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.4.83",
    text = "विदो लटो वा",
    hindiExplanation = "विद् (ज्ञाने) के बाद लट् के परस्मैपद प्रत्ययों को विकल्प से णल् आदि आदेश होते हैं: वेद, विदतुः, विदुः।",
    type = SutraType.VIBHASHA,
    chapter = 3,
    pada = 4,
    optional = true,
    kramaValue = 340083,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override val appliesByDefault = false

    private val replacements = mapOf(TingAffix.TIP to "णल्", TingAffix.TAS to "अतुस्", TingAffix.JHI to "उस्", TingAffix.SIP to "थल्",
        TingAffix.THAS to "अथुस्", TingAffix.THA to "अ", TingAffix.MIP to "णल्", TingAffix.VAS to "व", TingAffix.MAS to "म")

    private fun ending(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || context.effectiveContext.rupa.lakara != Lakara.LAT || context.effectiveContext.requestedSanadi.isNotEmpty()) return null
        if (context.terms.none { it.sourceDhatuId == "02.0059" }) return null
        return context.terms.last().takeIf { last -> replacements.keys.any(last::hasCurrentAffix) }
    }

    override fun matches(context: DerivationState) = ending(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val ending = requireNotNull(ending(context))
        val new = replacements.entries.single { ending.hasCurrentAffix(it.key) }.value
        val policy = if (new in setOf("णल्", "थल्")) WholeAffixDesignationPolicy.FreshUpadesha else WholeAffixDesignationPolicy.Consume
        return DerivationChange(context.replaceWholeAffix(ending.id, new.toVarnas(), sutra, policy, upadesha = new), "3.4.83 replaces ${ending.upadesha} with $new after विद्.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "3.4.83 declined: the ending stays.", applied = false))
}
