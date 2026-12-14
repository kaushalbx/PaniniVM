package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.*
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.*
import dev.panini.ashtadhyayi.vakya.*
import dev.panini.pratyahara.Pratyahara

private val notJhal = setOf<Varna>(Vyanjana.NA, Vyanjana.NNA, Vyanjana.NYA, Vyanjana.NGA, Vyanjana.MA,
    Vyanjana.YA, Vyanjana.VA, Vyanjana.RA, Vyanjana.LA)

/** The root before a झलादि kit or ṅit affix; the क्वि and nasal-initial cases of 6.4.19–21 are not modelled. */
private fun DerivationState.rootBeforeJhaladiKngit(): DerivationTerm? {
    val root = terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
    val next = followingAffix(root) ?: return null
    return root.takeIf { next.firstVarna is Vyanjana && next.firstVarna !in notJhal && isKngit(next.affix) }
}

private val jvaradi = setOf("ज्वरँ", "ञित्वराँ", "स्रिवुँ", "अवँ", "मवँ")
private fun DerivationTerm.isJvaradi() = sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } in jvaradi
private val chhVa = setOf<Varna>(Vyanjana.CHA, Vyanjana.VA)

/** 6.4.19 च्छ्वोः शूडनुनासिके च: च्छ् becomes श् and व् becomes ऊठ्: पृष्ट, द्यूत, स्यूत. */
object ChchhvohShudSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.19", text = "च्छ्वोः शूडनुनासिके च",
    hindiExplanation = "झलादि कित्-ङित् परे च्छ् को श् और व् को ऊठ् होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640019,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra, VakyaSutra {
    /** The Kāśikā: च्छ्वोः स्थाने यथासङ्ख्यं शूठ् ऊठ् इत्येतावादेशौ भवतः अनुनासिके क्वौ झलादौ च क्ङिति. Only the झलादि क्ङित् case is modelled. */
    override val vakya = Vakya(
        sthani = Sthani(Sthana.ANTYA, antya = chhVa),
        para = ParaNimitta(adi = Pratyahara.JHAL, kngit = true),
        karya = Karya.ADESHA,
        anuvrtti = "अङ्गस्य (6.4.1) च्छ्वोः शूठ् ऊठ् क्विझलोः क्ङिति (6.4.15)",
    )
    private val yan = mapOf<Varna, Vyanjana>(Svara.I to Vyanjana.YA, Svara.R to Vyanjana.RA)
    private val aVowels = setOf<Varna>(Svara.A, Svara.AA)
    private fun root(context: DerivationState) = context.rootBeforeJhaladiKngit()?.takeIf {
        val before = it.varnas.getOrNull(it.varnas.lastIndex - 1)
        // प्रच्छ् first takes the samprasāraṇa of 6.1.16, which must still see its च्छ्.
        !it.isJvaradi() && it.varnas != "प्रच्छ्".toVarnas() && ((it.varnas.last() == Vyanjana.CHA && before == Vyanjana.CA) ||
            (it.varnas.last() == Vyanjana.VA && (before in yan || before in aVowels))) }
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
        return DerivationChange(state.replaceTermVarna(root.id, at - 1, listOf(yan.getValue(root.varnas[at - 1])), "6.1.77"),
            "6.4.19 replaces the root's व् with ऊठ्; its vowel becomes यण् before that ऊ (6.1.77).")
    }
}

/** 6.4.20 ज्वरत्वरस्रिव्यविमवामुपधायाश्च: ऊठ् replaces both the व् and the penultimate: स्रूत, जूर्ति, ऊति. */
object JvaratvaraSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.20", text = "ज्वरत्वरस्रिव्यविमवामुपधायाश्च",
    hindiExplanation = "ज्वर्, त्वर्, स्रिव्, अव्, मव् के व् और उपधा दोनों को ऊठ् होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640020,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rootBeforeJhaladiKngit()?.takeIf { it.isJvaradi() && Vyanjana.VA in it.varnas }
    override fun matches(context: DerivationState) = root(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        val va = root.varnas.indexOf(Vyanjana.VA)
        // In ज्वर् and त्वर् the penultimate follows the व्; in स्रिव्, अव् and मव् it precedes (Kāśikā).
        val start = if (va == root.varnas.lastIndex) va - 1 else va
        return DerivationChange(context.replaceTermVarnaRange(root.id, start, 2, listOf(Svara.UU), emptyMap(), sutra),
            "6.4.20 replaces the व् and the penultimate with ऊठ्.")
    }
}

/** 6.4.21 राल्लोपः: after र् the छ् or व् is dropped: मूर्त, तूर्ण, धूर्ण. */
object RalLopahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.21", text = "राल्लोपः",
    hindiExplanation = "र् से परे छ् और व् का लोप होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640021,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra, VakyaSutra {
    /** The Kāśikā: रेफादुत्तरयोश्छ्वोर्लोपो भवति क्वौ झलादौ च क्ङिति. */
    override val vakya = Vakya(
        sthani = Sthani(Sthana.ANTYA, antya = chhVa, upadha = setOf(Vyanjana.RA)),
        para = ParaNimitta(adi = Pratyahara.JHAL, kngit = true),
        karya = Karya.LOPA,
        anuvrtti = "अङ्गस्य (6.4.1) रात् च्छ्वोः (6.4.19) लोपः क्विझलोः क्ङिति (6.4.15)",
    )
    private fun root(context: DerivationState) = context.rootBeforeJhaladiKngit()?.takeIf {
        it.varnas.last() in chhVa && it.varnas.getOrNull(it.varnas.lastIndex - 1) == Vyanjana.RA }
    override fun matches(context: DerivationState) = root(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, VakyaReader.sthanaIndex(vakya, root), 1, VakyaReader.result(vakya, root), emptyMap(), sutra),
            "6.4.21 drops the छ्/व् after र्.")
    }
}

/** 6.4.34 शास इदङ्हलोः: the upadhā आ of शास् becomes इ before अङ् or a हलादि kit/ṅit: शिष्टः, शिष्ट्वा. */
object ShasaIdangHaloh : Sutra<DerivationState, DerivationChange>(
    number = "6.4.34", text = "शास इदङ्हलोः",
    hindiExplanation = "अङ् अथवा हलादि कित्-ङित् परे शास् की उपधा को इकार होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640034,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        if (root.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } != "शासुँ") return null
        if (root.varnas.getOrNull(root.varnas.lastIndex - 1) != Svara.AA) return null
        val next = context.followingAffix(root) ?: return null
        return root.takeIf { next.firstVarna is Vyanjana && context.isKngit(next.affix) }
    }
    override fun matches(context: DerivationState) = root(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex - 1, listOf(Svara.I), sutra),
            "6.4.34 replaces the upadhā आ of शास् with इ.")
    }
}
