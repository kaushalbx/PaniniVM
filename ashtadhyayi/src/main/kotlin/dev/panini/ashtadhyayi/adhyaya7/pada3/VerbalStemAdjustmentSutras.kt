package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.derivation.*
import dev.panini.ashtadhyayi.adhyaya6.pada4.followingAffix
import dev.panini.ashtadhyayi.adhyaya6.pada4.isKngit
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.toDevanagari
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.*
import dev.panini.ashtadhyayi.vakya.*

private fun DerivationState.verbalRoot(): DerivationTerm? =
    terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }

/**
 * 6.4.24: अनिदितां हल उपधायाः क्ङिति. A root that is not idit drops the nasal before its final consonant when a kit or ṅit
 * affix follows: ṅit श्ना (बध्नाति), kit क्त/क्त्वा (बद्ध, बद्ध्वा, स्रस्त, ध्वस्त, रक्त). An idit root keeps the नुम् of
 * 7.1.58 (नन्दित), and क्त्वा with इट् is not kit (1.2.18: स्रंसित्वा).
 */
object AniditamNasalLopaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.24", text = "अनिदितां हल उपधायाः क्ङिति",
    hindiExplanation = "अनिदित् हलन्त धातु की उपधा के न् का क्ङित् परे लोप होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false,
    kramaValue = 640024, role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra, VakyaSutra {
    private val nasals: Set<Varna> = setOf(Vyanjana.NA, Vyanjana.NNA, Vyanjana.NYA, Vyanjana.NGA, Vyanjana.MA,
        dev.panini.shiksha.Ayogavaha.ANUSVARA)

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
        if (next.upadesha == "यक्" && "6.4.51" in context.appliedSutras) return null
        if (root.varnas.size < 3 || iditRoot(root)) return null
        // The नुम् of 7.1.59 शे मुचादीनाम् is caused by the very ṅit श, so it does not fall to that affix: मुञ्चति.
        if ("7.1.59" in context.appliedSutras) return null
        if ("6.4.32" in root.establishedBySutras) return null
        // 6.4.31 स्कन्दिस्यन्दोः: before क्त्वा these two keep the nasal (स्कन्त्वा, स्यन्त्वा).
        if (isKtva(context, root) && root.varnas.toDevanagari() in setOf("स्कन्द्", "स्यन्द्")) return null
        if (dev.panini.ashtadhyayi.vartika.IkShtipauDhatuNirdesheVartika.isNameIk(next)) return null
        val kngit = next.matchesUpadesha("श्ना") || context.followingAffix(root)?.let { context.isKngit(it.affix) } == true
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
        val nash = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } == "णशँ"
        if (!isKtva(state, root) || (root.varnas.last() != Vyanjana.JA && !nash)) return listOf(drop)
        // The kept nasal is the upadeśa न (रन्जँ, भन्जोँ), which 8.3.24 and 8.4.58 bring to ङ् before क्: रङ्क्त्वा.
        val kept = state.retainTermVarna(root.id, index, root.varnas[index], "6.4.32")
            .let { if (root.varnas[index] == Vyanjana.NA) it else it.replaceTermVarna(root.id, index, listOf(Vyanjana.NA), "6.4.32") }
        val keep = DerivationChange(kept,
            "6.4.32 जान्तनशां विभाषा: the ज-final root or नश् keeps its nasal before क्त्वा (one option).")
        return listOf(keep, drop)
    }

    private fun isKtva(context: DerivationState, root: DerivationTerm) =
        context.followingAffix(root)?.affix?.matchesAffix(dev.panini.core.KrtAffix.KTVA) == true
}

