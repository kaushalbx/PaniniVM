package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.*

/** The root directly before the अङ् of लुङ् (3.1.52–3.1.59), once that अङ् is अ. */
internal fun DerivationState.beforeAng(): DerivationTerm? {
    val index = terms.indexOfFirst { it.upadesha == "अङ्" && !it.itProcessingPending && it.varnas.isNotEmpty() }
    if (index <= 0) return null
    return terms[index - 1].takeIf { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.varnas.isNotEmpty() }
}
