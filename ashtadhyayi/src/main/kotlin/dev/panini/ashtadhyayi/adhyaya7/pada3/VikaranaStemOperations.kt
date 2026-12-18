package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna

/** Finds the root directly before one of the named vikaraṇas, once its varṇas match a listed root. */
internal fun DerivationState.rootBefore(roots: Collection<List<Varna>>, vikaranas: Set<String>): DerivationTerm? {
    val index = terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
    if (index < 0) return null
    val root = terms[index]
    val following = terms.getOrNull(index + 1) ?: return null
    return root.takeIf { it.varnas in roots && vikaranas.any(following::matchesUpadesha) }
}

internal fun DerivationState.notYetApplied(root: DerivationTerm, sutra: String) =
    substitutions.none { it.targetId == root.id && it.sutra == sutra }

internal fun lengthen(context: DerivationState, root: DerivationTerm, sutra: String): DerivationState {
    val index = root.varnas.indexOfFirst { it is Svara }
    val long = when (root.varnas[index]) {
        Svara.A -> Svara.AA
        Svara.I -> Svara.II
        Svara.U -> Svara.UU
        else -> root.varnas[index]
    }
    return context.replaceTermVarna(root.id, index, listOf(long), sutra)
}