/** 8.2.32: दादेर्धातोर्घः. A द-initial root's final ह् becomes घ् before झल्: दोग्धि, दहति stays. */
object DaderDhatorGhahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.32", text = "दादेर्धातोर्घः",
    hindiExplanation = "दकारादि धातु के ह् को झल् परे घ् होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false,
    kramaValue = 820032, role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
    stage = dev.panini.sutra.SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val root = context.verbalRoot() ?: return false
        val next = context.terms.getOrNull(context.terms.indexOf(root) + 1) ?: return false
        return root.varnas.firstOrNull() == Vyanjana.DA && root.varnas.lastOrNull() == Vyanjana.HA &&
            next.varnas.firstOrNull() in setOf(Vyanjana.TA, Vyanjana.THA, Vyanjana.SA, Vyanjana.DHA)
    }

    // 8.2.33 वा द्रुहमुहष्णुहष्णिहाम्: द्रुह् may instead take the ढ् of 8.2.31 (द्रोग्धा, द्रोढा).
    override val hasAlternatives = true

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val root = requireNotNull(state.verbalRoot())
        val gha = DerivationChange(state.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.GHA), sutra),
            "8.2.32 replaces the final ह् of a द-initial root with घ् before झल्.")
        val upadesha = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha
        if (upadesha != "द्रुहँ") return listOf(gha)
        return listOf(gha, DerivationChange(state.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.DDHA), "8.2.33"),
            "8.2.33 वा द्रुहमुहष्णुहष्णिहाम्: the final ह् of द्रुह् becomes ढ् (the other option)."))
    }
}

/** 7.3.93: ब्रुव ईट्. ब्रू adds ईट् to a हलादि pit सार्वधातुक: ब्रवीति. */
object BruvaItSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.93", text = "ब्रुव ईट्",
    hindiExplanation = "ब्रू से परे हलादि पित् सार्वधातुक को ईट् होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 3, optional = false,
    kramaValue = 730093, role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DHATU,
), DerivationSutra {
    private fun target(context: DerivationState): DerivationTerm? {
        val root = context.verbalRoot() ?: return null
        if (root.varnas.take(2) != listOf(Vyanjana.BA, Vyanjana.RA)) return null
        if (root.varnas.getOrNull(2) !in setOf(Svara.UU, Svara.O)) return null
        val next = context.terms.getOrNull(context.terms.indexOf(root) + 1) ?: return null
        // पित्: the हि that replaces सिप् is apit (3.4.87), so ब्रूहि takes no ईट्.
        return next.takeIf { term -> listOf("तिप्", "सिप्", "मिप्").any(term::matchesUpadesha) &&
            term.hasEffectiveMarker(dev.panini.core.ItMarker.P) && term.varnas.firstOrNull() is Vyanjana }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val affix = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(affix.id, 0, listOf(Svara.II, affix.varnas.first()), sutra),
            "7.3.93 adds ईट् to the हलादि pit ending after ब्रू.")
    }
}

/**
 * 8.2.37 एकाचो बशो भष् झषन्तस्य स्ध्वोः: a monosyllabic root beginning with बश् (ब ग ड द) and ending in झष् takes the
 * corresponding भष् (भ घ ढ ध) initially before स् or ध्व, and at the end of the pada (च): धोक्षि, धुग्ध्वे, अधोक्, भोत्स्यति.
 * A final ह counts, being झष् by 8.2.31/8.2.32 in these very contexts.
 */
object EkacoBashoBhashSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.37", text = "एकाचो बशो भष् झषन्तस्य स्ध्वोः",
    hindiExplanation = "झषन्त एकाच् धातु के बश् को सकार, ध्व परे अथवा पदान्त में भष् होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false,
    kramaValue = 820037, role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
), DerivationSutra {
    private val bhash: Map<Varna, Varna> = mapOf(Vyanjana.BA to Vyanjana.BHA, Vyanjana.GA to Vyanjana.GHA,
        Vyanjana.DDA to Vyanjana.DDHA, Vyanjana.DA to Vyanjana.DHA)
    private val jhashFinal: Set<Varna> = setOf(Vyanjana.JHA, Vyanjana.BHA, Vyanjana.GHA, Vyanjana.DDHA, Vyanjana.DHA, Vyanjana.HA)

    override fun matches(context: DerivationState): Boolean {
        val root = context.verbalRoot() ?: return false
        if (root.varnas.count { it is Svara } != 1 || root.varnas.firstOrNull() !in bhash.keys ||
            root.varnas.lastOrNull() !in jhashFinal) return false
        val rest = context.terms.drop(context.terms.indexOf(root) + 1).flatMap { it.varnas }
        return rest.isEmpty() || rest.first() == Vyanjana.SA || (rest.first() == Vyanjana.DHA && rest.getOrNull(1) == Vyanjana.VA)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.verbalRoot())
        return DerivationChange(context.replaceTermVarna(root.id, 0, listOf(bhash.getValue(root.varnas.first())), sutra),
            "8.2.37 replaces the initial बश् of the झषन्त monosyllabic root with भष्.")
    }
}

