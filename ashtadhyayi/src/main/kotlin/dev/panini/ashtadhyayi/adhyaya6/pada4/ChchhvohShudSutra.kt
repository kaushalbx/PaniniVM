package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.matchesAffix
import dev.panini.ashtadhyayi.vakya.Karya
import dev.panini.ashtadhyayi.vakya.ParaNimitta
import dev.panini.ashtadhyayi.vakya.Sthana
import dev.panini.ashtadhyayi.vakya.Sthani
import dev.panini.ashtadhyayi.vakya.Vakya
import dev.panini.ashtadhyayi.vakya.VakyaSutra
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 6.4.19 च्छ्वोः शूडनुनासिके च: च्छ् becomes श् and व् becomes ऊठ्: पृष्ट, द्यूत, स्यूत. */
object ChchhvohShudSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.19",
    text = "च्छ्वोः शूडनुनासिके च",
    hindiExplanation = "झलादि कित्-ङित् परे च्छ् को श् और व् को ऊठ् होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640019,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra, VakyaSutra {
    /** The Kāśikā: च्छ्वोः स्थाने यथासङ्ख्यं शूठ् ऊठ् इत्येतावादेशौ भवतः अनुनासिके क्वौ झलादौ च क्ङिति. A nasal-initial affix is read by [rootBeforeAnunasikaKviJhal]: प्रश्न, विश्न. */
    override val vakya = Vakya(
        sthani = Sthani(Sthana.ANTYA, antya = chhVa),
        para = ParaNimitta(adi = Pratyahara.JHAL, kngit = true, kvi = true, anunasika = true),
        karya = Karya.ADESHA,
        anuvrtti = "अङ्गस्य (6.4.1) च्छ्वोः शूठ् ऊठ् क्विझलोः क्ङिति (6.4.15)",
    )
    private val yan = mapOf<Varna, Vyanjana>(Svara.I to Vyanjana.YA, Svara.II to Vyanjana.YA, Svara.R to Vyanjana.RA)
    /** तेव् + ति is तयूति, पिन्व् + ति पिनूति: the ऊठ् stands also after ए (6.1.78) or a consonant; after र् 6.4.21 drops the व्. */
    private fun other(before: Varna?) = before == Svara.E || before is Vyanjana && before != Vyanjana.RA
    private val aVowels = setOf<Varna>(Svara.A, Svara.AA)
    private fun root(context: DerivationState) = context.rootBeforeAnunasikaKviJhal()?.takeIf {
        val before = it.varnas.getOrNull(it.varnas.lastIndex - 1)
        // प्रच्छ् first takes the samprasāraṇa of 6.1.16, which must still see its च्छ्; before नङ् it takes none.
        !it.isJvaradi() && (it.varnas != "प्रच्छ्".toVarnas() || context.terms.any { term -> term.matchesAffix(dev.panini.core.KrtAffix.NANG) }) && ((it.varnas.last() == Vyanjana.CHA && before == Vyanjana.CA) ||
            (it.varnas.last() == Vyanjana.VA && (before in yan || before in aVowels || other(before)))) }
    override fun matches(context: DerivationState) = root(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        val at = root.varnas.lastIndex
        if (root.varnas.last() == Vyanjana.CHA) return DerivationChange(
            context.replaceTermVarnaRange(root.id, at - 1, 2, listOf(Vyanjana.SHA), mapOf(0 to 1), sutra),
            "6.4.19 replaces the root's च्छ् with श्.")
        // After अ or आ the ऊठ् and that vowel become औ by 6.1.89 एत्येधत्यूठ्सु: धाव् + क्त gives धौत.
        if (root.varnas[at - 1] in aVowels) return DerivationChange(
            context.replaceTermVarna(root.id, at, listOf(Svara.UU), sutra)
                .replaceTermVarnaRange(root.id, at - 1, 2, listOf(Svara.AU), mapOf(0 to 0), "6.1.89"),
            "6.4.19 replaces the root's व् with ऊठ्, and 6.1.89 makes it औ with the preceding अ.")
        // The ऊठ् meets the root's own vowel at once, which becomes यण् by 6.1.77.
        val state = context.replaceTermVarna(root.id, at, listOf(Svara.UU), sutra)
        if (root.varnas[at - 1] is Vyanjana) return DerivationChange(state, "6.4.19 replaces the root's व् with ऊठ्.")
        if (root.varnas[at - 1] == Svara.E) return DerivationChange(state.replaceTermVarna(root.id, at - 1, listOf(Svara.A, Vyanjana.YA), "6.1.78"),
            "6.4.19 replaces the root's व् with ऊठ्, and its ए becomes अय् before that ऊ (6.1.78).")
        return DerivationChange(state.replaceTermVarna(root.id, at - 1, listOf(yan.getValue(root.varnas[at - 1])), "6.1.77"),
            "6.4.19 replaces the root's व् with ऊठ्; its vowel becomes यण् before that ऊ (6.1.77).")
    }
}
