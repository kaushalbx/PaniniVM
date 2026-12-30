package dev.panini.ashtadhyayi.adhyaya2.pada2

import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.GavashvaprabhrtiniCaSutra
import dev.panini.ashtadhyayi.adhyaya2.pada4.NaDadhipayaadiniSutra
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara

/** 2.2.32 द्वन्द्वे घि: पटुगुप्तौ, हरिहरौ: a word in short इ or उ comes first, unless a later sūtra puts another there (2.2.33, 2.2.34). */
object DvandveGhiSutra : SamasaVidhiSutra("2.2.32", "द्वन्द्वे घि",
    "द्वन्द्व में घिसंज्ञक शब्द पहले आता है।", setOf(SamasaType.DVANDVA), priority = 0) {
    private fun SamasaPada.isGhi() = varnas.lastOrNull().let { it == Svara.I || it == Svara.U } && upadesha != "सखि"

    /** The members in the order the sūtra asks for, of two given in the other one. अहोरात्र and the lists of 2.4.11 and 2.4.14 have an order of their own. */
    fun ordered(context: SamasaRuleContext): List<SamasaPada>? {
        if (context.samasaType != SamasaType.DVANDVA || context.padas.size != 2 || context.semanticRelations.any { it in custom } ||
            NaDadhipayaadiniSutra.matches(context) || GavashvaprabhrtiniCaSutra.matches(context) || context.purvaPada.upadesha == "अहन्") return null
        val (first, second) = context.padas
        val beginsWithVowelEndsInA = first.varnas.firstOrNull() is Svara && first.varnas.last() == Svara.A
        return listOf(second, first).takeIf { second.isGhi() && !first.isGhi() && !beginsWithVowelEndsInA && first.varnas.count { it is Svara } >= second.varnas.count { it is Svara } }
    }

    /** Gods and kin come as the usage has them (2.2.34 vā. अभ्यर्हितं पूर्वम्). */
    private val custom = setOf(SamasaSemanticRelation.DEVATA_COORDINATION, SamasaSemanticRelation.BLOOD_RELATION, SamasaSemanticRelation.STUDY_RELATION)

    override fun applies(context: SamasaRuleContext) = context.padas.first().isGhi() && context.padas.drop(1).any { !it.isGhi() }
}
