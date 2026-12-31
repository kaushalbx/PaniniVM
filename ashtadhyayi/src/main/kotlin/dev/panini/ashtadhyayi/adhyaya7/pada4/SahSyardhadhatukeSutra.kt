package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.49 सः स्यार्धधातुके: the final स् of an aṅga becomes त् before an ārdhadhātuka that begins with स्: वत्स्यति, अवात्सीत्, विवत्सति,
 * जिघत्सति; but आस्से, where the affix is sārvadhātuka (Kāśikā).
 */
object SahSyardhadhatukeSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.49",
    text = "सः स्यार्धधातुके",
    hindiExplanation = "सकारादि आर्धधातुक परे रहते सकारान्त अङ्ग के स् को त् होता है: वत्स्यति, जिघत्सति।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740049,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val root = context.terms.getOrNull(index)?.takeIf { it.varnas.lastOrNull() == Vyanjana.SA } ?: return null
        val affix = context.terms.getOrNull(index + 1) ?: return null
        if (affix.kind != TermKind.PRATYAYA && affix.id != "siyut" || affix.itProcessingPending || affix.varnas.firstOrNull() != Vyanjana.SA) return null
        // Once the इट् an affix may still take is settled.
        if (dev.panini.ashtadhyayi.adhyaya7.pada2.ArdhadhatukasyedValadehSutra.matches(context)) return null
        return root.takeIf { affix.upadesha in setOf("स्य", "सन्", "सिँच्") || affix.createdBySutra == "3.3.1" /* वत्सर */ || affix.id == "siyut" && context.effectiveContext.isAshirling } // वत्सीष्ट
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.TA), sutra),
            "7.4.49 makes the स् of ${root.surface} त् before a स्.")
    }
}
