package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.KrtAffix
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara

/** लिटि क्ङिति (6.4.120) थलि च सेटि (6.4.121): the affix is a kit लिट् ending or क्वसु, or थल् with its इट्. */
internal fun DerivationState.etvaAffix(): Boolean = kitLitAffix() || setThal()

internal fun DerivationState.kitLitAffix(): Boolean {
    if (effectiveContext.rupa.lakara != Lakara.LIT) return false
    val affix = terms.lastOrNull() ?: return false
    return "1.2.5" in affix.establishedBySutras || (affix.matchesAffix(KrtAffix.KVASU) || affix.upadesha == "कि") && !affix.itProcessingPending
}

/** थलि सेटि: थल् with इट् before it. */
internal fun DerivationState.setThal(): Boolean = effectiveContext.rupa.lakara == Lakara.LIT &&
    terms.lastOrNull()?.let { it.upadesha == "थल्" && !it.itProcessingPending } == true &&
    terms.getOrNull(terms.lastIndex - 1)?.let { it.id == "it-agama" && !it.itProcessingPending } == true

/**
 * श्रन्थेश्चेति वक्तव्यम् (on 6.4.122) and दम्भेरेत्वं वक्तव्यम् (on 6.4.120): once 6.4.24 has dropped the nasal before the kit ending, which is
 * otherwise asiddha, श्रन्थ्, ग्रन्थ् and दम्भ् take ए too: श्रेथतुः, ग्रेथतुः, देभतुः.
 */
internal fun DerivationState.etvaByVarttika(): DerivationTerm? {
    if (!kitLitAffix() || terms.none { it.id == "abhyasa" }) return null
    return terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId in setOf("09.0046", "09.0048", "09.0049", "05.0026") }
        ?.takeIf { "6.4.24" in appliedSutras }
}

/** The doubled root whose अ or आ is to become ए by 6.4.122–6.4.125. */
internal fun DerivationState.etvaRoot(): DerivationTerm? {
    val abhyasa = terms.firstOrNull { it.id == "abhyasa" } ?: return null
    if (!etvaAffix() || samjnas.none { it.targetId == abhyasa.id && it.samjna == Samjna.ABHYASA }) return null
    return terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        ?.takeIf { root -> root.varnas.any { it == Svara.A || it == Svara.AA } }
}

/** एत्वाभ्यासलोपौ. */
internal fun DerivationState.withEtva(root: DerivationTerm, sutra: String): DerivationState =
    removeTerm("abhyasa", sutra = sutra)
        .replaceTermVarna(root.id, root.varnas.indexOfFirst { it == Svara.A || it == Svara.AA }, listOf(Svara.E), sutra)
