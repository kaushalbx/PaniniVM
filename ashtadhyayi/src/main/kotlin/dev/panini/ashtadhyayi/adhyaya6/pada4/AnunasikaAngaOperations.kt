package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.isAshirling
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.ashtadhyayi.adhyaya2.pada4.AdiprabhritibhyahShapahSutra
import dev.panini.ashtadhyayi.adhyaya2.pada4.JuhotyadibhyahShluhSutra
import dev.panini.core.ItMarker
import dev.panini.core.KrtAffix
import dev.panini.core.Lakara
import dev.panini.core.LopaType
import dev.panini.core.Purusha
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAffix
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toDevanagari

internal fun DerivationState.verbalRoot(): DerivationTerm? =
    terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }

/** The first sound heard after the root (an इट् augment counts) and the affix that carries kit/ṅit status. */
internal data class FollowingAffix(val firstVarna: Varna, val affix: DerivationTerm)

internal fun DerivationState.followingAffix(root: DerivationTerm): FollowingAffix? {
    // 1.1.63 न लुमताङ्गस्य: an affix elided by luk, ślu or lup does not stand between the root and what follows
    // (हन् + [शप्] + अन्ति is घ्नन्ति). Any other term without sounds is not yet formed, so nothing is decided.
    if (terms.any { it.upadesha == "शप्" && it.varnas.isNotEmpty() } &&
        (AdiprabhritibhyahShapahSutra.matches(this) ||
            JuhotyadibhyahShluhSutra.matches(this))) return null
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
    if (effectiveContext.rupa.lakara == Lakara.LIT && (affix.upadesha in rawLitEndings || affix.sourceTingAffix != null &&
            appliedSutras.none { it == "3.4.79" || it == "3.4.80" }) &&
        "3.4.81" !in appliedSutras && "3.4.82" !in appliedSutras) return null
    // Nor before the इट् an ending is still to take: रेमिषे, चक्षमिषे, not रम् before a झल्.
    if (effectiveContext.rupa.lakara == Lakara.LIT && affix.sourceTingAffix != null &&
        dev.panini.ashtadhyayi.adhyaya7.pada2.ArdhadhatukasyedValadehSutra.matches(this)) return null
    return FollowingAffix(first, affix)
}

/**
 * क्ङिति: the affix is kit or ṅit itself, kit by 1.2.5 (an apit लिट् ending after a non-cluster-final root), or
 * ṅit by 1.2.4 सार्वधातुकमपित् (an apit sārvadhātuka). The लोट् first-person endings take the pit आट् (3.4.92).
 */
/**
 * The root is finished before the upasarga joins it (धातूपसर्गयोः कार्यमन्तरङ्गम् of the pair comes after the root's own rules here):
 * with ल्यप्, तुक् (प्रार्त्य, प्रोत्य) and जग्धि (प्रजग्ध्य) come first.
 */
internal fun DerivationState.upasargaWaitsForLyap(left: DerivationTerm): Boolean {
    if (left.id != "upasarga_1" || terms.none { it.matchesAffix(KrtAffix.LYAP) }) return false
    if (terms.any { it.id != "it-agama" && it.itProcessingPending }) return true
    return dev.panini.ashtadhyayi.adhyaya6.pada1.HrasvasyaPitiKrtiTukSutra.matches(this) || dev.panini.ashtadhyayi.adhyaya2.pada4.AdoJagdhiSutra.matches(this)
}

