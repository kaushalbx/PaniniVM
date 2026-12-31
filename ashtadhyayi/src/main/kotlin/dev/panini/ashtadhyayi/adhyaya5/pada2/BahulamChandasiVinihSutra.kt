package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 5.2.122 बहुलं छन्दसि: तेजस्विन् in the Veda, and वर्चस्वत् without it; by the vārttika आमयाविन् everywhere, with a long vowel.
 *
 * Vārttikas: `AshtramekhaladinamDirghatvamVartika`, `BaladUlahVartika`, `HimacCeluhVartika`, `HrdayacCaluhVartika`, `MarmanashCaVartika`, `ParvamarudbhyamTanVartika`, `PhalabarhabhyamInacVartika`, `ShitoshnatrprebhyahAlucVartika`, `ShrngavrndabhyamArakanVartika`, `VatatSamuheCaVartika`.
 */
object BahulamChandasiVinihSutra : TaddhitaAffixSutra(
    "5.2.122", "बहुलं छन्दसि",
    "वेद में विनि बहुल से होता है; वार्तिक से आमय से सर्वत्र, दीर्घ के साथ।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("विनिँ"), vibhasha = true, blocks = setOf("5.2.115"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("आमय") || state.says(DerivationalEnvironment.CHANDAS)
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = if (stem.isIn("आमय")) state.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(dev.panini.shiksha.Svara.AA), sutra) else state
}
