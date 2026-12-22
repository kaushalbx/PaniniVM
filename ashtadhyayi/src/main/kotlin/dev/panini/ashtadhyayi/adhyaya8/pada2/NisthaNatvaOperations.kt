package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.core.KrtAffix
import dev.panini.shiksha.Vyanjana

/** A niṣṭhā (क्त, क्तवतु) whose त stands directly after the root. An इट् in between sets it apart: चरितम्, मुदितम्. */
internal class NisthaSite(val root: DerivationTerm, val affix: DerivationTerm) {
    val id = root.sourceDhatuId.orEmpty()
    val upadesha = DhatuPatha.find(id)?.upadesha ?: root.upadesha
}

/** The niṣṭhā site before any sūtra has kept its त (8.2.56–8.2.59 read this one). */
internal fun DerivationState.nisthaSiteRaw(): NisthaSite? {
    val index = terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
    val root = terms.getOrNull(index) ?: return null
    val affix = terms.drop(index + 1).firstOrNull { it.varnas.isNotEmpty() } ?: return null
    // ऋकारल्वादिभ्यः क्तिन् निष्ठावद् भवति (vārttika on 8.2.44): कीर्णि, शीर्णि, लूनि.
    val ktin = affix.matchesAffix(KrtAffix.KTIN) && root.sourceDhatuId?.let { id ->
        id.startsWith("09.") && id.substringAfter('.').toInt() in 16..40 ||
            dev.panini.dhatupatha.DhatuPatha.find(id)?.sourceVarnas?.lastOrNull() == dev.panini.shiksha.Svara.RR } == true
    if (!ktin && !affix.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU) || affix.varnas.first() != Vyanjana.TA) return null
    return NisthaSite(root, affix)
}

/** The sūtras that keep the niṣṭhā त: the other option of 8.2.56, and 8.2.57–8.2.59. */
private val keepsTa = setOf("8.2.56", "8.2.57", "8.2.58", "8.2.59")

/** A niṣṭhā त no sūtra has kept, which 8.2.42 ff. may turn into न. */
internal fun DerivationState.nisthaSite(): NisthaSite? =
    nisthaSiteRaw()?.takeUnless { site -> keepsTa.any { it in site.affix.establishedBySutras } || keepsNisthaTa(site) }

/**
 * 8.2.57–8.2.59 come after 8.2.42 ff. in the Aṣṭādhyāyī but forbid them: where one of them holds, the त is not
 * turned to न, and that sūtra then records that it kept it.
 */
internal fun DerivationState.keepsNisthaTa(site: NisthaSite): Boolean =
    site.isNaDhyadi() || nasattadi(site) ||
        (site.id == "06.0168" && DerivationalEnvironment.BHOGA_PRATYAYA in context.environments) ||
        (site.upadesha == "भिदिँर्" && DerivationalEnvironment.SHAKALA in context.environments)

/**
 * 8.2.61 नसत्तनिषत्तानुत्तप्रतूर्तसूर्तगूर्तानि छन्दसि: in the Veda the niṣṭhā त stays in नसत्त and निषत्त (सद् after नञ् or
 * नि), अनुत्त (उन्द् after नञ्), प्रतूर्त (तुर्वी or त्वर् after प्र) and गूर्त (गुरी); सूर्त is सृ with ऊर् (Kāśikā).
 */
internal fun DerivationState.nasattadi(site: NisthaSite): Boolean {
    if (DerivationalEnvironment.CHANDAS !in context.environments) return false
    val nan = DerivationalEnvironment.NAN_PURVA in context.environments
    val upasarga = nisthaUpasarga()?.surface
    return when (site.upadesha) {
        "षदॢँ" -> nan || upasarga == "नि"
        "उन्दीँ" -> nan
        "गुरीँ", "गूरीँ" -> true
        "तुर्वीँ", "ञित्वराँ" -> upasarga == "प्र"
        else -> false
    }
}

/** 8.2.57's roots: ध्यात, ख्यात, पूर्त, मूर्त, मत्त. */
internal fun NisthaSite.isNaDhyadi() = upadesha in setOf("ध्यै", "ख्या", "पॄ", "मुर्छाँ", "मदीँ")

/** The upasarga before the root, if any. */
internal fun DerivationState.nisthaUpasarga(): DerivationTerm? = terms.firstOrNull { term ->
    samjnas.any { it.targetId == term.id && it.samjna == dev.panini.shiksha.Samjna.UPASARGA }
}

private val nudadi = setOf("णुदँ", "उन्दीँ", "त्रैङ्", "घ्रा", "ह्री")

/** 8.2.56's roots; its विद is the रुधादि विद विचारणे (Kāśikā). */
internal fun NisthaSite.isNudadi() = upadesha in nudadi || (upadesha == "विदँ" && id.startsWith("07."))

internal fun DerivationState.nisthaNatva(site: NisthaSite, sutra: String): DerivationState {
    val state = replaceTermVarna(site.affix.id, 0, listOf(Vyanjana.NA), sutra)
    return if (site.root.varnas.last() != Vyanjana.DA) state
    else state.replaceTermVarna(site.root.id, site.root.varnas.lastIndex, listOf(Vyanjana.NA), sutra)
}
