package dev.panini.ashtadhyayi.vartika.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/**
 * Vārttika on 4.4.128: of a month or a body, in the Veda, the affix may also go by लुक् (तपस्, नभस्, सहस्, मधु), or be अ (इष, ऊर्ज), इ (शुचि) or र (शुक्र).
 * What is left of मधु is मधु (4.4.129 उपसंख्यानात् लुक् च).
 */
object LugAkaraIkaraRephahVartika : TaddhitaAffixSutra(
    "vartika:4.4.128:lug-a-i-ra", "लुगकारेकाररेफाश्च वक्तव्याः",
    "वेद में मास और तनु के अर्थ में प्रत्यय का लुक्, अ, इ और र भी होते हैं।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("यत्"), blocks = setOf("5.2.94", "5.2.102", "5.2.103", "5.2.107", "5.2.115", "5.2.121", "5.2.122", "4.4.128", "4.4.129"), vibhasha = true,
) {
    private val shaped = mapOf("इष्" to "इष", "ऊर्ज्" to "ऊर्ज", "शुच्" to "शुचि")
    private val whole = setOf("तपस्", "नभस्", "सहस्", "मधु")
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.CHANDAS) && state.says(DerivationalEnvironment.MASA_TANU) && (stem.surface in shaped || stem.surface in whole)
    /** Of a month the affix of the sūtra is the usual one: नभस्य, and beside it नभस्. */
    override fun applyAll(state: DerivationState) = super.applyAll(state).let { all -> if (state.terms.singleOrNull()?.surface in whole) all.sortedBy { it.applied } else all }
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm): DerivationState {
        val bare = state.elideTaddhita(affix, sutra)
        return shaped[stem.surface]?.let { form -> bare.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, form.toVarnas(), emptyMap(), sutra) } ?: bare
    }
}
