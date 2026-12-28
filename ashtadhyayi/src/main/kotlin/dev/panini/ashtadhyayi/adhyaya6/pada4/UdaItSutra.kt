package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.bhaJunction
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.4.139 उद ईत् — after उद्, the अ of the भ aṅga अच् (अञ्चुँ with its न lost, 6.4.138) becomes ई:
 * उदच् + शस् → उदीचः, उदीचा, उदीचे (Kāśikā). The stem must record अञ्चुँ as its source root.
 */
object UdaItSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.139",
    text = "उद ईत्",
    hindiExplanation = "उद् से परे भ-संज्ञक अच् (अञ्चु) के अकार को ईकार आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640139,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    nimittaScope = NimittaScope.BOTH,
    dependencies = setOf("6.4.1", "1.4.18"),
), DerivationSutra {
    private val udac = listOf(Svara.U, Vyanjana.DA, Svara.A, Vyanjana.CA)
    private val bhaVowelSups = setOf("sup-ta", "sup-nge", "sup-ngasi", "sup-ngas", "sup-os-6", "sup-os-7",
        "sup-am-6", "sup-ngi", "sup-sas")

    override fun matches(context: DerivationState): Boolean {
        if (context.terms.size < 2) return false
        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()
        if (affix.upadesha == "शि" || context.bhaJunction() == null && (affix.id !in bhaVowelSups || affix.varnas.firstOrNull() !is Svara)) return false
        if (stem.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } != "अन्चुँ") return false
        return stem.varnas.takeLast(4) == udac
    }

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms[context.terms.size - 2]
        return DerivationChange(
            state = context.replaceTermVarna(stem.id, stem.varnas.lastIndex - 1, listOf(Svara.II), sutra)
                .copy(stage = DerivationStage.PADA_FORMED),
            explanation = "6.4.139 substitutes ई for the अ of अच् after उद्.",
        )
    }
}