/**
 * 8.2.31 हो ढः: a root's final ह् becomes ढ् before झल् or at the end of the pada: लेढि, लीढः, अलेट्. 8.2.32 (दादि
 * roots: दोग्धि) and 8.2.34 नहो धः are its exceptions; for द्रुह्, मुह्, ष्णुह्, ष्णिह् 8.2.33 makes घ् an alternative,
 * and ढ् is the form given here.
 */
object HoDhahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.31", text = "हो ढः",
    hindiExplanation = "झल् परे अथवा पदान्त में हकार को ढकार होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false,
    kramaValue = 820031, role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
    stage = dev.panini.sutra.SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val root = context.verbalRoot() ?: return false
        if (root.varnas.lastOrNull() != Vyanjana.HA || root.varnas.firstOrNull() == Vyanjana.DA) return false
        if (root.varnas.size >= 3 && root.varnas.take(2) == listOf(Vyanjana.NA, Svara.A) && root.varnas.size == 3) return false // नह्
        val next = context.terms.drop(context.terms.indexOf(root) + 1).flatMap { it.varnas }.firstOrNull()
        return next == null || (next is Vyanjana && dev.panini.ashtadhyayi.Ashtadhyayi.pratyaharaEngine.contains(
            dev.panini.pratyahara.Pratyahara.JHAL, next))
    }

    // 8.2.33 वा द्रुहमुहष्णुहष्णिहाम्: for these four roots घ् is the other option (Kāśikā: द्रोग्धा/द्रोढा, मुग्धः/मूढः).
    override val hasAlternatives = true

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val root = requireNotNull(state.verbalRoot())
        val dha = DerivationChange(state.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.DDHA), sutra),
            "8.2.31 replaces the root's final ह् with ढ् before झल् or at the end of the pada.")
        val upadesha = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha
        if (upadesha !in setOf("द्रुहँ", "मुहँ", "ष्णुहँ", "ष्णिहँ")) return listOf(dha)
        return listOf(dha, DerivationChange(state.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.GHA), "8.2.33"),
            "8.2.33 वा द्रुहमुहष्णुहष्णिहाम्: the final ह् of this root becomes घ् (the other option)."))
    }
}

/** An idit root (इदितो नुम् धातोः, 7.1.58) as the Dhātupāṭha gives it: its upadeśa ends in इँ. */
private fun iditRoot(dhatu: DerivationTerm): Boolean {
    val upadesha = dhatu.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: dhatu.upadesha
    return upadesha.endsWith("िँ")
}

/** 8.2.34 नहो धः: the final ह् of नह् becomes ध् before झल् or at the end of the pada: नद्धः, उपानत्. */
object NahoDhahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.34", text = "नहो धः",
    hindiExplanation = "झल् परे अथवा पदान्त में नह् धातु के हकार को धकार होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false,
    kramaValue = 820034, role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
    stage = dev.panini.sutra.SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val root = context.verbalRoot() ?: return false
        if (root.varnas != listOf(Vyanjana.NA, Svara.A, Vyanjana.HA)) return false
        val next = context.terms.drop(context.terms.indexOf(root) + 1).flatMap { it.varnas }.firstOrNull()
        return next == null || (next is Vyanjana && dev.panini.ashtadhyayi.Ashtadhyayi.pratyaharaEngine.contains(
            dev.panini.pratyahara.Pratyahara.JHAL, next))
    }

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.verbalRoot())
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.DHA), sutra),
            "8.2.34 replaces the final ह् of नह् with ध्.")
    }
}
