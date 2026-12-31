package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.63 पद्दन्नोमास्हृन्निशसन्यूषन्दोषन्यकञ्छकन्नुदन्नासञ्छस्प्रभृतिषु: from शस् on पाद may be पद्, दन्त दत्, नासिका नस्, मास मास्, हृदय हृद्, निशा निश्, असृज् असन्, यूष यूषन्, दोस् दोषन्, यकृत् यकन्, शकृत् शकन्, उदक उदन् and आस्य आसन्: पदा, दतः, हृदि.
 *
 * Vārttika: `NasNasikayahVartika`.
 */
object PaddannomashSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.63", text = "पद्दन्नोमास्हृन्निशसन्यूषन्दोषन्यकञ्छकन्नुदन्नासञ्छस्प्रभृतिषु",
    hindiExplanation = "शस् आदि विभक्तियों में पाद आदि को पद् आदि आदेश विकल्प से होते हैं।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610063,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.1.9", "7.1.12", "7.1.13", "7.3.102", "7.3.103", "7.3.105", "7.3.113", "7.3.116"),
), DerivationSutra {
    override val appliesByDefault = false

    private val forms = mapOf("पाद" to "पद्", "दन्त" to "दत्", "नासिका" to "नस्", "मास" to "मास्", "हृदय" to "हृद्", "निशा" to "निश्", "असृज्" to "असन्", "यूष" to "यूषन्", "दोस्" to "दोषन्",
        "यकृत्" to "यकन्", "शकृत्" to "शकन्", "उदक" to "उदन्", "आस्य" to "आसन्")

    private fun stem(context: DerivationState): DerivationTerm? {
        val sup = context.terms.lastOrNull()?.sourceSupAffix ?: return null
        if (sup.vibhakti == Vibhakti.PRATHAMA || sup.vibhakti == Vibhakti.DVITIYA && sup.vacana != Vacana.BAHUVACANA) return null
        return context.terms.singleOrNull { it !== context.terms.last() }?.takeIf { it.upadesha in forms && it.varnas == it.upadesha.toVarnas() }
    }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && stem(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(stem(context)).let { context.replaceTermVarnaRange(it.id, 0, it.varnas.size, forms.getValue(it.upadesha).toVarnas(), emptyMap(), sutra) }, "6.1.63 gives the stem its short form.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.1.63 declined.", applied = false))
}
