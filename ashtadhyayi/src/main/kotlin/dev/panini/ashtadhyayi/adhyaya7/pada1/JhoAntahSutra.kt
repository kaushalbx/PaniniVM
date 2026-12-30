package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.adhyaya6.pada1.isBareGa
import dev.panini.ashtadhyayi.adhyaya6.pada1.awaitsGaShap
import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.1.3: jho'ntaḥ.
 * Replaces 'jh' of an affix with 'ant'.
 * This is a general rule for verbal plural endings like 'jhi' -> 'anti'.
 */
object JhoAntahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.3",
    text = "झोऽन्तः",
    hindiExplanation = "प्रत्यय के 'झ' के स्थान पर 'अन्त्' आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710003,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.awaitsGaShap()) return false
        val affix = context.terms.lastOrNull() ?: return false
        val dhatu = context.terms.firstOrNull { it.kind == TermKind.DHATU }
        if (context.isBareGa() && "6.1.101" in context.appliedSutras && affix.upadesha == "झ") return false // 7.1.5
        if (context.effectiveContext.rupa.lakara == Lakara.LIT && affix.upadesha == "झि") return false
        if ("3.4.117" in context.appliedSutras && context.effectiveContext.rupa.lakara == Lakara.LIT) return false // सुन्विरे: 3.4.81 takes the झ.
        // 7.1.4 takes the झि of a doubled root, but after स्य the aṅga is not the doubled root: दास्यन्ति.
        if (dhatu?.gana == DhatuGana.JUHOTYADI && affix.upadesha == "झि" && context.terms.none { it.id == "sya" || it.upadesha == "अङ्" || it.upadesha == "क्स" }) return false
        // लुङ्: the ending is read after च्लि's substitute, and after a surviving सिच् 3.4.109 gives जुस्: अपठिषुः.
        if (context.effectiveContext.rupa.lakara == Lakara.LUNG && affix.upadesha in setOf("झि", "झ")) {
            if (context.terms.any { it.upadesha == "च्लि" }) return false
            if (context.terms.none { it.upadesha in setOf("सिँच्", "क्स", "चङ्", "अङ्", "चिण्") } &&
                "2.4.77" !in context.appliedSutras && "2.4.80" !in context.appliedSutras) return false
            val before = context.terms.getOrNull(context.terms.lastIndex - 1)
            if (before?.upadesha == "सिँच्" && before.varnas.isNotEmpty()) return false
        }
        if (context.effectiveContext.rupa.lakara == Lakara.LOT && affix.upadesha == "झ" &&
            dhatu?.gana in setOf(DhatuGana.ADADI, DhatuGana.JUHOTYADI, DhatuGana.SVADI, DhatuGana.RUDHADI, DhatuGana.TANADI, DhatuGana.KRYADI)
        ) return false
        if (context.effectiveContext.rupa.lakara == Lakara.LOT &&
            affix.upadesha == "झि" &&
            context.terms.none { it.id == "shap" || it.id == "shnu" || it.id == "tanadi-u" } &&
            context.droppedTerms.none { it.id == "shap" }) return false

        // 1. Affix must start with 'jh'
        val startsWithJh = affix.varnas.firstOrNull() == Vyanjana.JHA

        // 2. Must be a Pratyaya
        val isPratyaya = context.samjnas.any { it.targetId == affix.id && it.samjna == Samjna.PRATYAYA }

        return startsWithJh && isPratyaya
    }

    override fun apply(context: DerivationState): DerivationChange {
        val affix = context.terms.last()
        val rawSuffix = affix.varnas.drop(1)
        val suffix = if (rawSuffix.firstOrNull() == Svara.A) rawSuffix.drop(1) else rawSuffix
        val isSecondaryAtmanepadaJha = context.effectiveContext.rupa.lakara in setOf(Lakara.LANG, Lakara.LRNG, Lakara.LUNG) &&
            affix.upadesha == "झ"
        val replacement: List<Varna> = listOf(Svara.A, Vyanjana.NA, Vyanjana.TA) +
            (if (isSecondaryAtmanepadaJha && suffix.isEmpty()) listOf(Svara.A) else suffix)

        return DerivationChange(
            state = context.replaceWholeAffix(affix.id, replacement, sutra, dev.panini.derivation.WholeAffixDesignationPolicy.Consume),
            explanation = "7.1.3 substitutes 'ant' for 'jh' in the affix."
        )
    }
}
