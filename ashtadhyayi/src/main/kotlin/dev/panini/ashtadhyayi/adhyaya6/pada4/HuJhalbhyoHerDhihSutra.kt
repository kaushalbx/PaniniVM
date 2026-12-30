package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya2.pada4.AdiprabhritibhyahShapahSutra
import dev.panini.ashtadhyayi.adhyaya2.pada4.JuhotyadibhyahShluhSutra
import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * The aṅga before हि is fixed only once the vikaraṇa stands and any pending 2.4.72 luk or 2.4.75 ślu of शप् has
 * applied: अद् + शप् + हि is अद्धि (the अ of शप् is gone), and पठ् + हि becomes पठ before the vikaraṇa's अ.
 */
private val vikaranaSutras = setOf("3.1.68", "3.1.69", "3.1.73", "3.1.77", "3.1.78", "3.1.79", "3.1.81", "3.1.70", "3.1.74", "3.1.71", "3.1.75", "3.1.76", "3.1.82", "3.1.80")

internal fun DerivationState.hiAngaSettled(): Boolean {
    val root = verbalRoot() ?: return false
    val hi = terms.lastOrNull() ?: return false
    if (appliedSutras.none { it in vikaranaSutras }) return false
    val pendingShap = terms.any { it.upadesha == "शप्" && it.varnas.isNotEmpty() }
    return !(pendingShap && (AdiprabhritibhyahShapahSutra.matches(this) ||
        JuhotyadibhyahShluhSutra.matches(this)))
}

/**
 * 6.4.101 हुझल्भ्यो हेर्धिः: हि becomes धि after हु and after a झल्-final aṅga: जुहुधि, अद्धि, रुन्द्धि, but याहि.
 * जहि keeps हि: 6.4.36 has already replaced हन् by the vowel-final ज.
 */
object HuJhalbhyoHerDhihSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.101",
    text = "हुझल्भ्यो हेर्धिः",
    hindiExplanation = "हु तथा झलन्त अङ्ग से परे हि को धि आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640101,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.effectiveContext.rupa.lakara != Lakara.LOT || context.terms.lastOrNull()?.varnas != hiVarnas) return false
        if (!context.hiAngaSettled() || context.appliedSutras.any { it == "6.4.102" || it == "6.4.103" }) return false
        // 6.4.36 has हि as its only occasion and हन् is झल्-final, so 6.4.101 would always pre-empt it; taught
        // for that very case, 6.4.36 prevails (जहि), by येन नाप्राप्ते यो विधिरारभ्यते स तस्य बाधकः.
        if (HanterJahSutra.matches(context) || "6.4.36" in context.appliedSutras) return false
        val anga = context.terms.dropLast(1).lastOrNull { it.varnas.isNotEmpty() } ?: return false
        val isHu = anga.kind == TermKind.DHATU && anga.id != "abhyasa" && anga.varnas == listOf(Vyanjana.HA, Svara.U)
        return isHu || isJhal(anga.varnas.last())
    }

    override fun apply(context: DerivationState): DerivationChange {
        val hi = context.terms.last()
        return DerivationChange(context.replaceTermVarna(hi.id, 0, listOf(Vyanjana.DHA), sutra),
            "6.4.101 substitutes धि for हि after हु or a झल्-final aṅga.")
    }
}
