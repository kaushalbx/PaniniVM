package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 1.2.1 गाङ्कुटादिभ्योऽञ्णिन्ङित्: after the कुटादि roots (तुदादि, from कुट् to कुङ्) an affix that is not ñit or ṇit counts as ṅit, so
 * 1.1.5 bars guṇa: कुटिता, चुकुटिथ, नुनुविथ; but चुकोट before णल् (Kāśikā). व्यच् by its vārttika. After the गाङ् of 2.4.50 too: अध्यगीष्ट. [DerivationState.isKngit] and the guṇa rules read [makesNgit].
 *
 * Vārttika: `VyacehKutaditvamAnasiVartika`.
 */
object GangkutadibhyoSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.1",
    text = "गाङ्कुटादिभ्योऽञ्णिन्ङित्",
    hindiExplanation = "कुटादि धातुओं से परे ञित्-णित् से भिन्न प्रत्यय ङित् माना जाता है, इसलिए गुण नहीं होता: कुटिता, चुकुटिथ।",
    type = SutraType.NITYA,
    chapter = 1,
    pada = 2,
    optional = false,
    kramaValue = 120001,
    role = SutraRole.Atidesha,
    action = SutraAction.ATIDESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private val kutadi = (93..137).map { "06.%04d".format(it) }.toSet()

    /** [root] is one of कुटादि, from कुट to कुङ्. */
    fun governs(root: DerivationTerm): Boolean = root.sourceDhatuId in kutadi

    /** The गाङ् that 2.4.50 puts for इङ्. */
    fun isGang(root: DerivationTerm): Boolean = root.sourceDhatuId == "02.0041" && root.varnas.firstOrNull() == Vyanjana.GA

    /** [affix] after [root] is ṅit by this rule. */
    fun makesNgit(root: DerivationTerm, affix: DerivationTerm): Boolean = (root.sourceDhatuId in kutadi || isGang(root) || dev.panini.ashtadhyayi.vartika.adhyaya1.pada2.VyacehKutaditvamAnasiVartika.governs(root, affix)) && affix.kind == TermKind.PRATYAYA &&
        !affix.hasEffectiveMarker(ItMarker.NIT) && !affix.hasEffectiveMarker(ItMarker.NYIT) &&
        (affix.itDesignations + affix.deferredItDesignations).none { it.marker == ItMarker.NIT || it.marker == ItMarker.NYIT }

    /** It acts only through the rules that ask whether an affix is ṅit. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.1 makes the affix ṅit.")
}
