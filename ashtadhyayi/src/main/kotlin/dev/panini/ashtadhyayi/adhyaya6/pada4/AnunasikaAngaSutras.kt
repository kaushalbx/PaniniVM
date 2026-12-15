package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.core.ItMarker
import dev.panini.core.Lakara
import dev.panini.core.LopaType
import dev.panini.core.Purusha
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAffix
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType
import dev.panini.ashtadhyayi.vakya.Karya
import dev.panini.ashtadhyayi.vakya.ParaNimitta
import dev.panini.ashtadhyayi.vakya.Sthana
import dev.panini.ashtadhyayi.vakya.Sthani
import dev.panini.ashtadhyayi.vakya.Vakya
import dev.panini.ashtadhyayi.vakya.VakyaReader
import dev.panini.ashtadhyayi.vakya.VakyaSutra

private fun DerivationState.verbalRoot(): DerivationTerm? =
    terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }

/** The first sound heard after the root (an इट् augment counts) and the affix that carries kit/ṅit status. */
internal data class FollowingAffix(val firstVarna: Varna, val affix: DerivationTerm)

internal fun DerivationState.followingAffix(root: DerivationTerm): FollowingAffix? {
    // 1.1.63 न लुमताङ्गस्य: an affix elided by luk, ślu or lup does not stand between the root and what follows
    // (हन् + [शप्] + अन्ति is घ्नन्ति). Any other term without sounds is not yet formed, so nothing is decided.
    if (terms.any { it.upadesha == "शप्" && it.varnas.isNotEmpty() } &&
        (dev.panini.ashtadhyayi.adhyaya2.pada4.AdiprabhritibhyahShapahSutra.matches(this) ||
            dev.panini.ashtadhyayi.adhyaya2.pada4.JuhotyadibhyahShluhSutra.matches(this))) return null
    val after = terms.drop(terms.indexOf(root) + 1)
        .filterNot { it.varnas.isEmpty() && it.deletionType in setOf(LopaType.LUK, LopaType.SHLU, LopaType.LUP) }
    // The affix itself must follow the root: only an इट् augment may stand between (जग्मिव). A णिच् or vikaraṇa
    // in between is the following affix, and the tiṅ ending after it is not (गमयति, गच्छति).
    val augments = after.takeWhile { it.kind == TermKind.AGAMA }
    val affix = after.drop(augments.size).firstOrNull()
        ?.takeIf { it.kind == TermKind.PRATYAYA && it.varnas.isNotEmpty() } ?: return null
    // A lakāra not yet replaced by its tiṅ (3.4.77 ff.) is a placeholder, not the affix the aṅga meets (अभविष्यत्).
    if (affix.upadesha in lakaraUpadeshas) return null
    val first = (augments + affix).firstNotNullOfOrNull { it.varnas.firstOrNull() } ?: return null
    // The aṅga is read against the ending that will stand: a tiṅ झ always becomes अन्त्/अत् (7.1.3–5), and the
    // लिट् endings are replaced by 3.4.81–82 (तस् → अतुस्, झि → उस्, त → एश्).
    if (affix.sourceTingAffix != null && first == Vyanjana.JHA) return null
    // Nor is a tiṅ ending read as the root's neighbour before the vikaraṇa (3.1.68 ff.) or स्य/तास् (3.1.33) or च्लि
    // (3.1.43) has been placed: गम् + शप् + तस् is गच्छतः, not गतः.
    if (affix.sourceTingAffix != null && effectiveContext.rupa.lakara != Lakara.LIT &&
        appliedSutras.none { it in tinVikaranaSutras }) return null
    if (effectiveContext.rupa.lakara == Lakara.LIT && affix.upadesha in rawLitEndings &&
        "3.4.81" !in appliedSutras && "3.4.82" !in appliedSutras) return null
    return FollowingAffix(first, affix)
}

/**
 * क्ङिति: the affix is kit or ṅit itself, kit by 1.2.5 (an apit लिट् ending after a non-cluster-final root), or
 * ṅit by 1.2.4 सार्वधातुकमपित् (an apit sārvadhātuka). The लोट् first-person endings take the pit आट् (3.4.92).
 */
