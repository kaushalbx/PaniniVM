package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 4.3.60 अन्तःपूर्वपदाट्ठञ्: आन्तर्वेश्मिक, आन्तर्गेहिक; and by the vārttikas on it सामानिक, आध्यात्मिक, आधिदैविक, आधिभौतिक, और्ध्वदेहिक, ऐहलौकिक. The अध्यात्मादि are an open list, so लोक (लौकिक) is among them.
 *
 * Vārttikas: `AjinantacCaVartika`, `JanaparayohKukCaVartika`, `MadhyashabdadIyahVartika`, `MadhyoMadhyamDinanVartika`, `ManmiyauCaVartika`, `MukhaparshvatasorIyahVartika`, `SthamnoLugVartika`, `UrdhvamdamacCaThanVartika`, `TadadeshCaVartika`.
 */
object AntahpurvapadatThanySutra : TaddhitaAffixSutra(
    "4.3.60", "अन्तःपूर्वपदाट्ठञ्",
    "अन्तर् पूर्वपद वाले अव्ययीभाव से तत्र भव अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अन्तर्वेश्म", "अन्तर्गेह", "समान", "अध्यात्म", "अधिदेव", "अधिभूत", "ऊर्ध्वदेह", "इहलोक", "परलोक", "लोक")
}
