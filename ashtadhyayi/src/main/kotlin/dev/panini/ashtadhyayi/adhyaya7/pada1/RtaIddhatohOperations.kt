package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.derivation.isAshirling
import dev.panini.ashtadhyayi.adhyaya6.pada4.yasutAfter
import dev.panini.ashtadhyayi.adhyaya6.pada4.followingAffix
import dev.panini.ashtadhyayi.adhyaya6.pada4.isKngit
import dev.panini.core.Lakara
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana

/**
 * The ॠ-final root before a kit or ṅit affix; elsewhere guṇa and vṛddhi prevail (Kāśikā on 7.1.102: आस्तरणम्).
 * लिट् has guṇa by 7.4.11, and before श्ना the short vowel of 7.3.80 is taught instead (शृणाति).
 */
internal fun DerivationState.rrFinalRoot(): DerivationTerm? {
    val root = terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
    if (root.varnas.lastOrNull() != Svara.RR || effectiveContext.rupa.lakara == Lakara.LIT && terms.none { it.upadesha == "सन्" || it.upadesha == "यङ्" && it.varnas.isNotEmpty() }) return null
    // A सन् with इट् is not kit (1.2.9 is of a झलादि one), so the root takes guṇa: चिकरिषति.
    if (terms.getOrNull(terms.indexOf(root) + 1)?.id == "it-agama" && terms.any { it.upadesha == "सन्" }) return null
    // A जुहोत्यादि root is doubled as it stands: पिपूर्यात्, not पुपूर्यात्.
    if (root.gana == dev.panini.core.DhatuGana.JUHOTYADI && !effectiveContext.isAshirling && effectiveContext.rupa.lakara == Lakara.LING && terms.none { it.id == "abhyasa" }) return null
    // The ṅit or kit यासुट् begins the ending (पिपूर्यात्, पूर्यात्), and 1.2.12 makes सीयुट् and सिच् kit (कीर्षीष्ट, अकीर्ष्ट).
    // Elsewhere in विधिलिङ् a vikaraṇa is still to come between them: तरेत्.
    if (yasutAfter(root) != null && (effectiveContext.isAshirling || root.gana == dev.panini.core.DhatuGana.JUHOTYADI)) return root
    if (terms.getOrNull(terms.indexOf(root) + 1)?.id == "yasut") return null
    val next = terms.getOrNull(terms.indexOf(root) + 1)
    if (next?.id == "siyut") return root.takeIf { dev.panini.ashtadhyayi.adhyaya1.pada2.isKitLingSiyut(this) }
    if (next != null && dev.panini.ashtadhyayi.adhyaya1.pada2.isKitSic(next)) return root
    val affix = followingAffix(root)?.affix ?: return null
    return root.takeIf { !affix.matchesUpadesha("श्ना") && isKngit(affix) }
}

internal val oshthya = setOf<Varna>(Vyanjana.PA, Vyanjana.PHA, Vyanjana.BA, Vyanjana.BHA, Vyanjana.MA, Vyanjana.VA)