internal fun DerivationState.isKngit(affix: DerivationTerm): Boolean {
    // 1.2.18 न क्त्वा सेट्: क्त्वा with इट् is not kit (खनित्वा, जनित्वा), save for the roots 1.2.7–8 make kit again
    // (रुदित्वा, गृहीत्वा, उदित्वा).
    // The इट् counts even once sandhi has merged it with the root (श्वे + इ → श्वयि): it was the affix's āgama.
    if (affix.matchesAffix(dev.panini.core.KrtAffix.KTVA) &&
        allEffectiveTerms.any { it.id == "it-agama" && it.augmentTargetId == affix.id } &&
        verbalRoot()?.let { root -> root.varnas.toDevanagari() in ktvaKitRoots ||
            // After samprasāraṇa the root is still the one 1.2.7–8 name (वद् → उद्, ग्रह् → गृह्).
            root.sourceDhatuId?.let { id -> dev.panini.dhatupatha.DhatuPatha.find(id)?.sourceSurface } in ktvaKitRoots } != true) return false
    if (affix.hasEffectiveMarker(ItMarker.KIT) || affix.hasEffectiveMarker(ItMarker.NGIT)) return true
    if ("1.2.5" in affix.establishedBySutras) return true
    val rupa = effectiveContext.rupa
    if (rupa.lakara == Lakara.LOT && rupa.purusha == Purusha.UTTAMA) return false
    // 3.4.115 लिट् च: a लिट् ending is ārdhadhātuka, so 1.2.4 never reaches it (थल् stays pit: जघन्थ).
    if (rupa.lakara == Lakara.LIT) return false
    // 3.4.113 तिङ्शित्सार्वधातुकम्: only a tiṅ or a śit affix is sārvadhātuka; a term that carries स्य or णिच् is not,
    // whatever it has since merged with (गमिष्यन्ति, गमयति).
    val ownUpadesha = affix.sthaniProps?.upadesha ?: affix.upadesha
    val tinOrShit = (affix.sourceTingAffix != null && affix.upadesha !in setOf("स्य", "तास्", "सिच्", "शप्")) ||
        ownUpadesha.startsWith("श")
    val sarvadhatuka = tinOrShit && samjnas.any { it.targetId == affix.id && it.samjna == Samjna.SARVADHATUKA }
    return sarvadhatuka && !affix.hasEffectiveMarker(ItMarker.P)
}

/** 1.2.7 मृडमृदगुधकुषक्लिशवदवसः क्त्वा and 1.2.8 रुदविदमुषग्रहिस्वपिप्रच्छः संश्च: क्त्वा stays kit after these. */
private val ktvaKitRoots = setOf("मृड्", "मृद्", "गुध्", "कुष्", "क्लिश्", "वद्", "वस्",
    "रुद्", "विद्", "मुष्", "ग्रह्", "स्वप्", "प्रच्छ्")

private val tinVikaranaSutras =setOf("3.1.68", "3.1.69", "3.1.73", "3.1.77", "3.1.78", "3.1.79", "3.1.81", "3.1.33", "3.1.43")
private val lakaraUpadeshas = setOf("लट्", "लिट्", "लुट्", "लृट्", "लेट्", "लोट्", "लङ्", "लिङ्", "लुङ्", "लृङ्")
private val rawLitEndings = setOf("तिप्", "तस्", "झि", "सिप्", "थस्", "थ", "मिप्", "त", "झ")

private fun isJhal(varna: Varna) = varna is Vyanjana && Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.JHAL, varna)

/**
 * 6.4.37 अनुदात्तोपदेशवनतितनोत्यादीनामनुनासिकलोपो झलि क्ङिति: the final nasal of the anudāttopadeśa roots that end
 * in one (the Kāśikā's यम्, रम्, नम्, गम्, हन्, मन्), of वन् (वनति) and of the तनादि roots is lost before a झलादि
 * kit/ṅit affix: हतः, गतः, मतिः.
 */
object AnudattopadeshaAnunasikaLopaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.37", text = "अनुदात्तोपदेशवनतितनोत्यादीनामनुनासिकलोपो झलि क्ङिति",
    hindiExplanation = "अनुदात्तोपदेश, वन् तथा तनादि धातुओं के अनुनासिक का झलादि कित्-ङित् प्रत्यय परे लोप होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640037,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra, VakyaSutra {
    private val roots = setOf(
        "यमँ", "रमँ", "रमुँ", "णमँ", "गमॢँ", "हनँ", "मनँ",          // anudāttopadeśa, nasal-final
        "वनँ",                                                       // वनति
        "तनुँ", "षणुँ", "क्षणुँ", "क्षिणुँ", "ऋणुँ", "तृणुँ", "घृणुँ", "वनुँ", "मनुँ", // तनोत्यादि
    )
    // A kṛdanta request names the root without its anubandhas; every homonym of these is in the list above.
    private val plainRoots = setOf("यम्", "रम्", "नम्", "गम्", "हन्", "मन्", "वन्", "तन्", "क्षण्", "क्षिण्", "ऋण्", "तृण्", "घृण्")

    /** The Kāśikā: अनुदात्तोपदेशानां वनतेस्तनोत्यादीनां च अनुनासिकलोपो भवति झलादौ किति ङिति प्रत्यये (अङ्गस्य 6.4.1; 1.1.52 places it on the final sound). */
    override val vakya = Vakya(
        sthani = Sthani(Sthana.ANTYA, dhatuUpadeshas = roots + plainRoots, antya = setOf(Vyanjana.NA, Vyanjana.MA, Vyanjana.NNA)),
        para = ParaNimitta(adi = Pratyahara.JHAL, kngit = true),
        karya = Karya.LOPA,
        anuvrtti = "अङ्गस्य (6.4.1) अनुदात्तोपदेशवनतितनोत्यादीनाम् अनुनासिकस्य लोपः झलि क्ङिति",
    )

    override fun matches(context: DerivationState): Boolean {
        val root = context.verbalRoot() ?: return false
        // हन् before हि is 6.4.36's own occasion (जहि), which 6.4.37 would otherwise always take.
        if (HanterJahSutra.matches(context) || "6.4.36" in context.appliedSutras) return false
        if (sutra in context.appliedSutras || JanaSanaKhanamSanjhaloSutra.matches(context) || "6.4.42" in context.appliedSutras) return false
        if ((root.upadesha !in roots && root.upadesha !in plainRoots) || root.varnas.lastOrNull() !in setOf(Vyanjana.NA, Vyanjana.MA, Vyanjana.NNA)) return false
        val following = context.followingAffix(root) ?: return false
        return isJhal(following.firstVarna) && context.isKngit(following.affix)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.verbalRoot())
        return DerivationChange(context.deleteTermVarnas(root.id, VakyaReader.sthanaIndex(vakya, root), 1, sutra),
            "6.4.37 drops the root's final nasal before a झलादि kit/ṅit affix.")
    }
}

/**
 * 6.4.98 गमहनजनखनघसां लोपः क्ङित्यनङि: the upadhā अ of गम्, हन्, जन्, खन् and घस् is lost before an अजादि (अचि
 * continues) kit/ṅit affix other than अङ्: जग्मतुः, घ्नन्ति, जज्ञे, चख्नतुः.
 */
object DamshaSanjaSvanjamShapiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.25", text = "दंशसञ्जस्वञ्जां शपि",
    hindiExplanation = "दंश्, सञ्ज्, स्वञ्ज् की उपधा के नकार का शप् परे लोप होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640025,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra, VakyaSutra {
    private val roots = setOf("दन्शँ", "षञ्जँ", "ष्वञ्जँ", "दंश्", "सञ्ज्", "स्वञ्ज्")
    private val nasals: Set<Varna> = setOf(Vyanjana.NA, Vyanjana.NYA, dev.panini.shiksha.Ayogavaha.ANUSVARA)

    /** The Kāśikā: दंश सञ्ज स्वञ्ज इत्येतेषाम् अङ्गानाम् उपधाया नकारस्य लोपो भवति शपि परतः (न and लोपः from 6.4.23–24). */
    override val vakya = Vakya(
        sthani = Sthani(Sthana.UPADHA, dhatuUpadeshas = roots, upadha = nasals),
        para = ParaNimitta(orAffixes = setOf("शप्")),
        karya = Karya.LOPA,
        anuvrtti = "अङ्गस्य (6.4.1) न (6.4.23) उपधायाः लोपः (6.4.24) दंशसञ्जस्वञ्जां शपि",
    )

    override fun matches(context: DerivationState): Boolean {
        val root = context.verbalRoot() ?: return false
        if (root.varnas.size < 3 || root.varnas[root.varnas.lastIndex - 1] !in nasals) return false
        val upadesha = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha
        if (upadesha !in roots && root.upadesha !in roots) return false
        val next = context.terms.getOrNull(context.terms.indexOf(root) + 1) ?: return false
        return next.matchesUpadesha("शप्") && next.varnas.isNotEmpty()
    }

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.verbalRoot())
        return DerivationChange(context.deleteTermVarnas(root.id, VakyaReader.sthanaIndex(vakya, root), 1, sutra),
            "6.4.25 drops the upadhā nasal of दंश्, सञ्ज्, स्वञ्ज् before शप्.")
    }
}

object GamaHanaJanaKhanaGhasamLopaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.98", text = "गमहनजनखनघसां लोपः क्ङित्यनङि",
    hindiExplanation = "गम्, हन्, जन्, खन्, घस् की उपधा का अङ् से भिन्न अजादि कित्-ङित् प्रत्यय परे लोप होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640098,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra, VakyaSutra {
    private val roots = setOf("गमॢँ", "हनँ", "जनँ", "जनीँ", "खनुँ", "घसॢँ", "गम्", "हन्", "जन्", "खन्", "घस्")

    /** The Kāśikā: गमादीनाम् उपधाया लोपो भवति अजादौ क्ङिति प्रत्यये अनङि (अचि from 6.4.77, उपधायाः from 6.4.7). */
    override val vakya = Vakya(
        sthani = Sthani(Sthana.UPADHA, dhatuUpadeshas = roots, upadha = setOf(Svara.A)),
        para = ParaNimitta(adi = Pratyahara.AC, kngit = true, notAffixes = setOf("अङ्")),
        karya = Karya.LOPA,
        anuvrtti = "अङ्गस्य (6.4.1) गमहनजनखनघसाम् उपधायाः (6.4.7) लोपः अचि (6.4.77) क्ङिति अनङि",
    )

    override fun matches(context: DerivationState): Boolean {
        val root = context.verbalRoot() ?: return false
        if (sutra in context.appliedSutras) return false
        if (root.upadesha !in roots || root.varnas.size != 3 || root.varnas[1] != Svara.A) return false
        // 1.1.57: णि deleted by 6.4.51 still stands between the root and चङ्: अजीगमत्, not अजग्मत्.
        if ("6.4.51" in context.appliedSutras) return false
        val following = context.followingAffix(root) ?: return false
        if (dev.panini.ashtadhyayi.vartika.IkShtipauDhatuNirdesheVartika.isNameIk(following.affix)) return false
        return following.firstVarna is Svara && !following.affix.matchesUpadesha("अङ्") && context.isKngit(following.affix)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.verbalRoot())
        return DerivationChange(context.deleteTermVarnas(root.id, VakyaReader.sthanaIndex(vakya, root), 1, sutra),
            "6.4.98 drops the upadhā अ before an अजादि kit/ṅit affix other than अङ्.")
    }
}

/** 6.4.36 हन्तेर्जः: हन् is replaced by ज before हि: जहि. */
object HanterJahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.36", text = "हन्तेर्जः",
    hindiExplanation = "हि परे हन् धातु के स्थान पर ज आदेश होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640036,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val root = context.verbalRoot() ?: return false
        if (sutra in context.appliedSutras || root.upadesha !in setOf("हनँ", "हन्")) return false
        if (root.varnas != listOf(Vyanjana.HA, Svara.A, Vyanjana.NA)) return false
        return context.effectiveContext.rupa.lakara == Lakara.LOT &&
            context.terms.drop(context.terms.indexOf(root) + 1).firstOrNull { it.varnas.isNotEmpty() }?.varnas == hiVarnas
    }

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.verbalRoot())
        return DerivationChange(
            context.replaceTermVarnaRange(root.id, 0, root.varnas.size, listOf(Vyanjana.JA, Svara.A), emptyMap(), sutra),
            "6.4.36 substitutes ज for हन् before हि.")
    }
}

/**
 * 6.4.101 हुझल्भ्यो हेर्धिः: हि becomes धि after हु and after a झल्-final aṅga: जुहुधि, अद्धि, रुन्द्धि, but याहि.
 * जहि keeps हि: 6.4.36 has already replaced हन् by the vowel-final ज.
 */
object HuJhalbhyoHerDhihSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.101", text = "हुझल्भ्यो हेर्धिः",
    hindiExplanation = "हु तथा झलन्त अङ्ग से परे हि को धि आदेश होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640101,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.effectiveContext.rupa.lakara != Lakara.LOT || context.terms.lastOrNull()?.varnas != hiVarnas) return false
        if (!context.hiAngaSettled()) return false
        // 6.4.36 has हि as its only occasion and हन् is झल्-final, so 6.4.101 would always pre-empt it; taught
        // for that very case, 6.4.36 prevails (जहि), by येन नाप्राप्ते यो विधिरारभ्यते स तस्य बाधकः.
        if (HanterJahSutra.matches(context) || "6.4.36" in context.appliedSutras) return false
        val anga = context.terms.dropLast(1).lastOrNull { it.varnas.isNotEmpty() } ?: return false
        val isHu = anga.kind == TermKind.DHATU && anga.id != "abhyasa" && anga.varnas == listOf(Vyanjana.HA, Svara.U)
        return isHu || isJhal(anga.varnas.last())
    }

    override fun apply(context: DerivationState): DerivationChange {
        val hi = context.terms.last()
        return DerivationChange(context.replaceTermVarna(hi.id, 0, listOf(Vyanjana.DHA), sutra),
            "6.4.101 substitutes धि for हि after हु or a झल्-final aṅga.")
    }
}

private val hiVarnas = listOf(Vyanjana.HA, Svara.I)

/**
 * The aṅga before हि is fixed only once the vikaraṇa stands and any pending 2.4.72 luk or 2.4.75 ślu of शप् has
 * applied: अद् + शप् + हि is अद्धि (the अ of शप् is gone), and पठ् + हि becomes पठ before the vikaraṇa's अ.
 */
private val vikaranaSutras = setOf("3.1.68", "3.1.69", "3.1.73", "3.1.77", "3.1.78", "3.1.79", "3.1.81")

internal fun DerivationState.hiAngaSettled(): Boolean {
    val root = verbalRoot() ?: return false
    val hi = terms.lastOrNull() ?: return false
    if (appliedSutras.none { it in vikaranaSutras }) return false
    val pendingShap = terms.any { it.upadesha == "शप्" && it.varnas.isNotEmpty() }
    return !(pendingShap && (dev.panini.ashtadhyayi.adhyaya2.pada4.AdiprabhritibhyahShapahSutra.matches(this) ||
        dev.panini.ashtadhyayi.adhyaya2.pada4.JuhotyadibhyahShluhSutra.matches(this)))
}

/**
 * 6.4.15 अनुनासिकस्य क्विझलोः क्ङिति: a root ending in a nasal lengthens its upadhā before a झलादि kit/ṅit affix:
 * शान्तः, क्रान्तः, दान्तः. The roots of 6.4.37 lose the nasal instead (गतः), so nothing remains for this rule.
 */
object AnunasikasyaKviJhaloSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.15", text = "अनुनासिकस्य क्विझलोः क्ङिति",
    hindiExplanation = "अनुनासिकान्त अङ्ग की उपधा को क्वि अथवा झलादि कित्-ङित् प्रत्यय परे दीर्घ होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640015,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra, VakyaSutra {
    private val nasals = setOf(Vyanjana.NA, Vyanjana.MA, Vyanjana.NNA, Vyanjana.NGA, Vyanjana.NYA)
    private val lengthened = mapOf(Svara.A to Svara.AA, Svara.I to Svara.II, Svara.U to Svara.UU)

    /** The Kāśikā: अनुनासिकान्तस्याङ्गस्योपधाया दीर्घो भवति क्वौ झलादौ च क्ङिति (उपधायाः 6.4.7, दीर्घः 6.3.111). */
    override val vakya = Vakya(
        sthani = Sthani(Sthana.UPADHA, antya = nasals, upadha = lengthened.keys),
        para = ParaNimitta(adi = Pratyahara.JHAL, kngit = true),
        karya = Karya.DIRGHA,
        anuvrtti = "अङ्गस्य (6.4.1) अनुनासिकान्तस्य उपधायाः (6.4.7) दीर्घः (6.3.111) क्विझलोः क्ङिति",
    )

    override fun matches(context: DerivationState): Boolean {
        if (sutra in context.appliedSutras) return false
        val root = context.verbalRoot() ?: return false
        if (root.varnas.lastOrNull() !in nasals || root.varnas.getOrNull(root.varnas.lastIndex - 1) !in lengthened.keys) return false
        if (AnudattopadeshaAnunasikaLopaSutra.matches(context) || JanaSanaKhanamSanjhaloSutra.matches(context)) return false
        // 6.4.18 क्रमश्च क्त्वि makes this optional for क्रम् before a झलादि क्त्वा (that sūtra gives both).
        if (isKramKtva(context)) return false
        val following = context.followingAffix(root) ?: return false
        return isJhal(following.firstVarna) && context.isKngit(following.affix)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.verbalRoot())
        return DerivationChange(context.replaceTermVarna(root.id, VakyaReader.sthanaIndex(vakya, root), VakyaReader.result(vakya, root), sutra),
            "6.4.15 lengthens the upadhā of the nasal-final root before a झलादि kit/ṅit affix.")
    }
}

