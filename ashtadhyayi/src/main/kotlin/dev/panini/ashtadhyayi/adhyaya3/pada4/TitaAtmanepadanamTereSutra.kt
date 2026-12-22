package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.adhyaya6.pada1.isBareGa
import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.Varna

/** 3.4.79: टित आत्मनेपदानां टेरे. */
object TitaAtmanepadanamTereSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.4.79",
    text = "टित आत्मनेपदानां टेरे",
    hindiExplanation = "टित् लकार के आत्मनेपद तिङ्-प्रत्ययों के टि-भाग के स्थान पर ए होता है।",
    type = SutraType.NITYA,
    chapter = 3,
    pada = 4,
    optional = false,
    kramaValue = 340079,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
    blocks = setOf("3.4.94", "6.1.77", "6.1.78", "6.1.87", "6.1.101", "8.2.23"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if ("7.4.52" in context.appliedSutras) return false // कर्ताहे, कारयामाहे
        // The इट् of 7.2.77 and 7.2.78 is in front of an ending that already has its form: ईडिषे, ईडिध्वे.
        if ("7.2.77" in context.appliedSutras || "7.2.78" in context.appliedSutras) return false
        // The ई of 7.3.95 is in front of an ending that already has its ए: स्तुवीते.
        if ("7.3.95" in context.appliedSutras) return false
        val lakara = context.effectiveContext.rupa.lakara
        if (lakara !in setOf(Lakara.LAT, Lakara.LET, Lakara.LIT, Lakara.LOT, Lakara.LRT, Lakara.LUT)) return false
        val ending = context.terms.last()
        val atoNgitahCompleted = context.droppedTerms.any { it.id == "ato-ngit-it" }
        val isNonAStem = context.terms.firstOrNull { it.kind == TermKind.DHATU }?.let { it.gana in nonAStemGanas || context.isBareGa() } == true
        if (lakara == Lakara.LOT && context.appliedSutras.any { it in setOf("3.4.90", "3.4.91", "3.4.93") }) return false
        if (lakara == Lakara.LOT && ending.upadesha == "ध्वम्") return false
        if (lakara == Lakara.LIT && ending.upadesha in setOf("त", "झ")) return false
        if (lakara == Lakara.LUT && ending.upadesha in setOf("त", "आताम्", "झ")) return false
        if (lakara == Lakara.LET && (
                context.allEffectiveTerms.any { "3.4.94" in it.establishedBySutras } ||
                    "3.4.96" in context.appliedSutras
            )
        ) return false
        if (lakara == Lakara.LUT && "7.4.52" in context.appliedSutras) return false
        if (lakara == Lakara.LET && ending.upadesha in setOf("आताम्", "आथाम्") &&
            "3.4.95" in context.appliedSutras) return false
        val replacement = replacement(ending.upadesha, lakara, isNonAStem, atoNgitahCompleted)
        if (replacement != null) {
            val requiresAtoNgitah = ending.upadesha in setOf("आताम्", "आथाम्")
            return ending.varnas != replacement && (lakara in setOf(Lakara.LET, Lakara.LIT, Lakara.LOT, Lakara.LRT, Lakara.LUT) || !requiresAtoNgitah || atoNgitahCompleted || isNonAStem)
        }
        val jhaOutcome = ending.upadesha == "झ" || context.droppedTerms.any { it.upadesha == "झ" }
        return ending.varnas.takeLast(2) == listOf(Vyanjana.NA, Vyanjana.TA) && jhaOutcome &&
            "7.1.3" in context.appliedSutras ||
            (ending.varnas.takeLast(3) == listOf(Svara.A, Vyanjana.TA, Svara.A) && "7.1.5" in context.appliedSutras)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val ending = context.terms.last()
        if (ending.varnas.takeLast(2) == listOf(Vyanjana.NA, Vyanjana.TA) && "7.1.3" in context.appliedSutras) {
            return DerivationChange(
                context.replaceTermVarna(ending.id, ending.varnas.lastIndex, listOf(Vyanjana.TA, Svara.E), sutra),
                "3.4.79 replaces the final टि of the झ्-अन्ति outcome with ए.",
            )
        }
        if (ending.varnas.takeLast(3) == listOf(Svara.A, Vyanjana.TA, Svara.A) && "7.1.5" in context.appliedSutras) {
            return DerivationChange(
                context.replaceTermVarna(ending.id, ending.varnas.lastIndex, listOf(Svara.E), sutra),
                "3.4.79 replaces the टि portion of the 7.1.5 अत् outcome with ए.",
            )
        }

        val atoNgitahCompleted = context.droppedTerms.any { it.id == "ato-ngit-it" }
        val lakara = context.effectiveContext.rupa.lakara
        val isNonAStem = context.terms.firstOrNull { it.kind == TermKind.DHATU }?.let { it.gana in nonAStemGanas || context.isBareGa() } == true
        val replacement = replacement(ending.upadesha, lakara, isNonAStem, atoNgitahCompleted)
            ?: error("3.4.79 received a non-Ātmanepada ending: ${ending.upadesha}")
        return DerivationChange(
            context.replaceWholeAffix(ending.id, replacement, sutra, dev.panini.derivation.WholeAffixDesignationPolicy.Consume),
            "3.4.79 replaces the टि portion of ${ending.upadesha} with ए.",
        )
    }

    private fun replacement(upadesha: String?, lakara: Lakara?, isNonAStem: Boolean, atoNgitahCompleted: Boolean): List<Varna>? {
        val dualInitial: List<Varna> = when {
            lakara == Lakara.LRT || lakara == Lakara.LOT && !isNonAStem -> listOf(Svara.E) // स्य ends in अ whatever the gaṇa
            lakara == Lakara.LAT && atoNgitahCompleted -> emptyList()
            else -> listOf(Svara.AA)
        }
        return when (upadesha) {
            "त" -> listOf(Vyanjana.TA, Svara.E)
            "आताम्" -> dualInitial + listOf(Vyanjana.TA, Svara.E)
            "आथाम्" -> dualInitial + listOf(Vyanjana.THA, Svara.E)
            "ध्वम्" -> listOf(Vyanjana.DHA, Vyanjana.VA, Svara.E)
            "वहि" -> listOf(Vyanjana.VA, Svara.A, Vyanjana.HA, Svara.E)
            "महिङ्" -> listOf(Vyanjana.MA, Svara.A, Vyanjana.HA, Svara.E)
            "इट्" -> listOf(Svara.E)
            else -> null
        }
    }

    private val nonAStemGanas = setOf(
        DhatuGana.ADADI, DhatuGana.JUHOTYADI, DhatuGana.SVADI, DhatuGana.RUDHADI, DhatuGana.TANADI, DhatuGana.KRYADI,
    )
}
