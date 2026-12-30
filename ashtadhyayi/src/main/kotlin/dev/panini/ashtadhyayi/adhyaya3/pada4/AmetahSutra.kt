package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 3.4.90: āmet aḥ. */
object AmetahSutra : Sutra<DerivationState, DerivationChange>(
    "3.4.90", "आमेतः", "लोट् में झि के स्थान पर अन्तु आदेश होता है।",
    type = SutraType.NITYA, chapter = 3, pada = 4, optional = false, kramaValue = 340090,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PRATYAYA,
    blocks = setOf("7.1.3", "6.1.77", "6.1.87", "6.1.88", "6.1.97", "6.1.101"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val affix = context.terms.lastOrNull() ?: return false
        val presentStemEstablished = context.terms.any { it.id in setOf("shap", "shyan", "shnu", "sha", "tanadi-u", "shna", "nic", "yak") } ||
            context.droppedTerms.any { it.id == "shap" || it.upadesha in setOf("श्नम्", "श्लु") }
        if (context.effectiveContext.rupa.lakara != Lakara.LOT || !presentStemEstablished) return false
        val activeJhi = affix.upadesha == "झि" && affix.varnas !in completedJhiEndings
        val middleE = middleESuffixes.any { suffix -> affix.varnas.endsWith(suffix) } &&
            "3.4.90" !in context.appliedSutras
        return activeJhi || middleE
    }
    override fun apply(context: DerivationState): DerivationChange {
        val affix = context.terms.last()
        val replacement: List<Varna> = if (affix.upadesha == "झि") {
            when (context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }?.gana) {
                DhatuGana.JUHOTYADI -> listOf(Svara.A, Vyanjana.TA, Svara.U)
                // A doubled यङ्लुक् stem takes अत् for झि too (7.1.4): लालपतु.
                DhatuGana.ADADI -> if (with(dev.panini.ashtadhyayi.adhyaya6.pada1.JakshityadayahShatSutra) { context.terms.any { it.id == "abhyasa" || it.kind == TermKind.DHATU && governs(it) } }) listOf(Svara.A, Vyanjana.TA, Svara.U) else listOf(Svara.A, Vyanjana.NA, Vyanjana.TA, Svara.U)
                DhatuGana.SVADI, DhatuGana.RUDHADI, DhatuGana.TANADI, DhatuGana.KRYADI -> listOf(Svara.A, Vyanjana.NA, Vyanjana.TA, Svara.U)
                // श्रु has श्नु (3.1.74) and कृण्व् उ (3.1.80), so its aṅga does not end in अ: शृण्वन्तु.
                else -> if (context.terms.any { it.id == "shnu" || it.id == "tanadi-u" } || "3.4.117" in context.appliedSutras) listOf(Svara.A, Vyanjana.NA, Vyanjana.TA, Svara.U) else listOf(Vyanjana.NA, Vyanjana.TA, Svara.U)
            }
        } else if (affix.upadesha == "झ" && context.terms.any { it.id == "shna" }) {
            listOf(Svara.A, Vyanjana.TA, Svara.AA, Vyanjana.MA)
        } else {
            affix.varnas.dropLast(1) + listOf(Svara.AA, Vyanjana.MA)
        }
        return DerivationChange(
            context.replaceWholeAffix(affix.id, replacement, sutra, dev.panini.derivation.WholeAffixDesignationPolicy.Consume).copy(stage = DerivationStage.PADA_FORMED),
            "3.4.90 replaces the LOT ending's ए with आम्.",
        )
    }

    private val completedJhiEndings: Set<List<Varna>> = setOf(
        listOf(Vyanjana.NA, Vyanjana.TA, Svara.U),
        listOf(Svara.A, Vyanjana.NA, Vyanjana.TA, Svara.U),
        listOf(Svara.A, Vyanjana.TA, Svara.U),
    )

    private val middleESuffixes: List<List<Varna>> = listOf(
        listOf(Vyanjana.TA, Svara.E),
        listOf(Svara.E, Vyanjana.TA, Svara.E),
        listOf(Svara.AA, Vyanjana.TA, Svara.E),
        listOf(Vyanjana.NA, Vyanjana.TA, Svara.E),
        listOf(Svara.A, Vyanjana.NA, Vyanjana.TA, Svara.E),
        listOf(Svara.A, Vyanjana.TA, Svara.E),
        listOf(Svara.E, Vyanjana.THA, Svara.E),
        listOf(Svara.AA, Vyanjana.THA, Svara.E),
    )

    private fun List<dev.panini.shiksha.Varna>.endsWith(suffix: List<dev.panini.shiksha.Varna>): Boolean =
        size >= suffix.size && subList(size - suffix.size, size) == suffix
}
