package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.101 द्युप्रागपागुदक्प्रतीचो यत्: दिव्य, प्राच्य, उदीच्य, प्रतीच्य. */
object DyupragapagudakpraticoYatSutra : TaddhitaAffixSutra(
    "4.2.101", "द्युप्रागपागुदक्प्रतीचो यत्",
    "दिव्, प्राच्, अपाच्, उदच्, प्रत्यच् से शैषिक अर्थों में यत् होता है।",
    TaddhitaArtha.shaishika, listOf("यत्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("दिव्", "प्राच्", "अपाच्", "उदच्", "प्रत्यच्")

    /** प्राच्, अपाच्, उदच्, प्रत्यच् are अञ्चुँ after प्र, अप, उद्, प्रति; 6.4.138 and 6.4.139 look at that: उदीच्य, प्रतीच्य. */
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = upasargas[stem.surface]?.let { upasarga ->
        state.replaceTerm(stem.id, stem.copy(sourceDhatuId = ancu, purvapadaUpadesha = upasarga)) } ?: state

    private val upasargas = mapOf("उदच्" to "उद्", "प्रत्यच्" to "प्रति")
    private val ancu by lazy { dev.panini.dhatupatha.DhatuPatha.all.first { it.upadesha == "अन्चुँ" }.id }
}
