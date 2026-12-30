package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.bhaBeforeNgi
import dev.panini.ashtadhyayi.bhaJunction
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

internal val ancBhaVowelSups = setOf("sup-ta", "sup-nge", "sup-ngasi", "sup-ngas", "sup-os-6", "sup-os-7",
    "sup-am-6", "sup-ngi", "sup-sas")

internal fun DerivationTerm.isFromAnc() = sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } == "अन्चुँ"

/**
 * 6.4.138 अचः — the अ of the भ aṅga अच् (अञ्चुँ with its न lost) is deleted: दधि + अच् + शस् → दधि च् (दधीचः
 * with 6.3.138). Modelled where the stem records its pūrvapada before sandhi and that pūrvapada ends in इ/ई/उ/ऊ,
 * whose yaṇ in the supplied stem (प्रत्यच्) then has no vowel after it; the Kāśikā on 6.3.138 notes that yaṇ does
 * not apply here. उद् is left to 6.4.139.
 */
object AcahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.138", text = "अचः",
    hindiExplanation = "भ-संज्ञक लुप्तनकार अञ्चु (अच्) के अकार का लोप होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640138,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION,
    nimittaScope = NimittaScope.BOTH, dependencies = setOf("6.4.1", "1.4.18"),
    stage = dev.panini.sutra.SutraStage.ANGAKARYA,
), DerivationSutra {
    private val yanFor = mapOf(Svara.I to Vyanjana.YA, Svara.II to Vyanjana.YA, Svara.U to Vyanjana.VA, Svara.UU to Vyanjana.VA)
    private val shortOf = mapOf(Vyanjana.YA to Svara.I, Vyanjana.VA to Svara.U)

    private fun stem(context: DerivationState): DerivationTerm? {
        if (context.terms.size < 2 || "6.4.138" in context.appliedSutras) return null
        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()
        if (affix.upadesha == "शि" || context.bhaJunction() == null && context.bhaBeforeNgi() == null && (affix.id !in ancBhaVowelSups || affix.varnas.firstOrNull() !is Svara)) return null
        if (!stem.isFromAnc()) return null
        if (stem.purvapadaUpadesha == "तिरस्") return stem.takeIf { it.varnas == "तिर्यच्".toVarnas() }
        val purva = stem.purvapadaUpadesha?.toVarnas() ?: return null
        val yan = yanFor[purva.lastOrNull()] ?: return null
        val v = stem.varnas
        if (v.size < 3 || v.takeLast(3) != listOf(yan, Svara.A, Vyanjana.CA)) return null
        return stem
    }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        // 6.3.94 gives तिरि only where the अ stands (अलोपे), so with it deleted तिरस् returns: तिरश्चः (8.4.40).
        if (stem.purvapadaUpadesha == "तिरस्") return DerivationChange(
            context.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, "तिरश्च्".toVarnas(), emptyMap(), sutra),
            "6.4.138 deletes the अ of अच्; without it 6.3.94 leaves तिरस्: तिरश्च्.")
        val yanAt = stem.varnas.lastIndex - 2
        val vowel = shortOf.getValue(stem.varnas[yanAt] as Vyanjana)
        return DerivationChange(
            context.replaceTermVarnaRange(stem.id, yanAt, 2, listOf(vowel), mapOf(0 to 0), sutra),
            "6.4.138 deletes the अ of अच्; with no vowel after it the pūrvapada keeps $vowel: ${stem.purvapadaUpadesha} च्.")
    }
}
