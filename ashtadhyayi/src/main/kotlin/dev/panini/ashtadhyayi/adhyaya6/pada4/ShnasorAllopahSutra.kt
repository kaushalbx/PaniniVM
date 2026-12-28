package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.ItMarker
import dev.panini.core.Lakara
import dev.panini.core.Purusha
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.4.111: श्नसोरल्लोपः. The अ of श्नम् (and अस्) is lost before k/ṅ-it sārvadhātuka endings. */
object ShnasorAllopahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.111",
    text = "श्नसोरल्लोपः",
    hindiExplanation = "कित् अथवा ङित् सार्वधातुक प्रत्यय परे होने पर श्नम् के नकारोत्तर अकार का लोप होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640111,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DERIVATION,
    dependencies = setOf("6.4.1", "1.1.47", "3.4.113"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (sutra in context.appliedSutras) return false
        val stem = context.terms.firstOrNull {
            it.kind == TermKind.DHATU && ("1.1.47" in it.establishedBySutras || isAs(it))
        } ?: return false
        val ending = context.terms.lastOrNull { it.kind == TermKind.PRATYAYA } ?: return false
        // This lopa is asiddha for 6.4.72 (6.4.22), so अस् first takes its आट्: आस्ताम्, आसन्.
        if (isAs(stem) && context.effectiveContext.rupa.lakara == Lakara.LANG && !context.saidWithMang() && context.allEffectiveTerms.none { it.id == "at-agama" }) return false
        val rupa = context.effectiveContext.rupa
        if (rupa.lakara == Lakara.LOT && rupa.purusha == Purusha.UTTAMA &&
            context.allEffectiveTerms.none { "3.4.92" in it.establishedBySutras }
        ) return false
        if (rupa.lakara == Lakara.LOT && ending.matchesUpadesha("सिप्") &&
            "3.4.87" !in context.appliedSutras
        ) return false
        val isSarvadhatuka = context.samjnas.any { it.targetId == ending.id && it.samjna == Samjna.SARVADHATUKA }
        // 1.2.4 makes an apit sārvadhātuka affix ṅ-it. Reading the surviving
        // p-it provenance is sufficient here; no surface or deletion is inferred.
        val separateKngit = context.terms.any {
            it.id != ending.id && (it.hasEffectiveMarker(ItMarker.KIT) || it.hasEffectiveMarker(ItMarker.NGIT))
        }
        // 1.2.4 supplies ṅ-it status to an apit sārvadhātuka ending. A later
        // explicit p-it assignment (3.4.92) blocks that atideśa.
        val isKngit = separateKngit || !ending.hasEffectiveMarker(ItMarker.P)
        return isSarvadhatuka && isKngit && (isAs(stem) || inherentAAfterInfixN(stem.varnas) != null)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val root = context.terms.first { it.kind == TermKind.DHATU && ("1.1.47" in it.establishedBySutras || isAs(it)) }
        // अस्: स्तः, सन्ति. Its only vowel is the अ this sūtra names.
        if (isAs(root)) return DerivationChange(context.deleteTermVarnas(root.id, 0, 1, sutra), "6.4.111 deletes the अ of अस् before a k/ṅ-it sārvadhātuka ending.")
        val stem = root
        val aIndex = requireNotNull(inherentAAfterInfixN(stem.varnas))
        return DerivationChange(
            context.deleteTermVarnas(stem.id, aIndex, 1, sutra),
            "6.4.111 deletes the inherent अ after the surviving न of श्नम् before a k/ṅ-it sārvadhātuka ending.",
        )
    }

    private fun isAs(term: dev.panini.derivation.DerivationTerm) = (term.upadesha == "असँ" || term.sourceDhatuId == "02.0060") && (term.gana == null || term.gana == dev.panini.core.DhatuGana.ADADI) && term.varnas == listOf(Svara.A, Vyanjana.SA)

    private fun inherentAAfterInfixN(varnas: List<dev.panini.shiksha.Varna>): Int? =
        (1 until varnas.lastIndex).firstOrNull { index ->
            varnas[index - 1] == Vyanjana.NA && varnas[index] == Svara.A &&
                // The अनुस्वार of हिंस् still stands where 6.4.23 is asiddha (6.4.22).
                (varnas[index + 1] is Vyanjana || varnas[index + 1] == dev.panini.shiksha.Ayogavaha.ANUSVARA)
        }
}
