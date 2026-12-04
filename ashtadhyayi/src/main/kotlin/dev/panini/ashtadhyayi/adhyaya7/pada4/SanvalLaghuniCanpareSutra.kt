package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.SanadiAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAffix
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.isDirgha
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

internal fun DerivationState.hasCang(): Boolean = terms.any { it.upadesha == "चङ्" }

/** The root that carries णिच् before चङ्, or null when this is not a ṇyanta caṅ aorist. */
internal fun DerivationState.cangNicRoot(): DerivationTerm? {
    if (!hasCang()) return null
    val nicSeen = terms.any { it.matchesAffix(SanadiAffix.NIC) } ||
        droppedTerms.any { it.matchesAffix(SanadiAffix.NIC) }
    if (!nicSeen) return null
    return terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }
}

/** 1.4.10–11 laghu: a short vowel followed by at most one consonant before the next vowel. */
internal fun isLightRootSyllable(root: DerivationTerm): Boolean {
    val v = root.varnas
    val vowel = v.indexOfFirst { it is Svara }
    if (vowel < 0 || (v[vowel] as Svara).isDirgha || v[vowel] in setOf(Svara.E, Svara.AI, Svara.O, Svara.AU)) return false
    return v.size - vowel - 1 <= 1
}

/**
 * 7.4.1 णौ चङ्युपधाया ह्रस्वः: before णि followed by चङ्, the upadhā vowel of the aṅga is shortened (1.1.48 for the
 * एच्): कारि → करि (अचीकरत्), भावि → भवि (अबीभवत्), चोरि → चुरि (अचूचुरत्), पाठि → पठि (अपीपठत्).
 * 7.4.2 नाग्लोपिशास्वृदिताम् excepts शास् and the ऋदित् roots: अलुलोकत्, अशशासत्.
 */
object NauCangyUpadhayaHrasvahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.1", text = "णौ चङ्युपधाया ह्रस्वः",
    hindiExplanation = "चङ्परक णि परे होने पर अङ्ग की उपधा को ह्रस्व होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 4, optional = false, kramaValue = 740001,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
), DerivationSutra {
    private val short: Map<Varna, Varna> = mapOf(Svara.AA to Svara.A, Svara.II to Svara.I, Svara.UU to Svara.U,
        Svara.RR to Svara.R, Svara.E to Svara.I, Svara.AI to Svara.I, Svara.O to Svara.U, Svara.AU to Svara.U)

    private fun target(context: DerivationState): Pair<DerivationTerm, Int>? {
        if (sutra in context.appliedSutras || BhrajadiSutra.sutra in context.appliedSutras) return null
        val site = shorteningSite(context) ?: return null
        val upadesha = rootUpadeshaOf(site.first)
        if (upadesha.endsWith("ृँ") || upadesha == "शासुँ") return null // 7.4.2
        return site
    }

    /** The upadhā (or final ऐ/औ) that 7.4.1 would shorten, ignoring 7.4.2 and 7.4.3. */
    internal fun shorteningSite(context: DerivationState): Pair<DerivationTerm, Int>? {
        val root = context.cangNicRoot() ?: return null
        if (context.terms.none { it.matchesAffix(SanadiAffix.NIC) }) return null
        // The vṛddhi of 7.2.115–116 and the guṇa of 7.3.84–86 come first; this rule shortens their result.
        if (listOf(dev.panini.ashtadhyayi.adhyaya7.pada2.AcoNnitiSutra, dev.panini.ashtadhyayi.adhyaya7.pada2.AtaUpadhayahSutra,
                dev.panini.ashtadhyayi.adhyaya7.pada3.PugantalaghupadhasyaCaSutra,
                dev.panini.ashtadhyayi.adhyaya7.pada3.SarvadhatukardhadhatukayohSutra).any { it.matches(context) }) return null
        val v = root.varnas
        // A root ending in ऐ or औ before the vowel of णि is आय् or आव् (6.1.78): भावि → भवि (अबीभवत्).
        if (v.lastOrNull() in setOf(Svara.AI, Svara.AU)) return root to v.lastIndex
        if (v.size < 2 || v.last() !is Vyanjana) return null
        val index = v.size - 2
        return if (v[index] in short) root to index else null
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange = shorten(context, requireNotNull(target(context)), sutra)

    internal fun shorten(context: DerivationState, site: Pair<DerivationTerm, Int>, sutra: String): DerivationChange {
        val (root, index) = site
        if (root.varnas[index] in setOf(Svara.AI, Svara.AU)) return DerivationChange(
            context.replaceTermVarnaRange(root.id, index, 1,
                listOf(Svara.A, if (root.varnas[index] == Svara.AI) Vyanjana.YA else Vyanjana.VA), emptyMap(), sutra)
                .copy(stage = maxOf(context.stage, DerivationStage.ANGAKARYA)),
            "6.1.78 makes the final vṛddhi vowel आय्/आव् before णि, and 7.4.1 shortens its आ.",
        )
        return DerivationChange(
            context.replaceTermVarna(root.id, index, listOf(short.getValue(root.varnas[index])), sutra)
                .copy(stage = maxOf(context.stage, DerivationStage.ANGAKARYA)),
            "$sutra shortens the upadhā of the aṅga before णि followed by चङ्.",
        )
    }
}

internal fun rootUpadeshaOf(root: DerivationTerm): String =
    root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha

/**
 * 7.4.3 भ्राजभासभाषदीपजीवमीलपीडामन्यतरस्याम्: the 7.4.1 shortening is optional for these roots. For the ऋदित्
 * भ्राज् and भास्, which 7.4.2 would bar, the rule grants it: अबिभ्रजत् / अबभ्राजत्, अबीभसत् / अबभासत्. For the
 * others it may withhold it: अदिदीपत् / अदीदिपत्, अपिपीडत् / अपीपिडत्, अजिजीवत् / अजीजिवत्, अमिमीलत् / अमीमिलत्,
 * अबभाषत् / अबीभषत्. Taking the option shortens the first pair and keeps the others long; declining it leaves
 * 7.4.1 and 7.4.2 to act as usual.
 */
object BhrajadiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.3", text = "भ्राजभासभाषदीपजीवमीलपीडामन्यतरस्याम्",
    hindiExplanation = "भ्राज्, भास्, भाष्, दीप्, जीव्, मील् और पीड् की उपधा को चङ्परक णि में विकल्प से ह्रस्व होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 4, optional = true, kramaValue = 740003,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU, blocks = setOf("7.4.1"),
), DerivationSutra {
    private val rdit = setOf("भ्राजृँ", "टुभ्राजृँ", "भासृँ")
    private val others = setOf("भाषँ", "दीपीँ", "जीवँ", "मीलँ", "पीडँ")

    private fun site(context: DerivationState): Pair<DerivationTerm, Int>? {
        if (sutra in context.appliedSutras || NauCangyUpadhayaHrasvahSutra.sutra in context.appliedSutras) return null
        val site = NauCangyUpadhayaHrasvahSutra.shorteningSite(context) ?: return null
        return site.takeIf { rootUpadeshaOf(it.first) in rdit + others }
    }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val site = requireNotNull(site(context))
        if (rootUpadeshaOf(site.first) in rdit) return NauCangyUpadhayaHrasvahSutra.shorten(context, site, sutra)
        val root = site.first
        return DerivationChange(context.replaceTerm(root.id, root.copy(establishedBySutras = root.establishedBySutras + sutra)),
            "7.4.3 withholds the 7.4.1 shortening.")
    }
}

