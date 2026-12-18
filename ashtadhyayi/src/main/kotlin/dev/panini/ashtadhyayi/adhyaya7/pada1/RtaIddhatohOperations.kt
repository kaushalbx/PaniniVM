package dev.panini.ashtadhyayi.adhyaya7.pada1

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
    if (root.varnas.lastOrNull() != Svara.RR || effectiveContext.rupa.lakara == Lakara.LIT) return null
    val affix = followingAffix(root)?.affix ?: return null
    return root.takeIf { !affix.matchesUpadesha("श्ना") && isKngit(affix) }
}

internal val oshthya = setOf<Varna>(Vyanjana.PA, Vyanjana.PHA, Vyanjana.BA, Vyanjana.BHA, Vyanjana.MA, Vyanjana.VA)
