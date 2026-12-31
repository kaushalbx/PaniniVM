package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya7.pada3.verbalRoot
import dev.panini.ashtadhyayi.adhyaya6.pada4.yasutAfter
import dev.panini.derivation.isAshirling
import dev.panini.ashtadhyayi.adhyaya6.pada4.followingAffix
import dev.panini.ashtadhyayi.adhyaya6.pada4.isKngit
import dev.panini.ashtadhyayi.vakya.Karya
import dev.panini.ashtadhyayi.vakya.ParaNimitta
import dev.panini.ashtadhyayi.vakya.Sthana
import dev.panini.ashtadhyayi.vakya.Sthani
import dev.panini.ashtadhyayi.vakya.Vakya
import dev.panini.ashtadhyayi.vakya.VakyaSutra
import dev.panini.ashtadhyayi.vartika.adhyaya3.pada3.IkShtipauDhatuNirdesheVartika
import dev.panini.core.KrtAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.matchesAffix
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** An idit root (इदितो नुम् धातोः, 7.1.58) as the Dhātupāṭha gives it: its upadeśa ends in इँ. */
private fun iditRoot(dhatu: DerivationTerm): Boolean {
    val upadesha = dhatu.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } ?: dhatu.upadesha
    return dev.panini.ashtadhyayi.adhyaya7.pada1.IditoNumDhatohSutra.names(upadesha)
}

/**
 * 6.4.24: अनिदितां हल उपधायाः क्ङिति. A root that is not idit drops the nasal before its final consonant when a kit or ṅit
 * affix follows: ṅit श्ना (बध्नाति), kit क्त/क्त्वा (बद्ध, बद्ध्वा, स्रस्त, ध्वस्त, रक्त). An idit root keeps the नुम् of
 * 7.1.58 (नन्दित), and क्त्वा with इट् is not kit (1.2.18: स्रंसित्वा).
 *
 * Vārttika: `RanjerNauMrgaramaneVartika`.
 */
object AniditamNasalLopaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.24",
    text = "अनिदितां हल उपधायाः क्ङिति",
    hindiExplanation = "अनिदित् हलन्त धातु की उपधा के न् का क्ङित् परे लोप होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640024,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra, VakyaSutra {
    private val nasals: Set<Varna> = setOf(Vyanjana.NA, Vyanjana.NNA, Vyanjana.NYA, Vyanjana.NGA, Vyanjana.MA,
        Ayogavaha.ANUSVARA)

    /** The Kāśikā: अनिदितां हलन्तानाम् अङ्गानाम् उपधाया नकारस्य लोपो भवति किति ङिति च प्रत्यये परतः (न from 6.4.23). */
    override val vakya = Vakya(
        sthani = Sthani(Sthana.UPADHA, antya = Vyanjana.entries.toSet(), upadha = nasals, anidit = true),
        para = ParaNimitta(kngit = true),
        karya = Karya.LOPA,
        anuvrtti = "अङ्गस्य (6.4.1) न (6.4.23) अनिदितां हलः उपधायाः लोपः क्ङिति",
    )

    private fun nasalIndex(context: DerivationState): Int? {
        val root = context.verbalRoot() ?: return null
        val next = context.terms.getOrNull(context.terms.indexOf(root) + 1) ?: return null
        // A dropped णि still stands between the root and यक् (1.1.56): बन्ध्यते of बन्धयति.
        // So too before चङ् and the यासुट् of āśīrliṅ: अववञ्चत, पुंस्यात्.
        if ("6.4.51" in context.appliedSutras || "6.4.52" in context.appliedSutras) return null
        // Nor is the nasal of a noun the penult, whose lost ending stands there still (1.1.57): भाण्डयते.
        if ("6.4.155" in context.appliedSutras) return null
        if (root.varnas.size < 3 || iditRoot(root)) return null
        // The first म् of हम्म् is no न्: हम्म्यात्.
        if (root.varnas.last() == Vyanjana.MA) return null
        // The नुम् of 7.1.59 शे मुचादीनाम् is caused by the very ṅit श, so it does not fall to that affix: मुञ्चति.
        if ("7.1.59" in context.appliedSutras) return null
        if ("6.4.32" in root.establishedBySutras) return null
        // After श्नम् the root's own न् is gone by 6.4.23, though this rule does not see that work: भङ्क्तः.
        if ("6.4.23" in context.appliedSutras) return null
        // 6.4.31 स्कन्दिस्यन्दोः: before क्त्वा these two keep the nasal (स्कन्त्वा, स्यन्त्वा).
        if (isKtva(context, root) && dev.panini.ashtadhyayi.adhyaya6.pada4.KtviSkandisyandohSutra.keeps(root)) return null
        if (IkShtipauDhatuNirdesheVartika.isNameIk(next)) return null
        // 6.4.30 नाञ्चेः पूजायाम्: honouring, अञ्च् keeps its nasal (अञ्च्यात्).
        if (dev.panini.ashtadhyayi.adhyaya6.pada4.NancehPujayamSutra.keeps(root, context)) return null
        val kngit = next.matchesUpadesha("श्ना") || context.yasutAfter(root) != null && context.effectiveContext.isAshirling || context.followingAffix(root)?.let { context.isKngit(it.affix) } == true
        if (!kngit) return null
        return (root.varnas.size - 2).takeIf { root.varnas[it] in nasals && root.varnas.last() is Vyanjana }
    }

    // 6.4.32 जान्तनशां विभाषा: before क्त्वा a ज-final root keeps the nasal optionally (रङ्क्त्वा, रक्त्वा; भङ्क्त्वा,
    // भक्त्वा), and so does नश् with the नुम् of 7.1.60 (नंष्ट्वा, नष्ट्वा). The kept branch records 6.4.32 on the root, so a later pass cannot reopen the choice.
    override val hasAlternatives = true

    override fun matches(context: DerivationState) = nasalIndex(context) != null

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val root = requireNotNull(state.verbalRoot())
        val index = requireNotNull(nasalIndex(state))
        val drop = DerivationChange(state.replaceTermVarnaRange(root.id, index, 1, emptyList(), emptyMap(), sutra),
            "6.4.24 drops the penultimate nasal of the anidit root before a kit/ṅit affix.")
        if (!isKtva(state, root) || !dev.panini.ashtadhyayi.adhyaya6.pada4.JantanasamVibhashaSutra.mayKeep(root)) return listOf(drop)
        // The kept nasal is the upadeśa न (रन्जँ, भन्जोँ), which 8.3.24 and 8.4.58 bring to ङ् before क्: रङ्क्त्वा.
        val kept = state.retainTermVarna(root.id, index, root.varnas[index], "6.4.32")
            .let { if (root.varnas[index] == Vyanjana.NA) it else it.replaceTermVarna(root.id, index, listOf(Vyanjana.NA), "6.4.32") }
        val keep = DerivationChange(kept,
            "6.4.32 जान्तनशां विभाषा: the ज-final root or नश् keeps its nasal before क्त्वा (one option).")
        return listOf(keep, drop)
    }

    private fun isKtva(context: DerivationState, root: DerivationTerm) =
        context.followingAffix(root)?.affix?.matchesAffix(KrtAffix.KTVA) == true
}