internal fun DerivationState.isKngit(affix: DerivationTerm): Boolean {
    if (verbalRoot()?.let { dev.panini.ashtadhyayi.adhyaya1.pada2.GangkutadibhyoSutra.makesNgit(it, affix) } == true) return true // कृडित्वा, विचित्वा
    // 1.2.18 न क्त्वा सेट्: क्त्वा with इट् is not kit (खनित्वा, जनित्वा), save for the roots 1.2.7–8 make kit again
    // (रुदित्वा, गृहीत्वा, उदित्वा).
    // The इट् counts even once sandhi has merged it with the root (श्वे + इ → श्वयि): it was the affix's āgama.
    if (affix.matchesAffix(KrtAffix.KTVA) &&
        allEffectiveTerms.any { it.id == "it-agama" && it.augmentTargetId == affix.id } &&
        verbalRoot()?.let { root -> root.varnas.toDevanagari() in ktvaKitRoots ||
            // After samprasāraṇa the root is still the one 1.2.7–8 name (वद् → उद्, ग्रह् → गृह्).
            root.sourceDhatuId?.let { id -> DhatuPatha.find(id)?.sourceSurface } in ktvaKitRoots } != true) return false
    // ल्यप् stands for the kit क्त्वा (1.1.56), with no इट् of its own: प्रबध्य, प्रशय्य.
    if (affix.matchesAffix(KrtAffix.LYAP)) return true
    // The ङ् of महिङ् only closes the pratyāhāra तिङ्, so it makes nothing ṅit: सस्यन्दिमहे.
    if (affix.hasEffectiveMarker(ItMarker.KIT) || affix.hasEffectiveMarker(ItMarker.NGIT) && affix.sourceTingAffix == null) return true
    if (verbalRoot()?.let { dev.panini.ashtadhyayi.adhyaya1.pada2.GangkutadibhyoSutra.makesNgit(it, affix) } == true || dev.panini.ashtadhyayi.adhyaya1.pada2.VibhashornohSutra.makesNgit(affix)) return true
    if ("1.2.5" in affix.establishedBySutras || "1.2.9" in affix.establishedBySutras ||
        "1.2.8" in affix.establishedBySutras || "1.2.10" in affix.establishedBySutras || "1.2.14" in affix.establishedBySutras) return true
    val rupa = effectiveContext.rupa
    // The pit आट् is in the ending; a श before it stays ṅit: किराणि, पृच्छानि.
    if (rupa.lakara == Lakara.LOT && rupa.purusha == Purusha.UTTAMA && affix.sourceTingAffix != null) return false
    // 3.4.115 लिट् च: a लिट् ending is ārdhadhātuka, so 1.2.4 never reaches it (थल् stays pit: जघन्थ).
    if (rupa.lakara == Lakara.LIT) return false
    // 3.4.113 तिङ्शित्सार्वधातुकम्: only a tiṅ or a śit affix is sārvadhātuka; a term that carries स्य or णिच् is not,
    // whatever it has since merged with (गमिष्यन्ति, गमयति).
    // So with शतृ and शानच् in place of लृट्: the root meets their स्य (गमिष्यत्, हनिष्यत्).
    if (affix.upadesha in setOf("स्य", "शतृँ", "शानच्") && allEffectiveTerms.any { it.upadesha == "स्य" }) return false
    val ownUpadesha = affix.sthaniProps?.upadesha ?: affix.upadesha
    val tinOrShit = (affix.sourceTingAffix != null && affix.upadesha !in setOf("स्य", "तास्", "सिच्", "शप्")) ||
        ownUpadesha.startsWith("श")
    val sarvadhatuka = tinOrShit && samjnas.any { it.targetId == affix.id && it.samjna == Samjna.SARVADHATUKA }
    return sarvadhatuka && !affix.hasEffectiveMarker(ItMarker.P)
}

/** 1.2.7 मृडमृदगुधकुषक्लिशवदवसः क्त्वा and 1.2.8 रुदविदमुषग्रहिस्वपिप्रच्छः संश्च: क्त्वा stays kit after these. */
internal val ktvaKitRoots = setOf("मृड्", "मृद्", "गुध्", "कुष्", "क्लिश्", "वद्", "वस्",
    "रुद्", "विद्", "मुष्", "ग्रह्", "स्वप्", "प्रच्छ्")

internal val tinVikaranaSutras =setOf("3.1.68", "3.1.69", "3.1.73", "3.1.77", "3.1.78", "3.1.79", "3.1.81", "3.1.70", "3.1.74", "3.1.71", "3.1.75", "3.1.76", "3.1.82", "3.1.80", "3.1.33", "3.1.43")

internal val lakaraUpadeshas = setOf("लट्", "लिट्", "लुट्", "लृट्", "लेट्", "लोट्", "लङ्", "लिङ्", "लुङ्", "लृङ्")

internal val rawLitEndings = setOf("तिप्", "तस्", "झि", "सिप्", "थस्", "थ", "मिप्", "त", "झ")

internal fun isJhal(varna: Varna) = varna is Vyanjana && Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.JHAL, varna)

/** The यासुट् right after [root]: ṅit (3.4.103), or kit in āśīrliṅ (3.4.104). It is the start of the ending (1.1.46), so the aṅga meets it. */
internal fun DerivationState.yasutAfter(root: DerivationTerm): DerivationTerm? =
    terms.getOrNull(terms.indexOfFirst { it.id == root.id } + 1)?.takeIf { it.id == "yasut" && !it.itProcessingPending &&
        (!effectiveContext.isAshirling || it.hasEffectiveMarker(ItMarker.KIT)) }

internal val hiVarnas = listOf(Vyanjana.HA, Svara.I)

internal fun isKramKtva(context: DerivationState): Boolean {
    val root = context.verbalRoot() ?: return false
    val upadesha = root.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } ?: root.upadesha
    val following = context.followingAffix(root) ?: return false
    return upadesha == "क्रमुँ" && following.affix.matchesAffix(KrtAffix.KTVA) && isJhal(following.firstVarna)
}
