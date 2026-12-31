package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 5.3.83 ठाजादावूर्ध्वं द्वितीयादचः: देविक, देविय, देविल, of one named देवदत्त.
 *
 * Vārttikas: `AnajadauVibhashaLopaVartika`, `CaturthadAcaUrdhvasyaLopaVartika`, `EkaksharapurvapadanamVartika`, `LopahPurvapadasyaVartika`, `VinapiPratyayenaVartika`.
 */
object ThajadavUrdhvamDvitiyadSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.83", text = "ठाजादावूर्ध्वं द्वितीयादचः",
    hindiExplanation = "ठ और अजादि प्रत्यय परे मनुष्यनाम के दूसरे स्वर के बाद का भाग लुप्त होता है।",
    type = SutraType.UTSARGA, chapter = 5, pada = 3, optional = false, kramaValue = 530083,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.148", "7.3.50", "7.3.51", "7.1.2", "6.1.87", "6.1.97", "6.1.101", "6.4.146"),
), DerivationSutra {
    /** The vowel after which the name is cut. */
    private fun nth(stem: DerivationTerm) = if (dev.panini.ashtadhyayi.vartika.adhyaya5.pada3.CaturthadAcaUrdhvasyaLopaVartika.names(stem)) 4 else 2

    private fun stem(state: DerivationState) = state.newTaddhita()?.takeIf { (stem, affix) -> affix.createdBySutra in PriyanamanOperations.taught && !affix.itProcessingPending &&
        !SevalasuparivishalaSutra.names(stem) && sutra !in state.appliedSutras && stem.keptBefore(nth(stem)) < stem.varnas.size }?.first

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange = requireNotNull(stem(context)).let { stem ->
        val kept = stem.keptBefore(nth(stem))
        val cut = context.deleteTermVarnas(stem.id, kept, stem.varnas.size - kept, sutra)
        // उवर्णाल्ल इलस्य च (vārttika): after उ, इलच् is only ल: भानुल.
        val affix = cut.terms.last()
        DerivationChange(if (affix.upadesha == "इलच्" && stem.varnas[kept - 1] == Svara.U) cut.deleteTermVarnas(affix.id, 0, 1, sutra) else cut, "5.3.83 elides what follows the second vowel of ${stem.surface}.")
    }
}