/**
 * 6.4.42 जनसनखनां सञ्झलोः: जन्, सन् and खन् take आ for their final nasal (1.1.52) before सन् or a झलादि kit/ṅit
 * affix; the अ before it joins the आ (6.1.101): जातः, सातः, खातः, जातिः, सिषासति. It is the special rule for these
 * roots, so 6.4.15's lengthening and 6.4.37's nasal loss (षणुँ is a तनादि root) give way to it.
 */
object JanaSanaKhanamSanjhaloSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.42", text = "जनसनखनां सञ्झलोः",
    hindiExplanation = "जन्, सन्, खन् धातुओं के अन्त्य को सन् अथवा झलादि कित्-ङित् प्रत्यय परे आकार आदेश होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640042,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra, VakyaSutra {
    private val roots = setOf("जनँ", "जनीँ", "षणँ", "षणुँ", "खनुँ", "जन्", "सन्", "खन्")

    /** The Kāśikā: जनसनखनाम् अङ्गानाम् आकारादेशो भवति सनि झलादौ च क्ङिति (आत् from 6.4.41, 1.1.52 the final sound). */
    override val vakya = Vakya(
        sthani = Sthani(Sthana.ANTYA, dhatuUpadeshas = roots, antya = setOf(Vyanjana.NA), upadha = setOf(Svara.A)),
        para = ParaNimitta(adi = Pratyahara.JHAL, kngit = true, orAffixes = setOf("सन्")),
        karya = Karya.ADESHA,
        anuvrtti = "अङ्गस्य (6.4.1) जनसनखनाम् आत् (6.4.41) सनि झलि क्ङिति (6.4.15)",
    )

    override fun matches(context: DerivationState): Boolean {
        if (sutra in context.appliedSutras) return false
        val root = context.verbalRoot() ?: return false
        val upadesha = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha
        if (upadesha !in roots && root.upadesha !in roots) return false
        if (root.varnas.size != 3 || root.varnas[1] != Svara.A || root.varnas[2] != Vyanjana.NA) return false
        val following = context.followingAffix(root) ?: return false
        if (!isJhal(following.firstVarna)) return false
        return following.affix.matchesAffix(dev.panini.core.SanadiAffix.SAN) || context.isKngit(following.affix)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.verbalRoot())
        return DerivationChange(
            context.replaceTermVarnaRange(root.id, 1, 2, listOf(Svara.AA), emptyMap(), sutra),
            "6.4.42 substitutes आ for the final न of जन्, सन्, खन् before सन् or a झलादि kit/ṅit affix; the preceding अ merges with it (6.1.101).")
    }
}

private fun isKramKtva(context: DerivationState): Boolean {
    val root = context.verbalRoot() ?: return false
    val upadesha = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha
    val following = context.followingAffix(root) ?: return false
    return upadesha == "क्रमुँ" && following.affix.matchesAffix(dev.panini.core.KrtAffix.KTVA) && isJhal(following.firstVarna)
}

/**
 * 6.4.18 क्रमश्च क्त्वि: the upadhā of क्रम् is optionally lengthened before a झलादि क्त्वा (Kāśikā: क्रन्त्वा,
 * क्रान्त्वा; with इट्, क्रमित्वा). Not before ल्यप् (प्रक्रम्य).
 */
object KramashCaKtviSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.18", text = "क्रमश्च क्त्वि",
    hindiExplanation = "क्रम् की उपधा को झलादि क्त्वा परे विकल्प से दीर्घ होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640018,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = sutra !in context.appliedSutras && isKramKtva(context) &&
        context.verbalRoot()!!.varnas.let { it.getOrNull(it.lastIndex - 1) == Svara.A }

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.verbalRoot())
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex - 1, listOf(Svara.AA), sutra),
            "6.4.18 lengthens the upadhā of क्रम् before झलादि क्त्वा.")
    }
}