/**
 * 7.4.93 सन्वल्लघुनि चङ्परेऽनग्लोपे: when the root syllable after the abhyāsa is light, before चङ्-para णि, the
 * abhyāsa is treated as before सन्; so 7.4.79 सन्यतः turns its अ into इ: अचीकरत्, अपीपठत्, अबीभवत्.
 * No अक् of the aṅga may have been deleted (अनग्लोपे): कथ → अचकथत्.
 */
object SanvalLaghuniCanpareSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.93",
    text = "सन्वल्लघुनि चङ्परेऽनग्लोपे",
    hindiExplanation = "चङ्परक णि परे लघु धातु-अक्षर होने पर अभ्यास को सन्वत् कार्य होता है।",
    type = SutraType.ATIDESHA, chapter = 7, pada = 4, optional = false, kramaValue = 740093,
    role = SutraRole.Atidesha, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = sanvatAbhyasa(context)?.varnas?.let {
        it.size == 2 && it[1] == Svara.A
    } == true

    override fun apply(context: DerivationState): DerivationChange {
        val abhyasa = requireNotNull(sanvatAbhyasa(context))
        return DerivationChange(
            context.replaceTermVarna(abhyasa.id, 1, listOf(Svara.I), sutra),
            "7.4.93 makes the abhyāsa सन्वत्, and 7.4.79 सन्यतः gives इ for its अ.",
        )
    }
}

/** The finished abhyāsa (one consonant and one vowel) of a ṇyanta caṅ aorist whose root syllable is light. */
internal fun sanvatAbhyasa(context: DerivationState): DerivationTerm? {
    val root = context.cangNicRoot() ?: return null
    if (NauCangyUpadhayaHrasvahSutra.matches(context) || BhrajadiSutra.matches(context)) return null
    if ("6.4.48" in context.appliedSutras) return null // अग्लोप
    val abhyasa = context.terms.firstOrNull { it.id == "abhyasa" } ?: return null
    // Wait for 7.4.59–7.4.66 and 8.4.54 to leave one consonant and a short vowel.
    val v = abhyasa.varnas
    if (v.size != 2 || v[0] !is Vyanjana || v[1] !is Svara || (v[1] as Svara).isDirgha) return null
    if (v[0] in setOf(Vyanjana.KA, Vyanjana.KHA, Vyanjana.GA, Vyanjana.GHA, Vyanjana.HA)) return null
    return abhyasa.takeIf { isLightRootSyllable(root) }
}

/**
 * 7.4.94 दीर्घो लघोः: in the same context the light abhyāsa vowel is lengthened: चि → ची (अचीकरत्), चु → चू
 * (अचूचुरत्). Before a root-initial cluster the abhyāsa is heavy and stays short: अदुद्रवत्.
 */
object DirghoLaghohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.94", text = "दीर्घो लघोः",
    hindiExplanation = "सन्वद्भाव के विषय में लघु अभ्यास को दीर्घ होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 4, optional = false, kramaValue = 740094,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    private val long: Map<Varna, Varna> = mapOf(Svara.I to Svara.II, Svara.U to Svara.UU)

    private fun target(context: DerivationState): DerivationTerm? {
        if (SanvalLaghuniCanpareSutra.matches(context)) return null
        val abhyasa = sanvatAbhyasa(context) ?: return null
        val root = context.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        // The abhyāsa is light only when a single consonant begins the root.
        if (root.varnas.size >= 2 && root.varnas[0] is Vyanjana && root.varnas[1] is Vyanjana) return null
        return abhyasa.takeIf { it.varnas[1] in long }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val abhyasa = requireNotNull(target(context))
        return DerivationChange(
            context.replaceTermVarna(abhyasa.id, 1, listOf(long.getValue(abhyasa.varnas[1])), sutra),
            "7.4.94 lengthens the light abhyāsa vowel.",
        )
    }
}
