package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** Vārttika on 4.3.60: जनकीय, परकीय. */
object JanaparayohKukCaVartika : TaddhitaAffixSutra(
    "vartika:4.3.60:jana-parayoh-kuk-ca", "जनपरयोः कुक् च",
    "जन और पर से तत्र भव अर्थ में ईय होता है और कुक् आगम होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("ईय"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("जन", "पर")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemGains(stem, Vyanjana.KA)
}
