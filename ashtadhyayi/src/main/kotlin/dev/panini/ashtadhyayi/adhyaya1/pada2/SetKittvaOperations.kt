package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.core.KrtAffix
import dev.panini.derivation.*
import dev.panini.shiksha.Varna

/** Whether [affix] has इट् before it: the सेट् of 1.2.18–1.2.26. */
internal fun DerivationState.isSet(affix: DerivationTerm) = allEffectiveTerms.any { it.id == "it-agama" && it.augmentTargetId == affix.id }

internal fun DerivationTerm.isNistha() = matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU)

/** The Dhātupāṭha's sounds of a root, whatever has become of them. */
internal fun DerivationTerm.taughtVarnas(): List<Varna> = sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.sourceVarnas } ?: varnas

/** The root and the क्त्वा with इट् after it, for the options of 1.2.23–1.2.25, while none of them has been taken. */
internal fun DerivationState.setKtva(): Pair<DerivationTerm, DerivationTerm>? {
    val root = terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
    val affix = terms.lastOrNull { it.matchesAffix(KrtAffix.KTVA) && !it.itProcessingPending && isSet(it) } ?: return null
    return (root to affix).takeIf { affix.establishedBySutras.none(vaKit::contains) }
}

/** The affix has been given back its kit by one of the options. */
internal val vaKit = setOf("1.2.23", "1.2.24", "1.2.25")

/** 1.2.19–1.2.22: a niṣṭhā with इट् that is not kit after [root]. */
internal fun DerivationState.nisthaNotKit(root: DerivationTerm, affix: DerivationTerm) = affix.isNistha() && isSet(affix) &&
    (NishthaShinsvidiSutra.names(root) || MrshasTitikshayamSutra.names(root, this) || PungahKtvaCaSutra.names(root) || "1.2.21" in affix.establishedBySutras)
