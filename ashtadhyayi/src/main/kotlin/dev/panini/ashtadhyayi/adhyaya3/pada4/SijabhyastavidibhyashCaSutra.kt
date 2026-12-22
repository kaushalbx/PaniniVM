package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.core.Lakara
import dev.panini.core.TingAffix
import dev.panini.ashtadhyayi.adhyaya6.pada1.isAbhyasta
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Samjna
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.shiksha.Vyanjana

/** 3.4.109: सिजभ्यस्तविदिभ्यश्च. झि is replaced by जुस् after an abhyasta base. */
object SijabhyastavidibhyashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.4.109",
    text = "सिजभ्यस्तविदिभ्यश्च",
    hindiExplanation = "सिच्, अभ्यस्त और विद् के बाद झि के स्थान पर जुस् आदेश होता है।",
    type = SutraType.APAVADA,
    chapter = 3,
    pada = 4,
    optional = false,
    kramaValue = 340109,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
    blocks = setOf("7.1.4"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val ending = context.terms.lastOrNull() ?: return false
        // After a surviving सिच्: अपठिषुः, अनैषुः, अकार्षुः. After सिच्-luk (2.4.77) only 3.4.110 आतः applies.
        val beforeEnding = context.terms.getOrNull(context.terms.lastIndex - 1)
        if (context.effectiveContext.rupa.lakara == Lakara.LUNG && ending.upadesha == TingAffix.JHI.upadesha &&
            ending.varnas.firstOrNull() == Vyanjana.JHA && beforeEnding?.upadesha == "सिँच्" && beforeEnding.varnas.isNotEmpty() &&
            !dev.panini.ashtadhyayi.adhyaya2.pada4.GatisthaghupabhubhyahSicahParasmaipadesuSutra.matches(context)) return true
        return context.effectiveContext.rupa.lakara == Lakara.LANG &&
            ending.upadesha == TingAffix.JHI.upadesha &&
            ending.varnas.firstOrNull() == Vyanjana.JHA &&
            (context.isAbhyasta() && context.terms.none { it.upadesha == "सन्" || it.upadesha == "यङ्" && it.varnas.isNotEmpty() } || // अबुभूषन्
                context.effectiveContext.requestedSanadi.isEmpty() && context.terms.any { it.sourceDhatuId == "02.0059" })
    }

    override fun apply(context: DerivationState): DerivationChange {
        val ending = context.terms.last()
        return DerivationChange(
            context.replaceWholeAffix(ending.id, "उस्", sutra, dev.panini.derivation.WholeAffixDesignationPolicy.Consume),
            "3.4.109 replaces झि with जुस् after " + (if (context.terms.getOrNull(context.terms.lastIndex - 1)?.upadesha == "सिँच्") "सिच्." else "the reduplicated base."),
        )
    }
}
