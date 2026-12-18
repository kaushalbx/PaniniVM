package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.SupAffix
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.hasCurrentAffix

internal fun idamBeforeSu(context: DerivationState): DerivationTerm? {
    val suffix = context.terms.lastOrNull() ?: return null
    if (suffix.sourceSupAffix != SupAffix.SU || !suffix.hasCurrentAffix(SupAffix.SU)) return null
    return context.terms.getOrNull(context.terms.lastIndex - 1)?.takeIf {
        it.kind == TermKind.PRATIPADIKA && it.upadesha == "इदम्"
    }
}
