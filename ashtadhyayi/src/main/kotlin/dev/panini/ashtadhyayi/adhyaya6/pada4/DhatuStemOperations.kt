package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.*
import dev.panini.shiksha.*

/** Kṛt affixes that leave nothing of themselves, so the stem is the root: ग्रामणी, स्वभू, गोपा, दिश्. */
internal val zeroKrtAffixes = setOf("क्विप्", "विच्", "क्विन्", "विट्", "विण्")

/**
 * A stem stated to be a root with such an affix, before a vowel-initial सुप्: the aṅga 6.4.77–6.4.85 and 6.4.140 speak of as a धातु.
 * The root is never guessed from the spelling; the speaker states it with the stem.
 */
internal fun DerivationState.dhatuStemBeforeAc(): Pair<DerivationTerm, DerivationTerm>? {
    val index = terms.indexOfLast { it.kind == TermKind.PRATIPADIKA && it.varnas.isNotEmpty() }
    val stem = terms.getOrNull(index)?.takeIf { it.upadesha == "भ्रू" || it.sourceDhatuId != null && it.sourceSuffixUpadeshas.any { s -> s in zeroKrtAffixes } } ?: return null // 6.4.77 names भ्रू
    val affix = terms.drop(index + 1).firstOrNull { it.varnas.isNotEmpty() } ?: return null
    if (affix.itProcessingPending || affix.kind != TermKind.PRATYAYA || affix.sourceSupAffix == null && affix.upadesha !in supUpadeshas || affix.varnas.first() !is Svara) return null
    return stem to affix
}

private val supUpadeshas = setOf("औ", "औट्", "जस्", "अम्", "शस्", "टा", "ङे", "ङसिँ", "ङस्", "ओस्", "आम्", "ङि")

/** The stem has more than one vowel and no consonant cluster before its final vowel (6.4.82, 6.4.83). */
internal fun anekacAsamyogapurvaStem(v: List<Varna>): Boolean =
    v.count { it is Svara } > 1 && !(v.size >= 3 && v[v.lastIndex - 1] is Vyanjana && v[v.lastIndex - 2] is Vyanjana)

/** [this] is a stem stated to be a root with a kṛt affix that leaves nothing: its आ or ई is the root's, not आप् or ङी. */
fun DerivationTerm.isDhatuStem(): Boolean = kind == TermKind.PRATIPADIKA && sourceDhatuId != null && sourceSuffixUpadeshas.any { it in zeroKrtAffixes }

/** For the sūtras outside this pāda. */
object IyangUvang { fun sthana(term: DerivationTerm) = term.isIyangUvangSthana() }

/** 1.4.4: a root stem in ई or ऊ that takes इयङ् or उवङ् (one vowel, or a cluster before it, or 6.4.85): श्री, भ्रू, स्वभू. */
fun DerivationTerm.isIyangUvangSthana(): Boolean = (isDhatuStem() || kind == TermKind.PRATIPADIKA && upadesha == "भ्रू") && varnas.lastOrNull() in setOf(Svara.II, Svara.UU) &&
    (!anekacAsamyogapurvaStem(varnas) || NaBhuSudhiyohSutra.forbids(this))
