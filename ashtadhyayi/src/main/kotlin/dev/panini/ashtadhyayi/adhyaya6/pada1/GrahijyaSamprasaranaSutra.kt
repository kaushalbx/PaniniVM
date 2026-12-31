package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya6.pada4.rootBeforeKvi
import dev.panini.derivation.matchesAffix
import dev.panini.ashtadhyayi.adhyaya6.pada4.yasutAfter
import dev.panini.derivation.isAshirling
import dev.panini.ashtadhyayi.adhyaya6.pada4.followingAffix
import dev.panini.ashtadhyayi.adhyaya6.pada4.isKngit
import dev.panini.core.ItMarker
import dev.panini.core.KrtAffix
import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAnyAffix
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

/** Executable grah branch of 6.1.16 before ṅit śnā and the kit kṛt affixes. */
object GrahijyaSamprasaranaSutra : Sutra<DerivationState, DerivationChange>(
    "6.1.16",
    "ग्रहिज्यावयिव्यधिवष्टिविचतिवृश्चतिपृच्छतिभृज्जतीनां ङिति च",
    "ग्रह् आदि धातुओं को कित् अथवा ङित् प्रत्यय परे सम्प्रसारण होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610016,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    // Each root with the यण् that changes; in व्यध् and व्यच् only the later one does (6.1.37).
    private val samprasarana: Map<List<Varna>, Pair<Int, Svara>> = mapOf(
        "ज्या".toVarnas() to (1 to Svara.I), "व्यध्".toVarnas() to (1 to Svara.I), "व्यच्".toVarnas() to (1 to Svara.I),
        "वश्".toVarnas() to (0 to Svara.U), "व्रस्च्".toVarnas() to (1 to Svara.R), "प्रच्छ्".toVarnas() to (1 to Svara.R),
        "भ्रस्ज्".toVarnas() to (1 to Svara.R))

    override fun matches(context: DerivationState): Boolean {
        // In लिट् the first DHATU term is the abhyāsa; the rule is for the root.
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        if (index < 0 || sutra in context.appliedSutras) return false
        // A dropped णि still stands between the root and a kit affix (1.1.56): ग्राह्यते.
        // So too before चङ् and the यासुट् of āśīrliṅ: अपप्रच्छत्, प्रच्छ्यात्, अवीवशत्.
        if ("6.4.51" in context.appliedSutras) return false
        if (NaVashahSutra.forbids(context)) return false
        if (JyashCaSutra.forbids(context, context.terms[index])) return false
        // प्रश्ने चासन्नकाले (3.2.117) shows that प्रच्छ् keeps its र् before नङ् (Kāśikā on 3.3.90).
        if (context.terms.any { it.matchesAffix(KrtAffix.NANG) }) return false
        val following = context.terms.getOrNull(index + 1)
        // The other roots before any kit or ṅit affix: विध्यति, उष्टः, भृज्जति, पृष्ट. 1.2.5 leaves a लिट् ending after a cluster
        // non-kit (बभ्रज्जतुः). वय् stands only for वे in लिट् (2.4.41), and 6.1.17 and 6.1.38 see to it: ऊयतुः.
        // The यासुट् of विधिलिङ् is ṅit (3.4.103): उश्यात्.
        val kitYasut = context.yasutAfter(context.terms[index]) != null
        if (context.terms[index].varnas in samprasarana && kitYasut) return true
        if (context.terms[index].varnas in samprasarana)
            return (context.rootBeforeKvi() != null) || context.followingAffix(context.terms[index])?.let { context.isKngit(it.affix) } == true
        if (context.terms[index].varnas != listOf(Vyanjana.GA, Vyanjana.RA, Svara.A, Vyanjana.HA)) return false
        if (kitYasut) return true
        // क्त, क्तवतु, क्त्वा (kit even with iṭ by 1.2.8) and its substitute ल्यप्: गृहीत, गृहीत्वा, सङ्गृह्य.
        val affix = context.terms.drop(index + 1).firstOrNull { it.kind != TermKind.AGAMA }
        if (affix != null && affix.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU, KrtAffix.KTVA, KrtAffix.KTIN, KrtAffix.LYAP)) return true
        if (affix?.id == "krt" && affix.upadesha in setOf("क", "क्यप्")) return true // गृह, प्रगृह्य
        if (affix?.upadesha == "यक्" || affix?.upadesha == "यङ्" || affix?.upadesha == "सन्" && "1.2.8" in affix.establishedBySutras) return true // जरीगृह्यते, जिघृक्षति
        // 1.2.5 असंयोगाल्लिट् कित्: the apit लिट् endings are kit: जगृहतुः, जगृहुः.
        if (context.effectiveContext.rupa.lakara == Lakara.LIT && affix != null && affix.kind == TermKind.PRATYAYA &&
            (affix.hasEffectiveMarker(ItMarker.KIT) || "1.2.5" in affix.establishedBySutras)) return true
        return following?.matchesUpadesha("श्ना") == true
    }
    override fun apply(context: DerivationState): DerivationChange {
        val root = context.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        samprasarana[root.varnas]?.let { (at, vowel) -> return DerivationChange(
            context.replaceTermVarna(root.id, at, listOf(vowel), sutra),
            "6.1.16 gives samprasāraṇa to ${root.surface} before a kit or ṅit affix.") }
        return DerivationChange(context.replaceTermVarna(root.id, 1, listOf(Svara.R), sutra),
            "6.1.16 gives samprasāraṇa to ${root.surface} before a kit or ṅit affix.")
    }
}
