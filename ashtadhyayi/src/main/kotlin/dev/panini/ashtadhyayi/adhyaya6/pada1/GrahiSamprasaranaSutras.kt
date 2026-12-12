package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.shiksha.toVarnas
import dev.panini.ashtadhyayi.adhyaya6.pada4.followingAffix
import dev.panini.ashtadhyayi.adhyaya6.pada4.isKngit
import dev.panini.core.KrtAffix
import dev.panini.derivation.*
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.*

/** Executable grah branch of 6.1.16 before ṅit śnā and the kit kṛt affixes. */
object GrahijyaSamprasaranaSutra : Sutra<DerivationState, DerivationChange>(
    "6.1.16", "ग्रहिज्यावयिव्यधिवष्टिविचतिवृश्चतिपृच्छतिभृज्जतीनां ङिति च",
    "ग्रह् आदि धातुओं को कित् अथवा ङित् प्रत्यय परे सम्प्रसारण होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610016,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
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
        if ("6.4.51" in context.appliedSutras && context.terms.any { it.upadesha == "यक्" }) return false
        val following = context.terms.getOrNull(index + 1)
        // The other roots before any kit or ṅit affix: विध्यति, उष्टः, भृज्जति, पृष्ट. 1.2.5 leaves a लिट् ending after a cluster
        // non-kit (बभ्रज्जतुः). वय् stands only for वे in लिट् and is not modelled.
        if (context.terms[index].varnas in samprasarana)
            return context.followingAffix(context.terms[index])?.let { context.isKngit(it.affix) } == true
        if (context.terms[index].varnas != listOf(Vyanjana.GA, Vyanjana.RA, Svara.A, Vyanjana.HA)) return false
        // क्त, क्तवतु, क्त्वा (kit even with iṭ by 1.2.8) and its substitute ल्यप्: गृहीत, गृहीत्वा, सङ्गृह्य.
        val affix = context.terms.drop(index + 1).firstOrNull { it.kind != TermKind.AGAMA }
        if (affix != null && affix.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU, KrtAffix.KTVA, KrtAffix.LYAP)) return true
        if (affix?.upadesha == "यक्") return true
        // 1.2.5 असंयोगाल्लिट् कित्: the apit लिट् endings are kit: जगृहतुः, जगृहुः.
        if (context.effectiveContext.rupa.lakara == dev.panini.core.Lakara.LIT && affix != null && affix.kind == TermKind.PRATYAYA &&
            (affix.hasEffectiveMarker(dev.panini.core.ItMarker.KIT) || "1.2.5" in affix.establishedBySutras)) return true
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

/** 6.1.108 contracts a samprasāraṇa vowel and its following vowel. */
object SamprasaranacCaSutra : Sutra<DerivationState, DerivationChange>(
    "6.1.108", "सम्प्रसारणाच्च", "सम्प्रसारण के परे स्वर होने पर पूर्वरूप एकादेश होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610108,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    // This executable branch follows the implemented grah operation above.
    // A bare vocalic ṛ elsewhere is not proof of samprasāraṇa.
    private fun target(context: DerivationState): Pair<DerivationTerm, Int>? {
        for (term in context.terms) {
            if (term.kind != TermKind.DHATU) continue
            for (change in context.substitutions.asReversed()) {
                if (change.targetId != term.id || change.sutra !in setOf("6.1.15", "6.1.16", "6.1.17") ||
                    change.replacementVarnas.singleOrNull() !in setOf(Svara.R, Svara.I, Svara.U)) continue
                val index = change.sourceVarnaIndex ?: continue
                if (term.varnas.getOrNull(index) == change.replacementVarnas.single() && term.varnas.getOrNull(index + 1) is Svara)
                    return term to index
            }
        }
        return null
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (root, index) = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, index, 2,
            listOf(root.varnas[index]), mapOf(0 to 0), sutra),
            "6.1.108 retains the samprasāraṇa vowel as the pūrvarūpa of the vowel pair.")
    }
}
