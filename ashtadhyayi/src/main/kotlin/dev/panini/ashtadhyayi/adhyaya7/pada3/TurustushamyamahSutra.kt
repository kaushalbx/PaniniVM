package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.95 तुरुस्तुशम्यमः सार्वधातुके, with वा: उत्तौति, उत्तवीति; उपरौति, उपरवीति; उपस्तौति, उपस्तवीति; also before an apit affix: स्तुवीतः (Kāśikā).
 * शम् and अम् have it only in the Veda, once 2.4.73 has taken their vikaraṇa: अभ्यमीति, शमीध्वम्. The यासुट् of विधिलिङ् is the
 * beginning of its ending, so it may have ईट् too: स्तुवीयात्, स्तुयात्. The form without ईट् is given first.
 */
object TurustushamyamahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.95",
    text = "तुरुस्तुशम्यमः सार्वधातुके",
    hindiExplanation = "तु, रु और स्तु के बाद हलादि सार्वधातुक को विकल्प से ईट् आगम होता है: स्तवीति, स्तौति।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 3,
    optional = true,
    kramaValue = 730095,
    role = SutraRole.Apavada,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
    blocks = setOf("6.4.15"),
), DerivationSutra {
    override val appliesByDefault = false

    private fun affix(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || context.appliedSutras.none { it == "2.4.72" || it == "2.4.73" } || context.effectiveContext.requestedSanadi.isNotEmpty() || context.effectiveContext.isAshirling) return null
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && (it.sourceDhatuId in setOf("02.0028", "02.0029", "02.0038") || "2.4.73" in context.appliedSutras && it.sourceDhatuId in setOf("01.0536", "04.0098")) }
        val next = context.terms.getOrNull(index + 1)?.takeIf { index >= 0 && !it.itProcessingPending } ?: return null
        if (next.id == "yasut" && context.effectiveContext.rupa.lakara == Lakara.LING) return next.takeIf { it.varnas == listOf(Vyanjana.YA, Svara.AA) || it.varnas == listOf<Varna>(Vyanjana.YA) }
        return next.takeIf { (it.sourceTingAffix != null) && settled(context, it) && it.varnas.firstOrNull() is Vyanjana && context.effectiveContext.rupa.lakara in setOf(Lakara.LAT, Lakara.LOT, Lakara.LANG) }
            // सिप् in लोट् waits for its हि (3.4.87), झि for its अन्ति.
            ?.takeIf { it.varnas.first() != Vyanjana.JHA && !(context.effectiveContext.rupa.lakara == Lakara.LOT && it.upadesha == "सिप्" && "3.4.87" !in context.appliedSutras) }
            ?.takeIf { !(context.effectiveContext.rupa.lakara == Lakara.LOT && context.effectiveContext.rupa.purusha == Purusha.UTTAMA) }
    }

    /** The ending has the form it will keep: तस् is ताम् in लोट् and लङ् (3.4.101), त is ते in लट् (3.4.79). */
    private fun settled(context: DerivationState, ending: DerivationTerm): Boolean = when {
        context.effectiveContext.rupa.lakara != Lakara.LAT && ending.upadesha in setOf("तस्", "थस्", "थ") -> "3.4.101" in context.appliedSutras
        // ध्वम् keeps its shape in लोट् (3.4.2).
        context.effectiveContext.rupa.lakara == Lakara.LOT && ending.upadesha == "ध्वम्" -> true
        context.effectiveContext.rupa.lakara != Lakara.LANG && ending.sourceTingAffix?.pada == PadaType.ATMANEPADA -> context.appliedSutras.any { it == "3.4.79" || it == "3.4.80" }
        else -> true
    }

    override fun matches(context: DerivationState) = affix(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val affix = requireNotNull(affix(context))
        return DerivationChange(context.replaceTermVarna(affix.id, 0, listOf(Svara.II, affix.varnas.first()), sutra), "7.3.95 adds ईट् to the affix.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "7.3.95 declined: the affix has no ईट्.", applied = false))
}
