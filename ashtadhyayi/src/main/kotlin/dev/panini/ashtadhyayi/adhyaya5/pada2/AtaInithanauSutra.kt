package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.115 अत इनिठनौ: दण्डिन्, दण्डिक, दण्डवत्; not of one syllable (स्ववत्), nor of रस and the rest (5.2.95). */
object AtaInithanauSutra : TaddhitaAffixSutra(
    "5.2.115", "अत इनिठनौ",
    "अकारान्त से मत्वर्थ में इनि और ठन् होते हैं।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("इनिँ", "ठन्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.varnas.lastOrNull() == dev.panini.shiksha.Svara.A && stem.svaraCount() > 1 && !stem.inGana(177) &&
        // Beside these the Kāśikā gives मतुप् alone: फेनिल, फेनवत्.
        listOf(VatsamsabhyamKamabaleSutra, PhenadIlacCaSutra, LomadipamadipicchadibhyahSutra, PrajnashraddharcabhyoNahSutra,
            TapahsahasrabhyamViniiniSutra, ArshaadibhyoAcSutra).none { it.teaches(stem, state) }
}
