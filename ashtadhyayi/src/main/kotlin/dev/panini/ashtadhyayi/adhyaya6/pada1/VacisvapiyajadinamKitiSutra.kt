package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya6.pada4.rootBeforeKvi
import dev.panini.ashtadhyayi.adhyaya6.pada4.yasutAfter
import dev.panini.ashtadhyayi.adhyaya6.pada4.isKngit
import dev.panini.core.ItMarker
import dev.panini.core.KrtAffix
import dev.panini.derivation.matchesAnyAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.isAshirling
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.1.15 वचिस्वपियजादीनां किति: वच्, स्वप् and the यजादि roots (यज्, वप्, वह्, वस्, वे, व्ये, ह्वे, वद्, श्वि; the
 * bhvādi वस् only) take samprasāraṇa (1.1.45) before a kit affix. 6.1.37 न सम्प्रसारणे सम्प्रसारणम् leaves the
 * earlier यण् of व्ये alone, so only the last यण् before a vowel changes. 6.1.108 then keeps the new vowel, and 6.4.2
 * lengthens it at the end of the aṅga after a consonant.
 *
 * The kit affixes are यक् (3.1.67), the āśīrliṅ यासुट् (3.4.104) and the kṛt क्त, क्तवतु, क्तिन्, क्त्वा and ल्यप्:
 * उच्यात्, इज्यात्, उक्त, इष्ट, सुप्त, ऊढ, उषित, हूत, वीत, शून.
 */
object VacisvapiyajadinamKitiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.15", text = "वचिस्वपियजादीनां किति",
    hindiExplanation = "वच्, स्वप् और यजादि धातुओं को कित् प्रत्यय परे सम्प्रसारण होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610015,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
    stage = dev.panini.sutra.SutraStage.ANGAKARYA,
), DerivationSutra {
    private val roots = setOf("वचँ", "ञिष्वपँ", "यजँ", "डुवपँ", "वहँ", "वसँ", "वेञ्", "व्येञ्", "ह्वेञ्", "वदँ", "टुओँश्वि")

    /** Whether [root] is वच्, स्वप् or a यजादि root (the bhvādi वस् only). */
    internal fun isVacadi(root: DerivationTerm): Boolean {
        val upadesha = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha
        if (upadesha !in roots) return false
        // The यजादि are bhvādi roots: the adādi वसँ (आच्छादने) is not among them, nor the चुरादि वदँ (ववदे).
        val gana = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.gana } ?: root.gana
        return upadesha in setOf("वचँ", "ञिष्वपँ") || gana == dev.panini.core.DhatuGana.BHVADI
    }

    private fun target(context: DerivationState): Pair<DerivationTerm, Int>? {
        if (sutra in context.appliedSutras) return null
        val rootIndex = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        if (rootIndex < 0) return null
        val root = context.terms[rootIndex]
        if (!isVacadi(root) || LyapiCaSutra.forbids(context, root)) return null
        // 6.1.30 विभाषा श्वेः and 6.1.40 वेञः decide for these two in लिट्: शिश्वियतुः, ववतुः.
        if (VibhashaShvehSutra.governs(context) || VenahSutra.forbids(context)) return null
        val kitAshis = context.effectiveContext.isAshirling &&
            context.yasutAfter(root) != null // not यियक्ष्यात्
        // The kit kṛt affixes: क्त, क्तवतु, क्तिन्, क्त्वा and its ल्यप्. A seṭ क्त्वा would not be kit (1.2.18 न क्त्वा
        // सेट्): श्वयित्वा. For वद् and वस् 1.2.7 मृडमृदगुधकुषक्लिशवदवसः क्त्वा keeps it kit: उदित्वा, उषित्वा.
        val affix = context.terms.drop(rootIndex + 1).firstOrNull { it.kind != TermKind.AGAMA }
        // Before क्विप् too, except where the vārttika on 3.2.178 withholds it with its long vowel (वाक्).
        val kvi = context.rootBeforeKvi() != null && "vartika:3.2.178:dirgha" !in context.appliedSutras
        val kitKrt = kvi || affix != null && !context.effectiveContext.isAshirling &&
            (affix.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU, KrtAffix.KTIN, KrtAffix.KTVA, KrtAffix.LYAP) || affix?.id == "krt" && affix.upadesha in setOf("क्यप्", "क्त्रि")) &&
            (!affix.matchesAnyAffix(KrtAffix.KTVA) || context.isKngit(affix))
        // 1.2.5 असंयोगाल्लिट् कित्: the apit लिट् endings are kit: ऊदतुः, ऊचुः.
        val kitLit = context.effectiveContext.rupa.lakara == dev.panini.core.Lakara.LIT && affix != null &&
            affix.kind == TermKind.PRATYAYA && (affix.hasEffectiveMarker(ItMarker.KIT) || "1.2.5" in affix.establishedBySutras)
        // A dropped णि still stands between the root and यक् (1.1.56): वाच्यते.
        val yak = affix?.upadesha == "यक्" && "6.4.51" !in context.appliedSutras
        // स्वप् before the kit सन् of 1.2.8: सुषुप्सति.
        val kitSan = affix != null && affix.upadesha == "सन्" && "1.2.8" in affix.establishedBySutras
        if (!kitSan && !kitAshis && !kitKrt && !kitLit && !yak) return null
        // 1.1.45 इग्यणः: a यण् standing before a vowel; by 6.1.37 only the last one (व्ये: the य्).
        val index = root.varnas.indices.lastOrNull {
            (root.varnas[it] == Vyanjana.YA || root.varnas[it] == Vyanjana.VA) && root.varnas.getOrNull(it + 1) is Svara
        } ?: return null
        return root to index
    }

    // A dropped णि still stands between the root and a kit affix (1.1.56): वाद्यात्.
    override fun matches(context: DerivationState) = "6.4.51" !in context.appliedSutras && target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (root, index) = requireNotNull(target(context))
        val vowel = if (root.varnas[index] == Vyanjana.YA) Svara.I else Svara.U
        return DerivationChange(
            context.replaceTermVarna(root.id, index, listOf(vowel), sutra),
            "6.1.15 gives samprasāraṇa (1.1.45) before a kit affix.",
        )
    }
}
