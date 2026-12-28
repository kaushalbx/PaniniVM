package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.SanadiAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAffix
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.4.55 अयामन्ताल्वाय्येत्न्विष्णुषु. णि becomes अय् before आम्, अन्त, आलु, आय्य, इत्नु and इष्णु, an apavāda of
 * 6.4.51 णेरनिटि: योजि + आम् → योजयाम् (योजयाञ्चकार). Only आम् is implemented here.
 */
object AyamantalvayyetnvishnushuSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.55", text = "अयामन्ताल्वाय्येत्न्विष्णुषु",
    hindiExplanation = "आम्, अन्त, आलु, आय्य, इत्नु और इष्णु परे रहते णि को अय् आदेश होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640055,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = nicBeforeAm(context) != null

    internal fun nicBeforeAm(context: DerivationState): String? {
        val index = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) && it.varnas == listOf(Svara.I) }
        if (index < 0) return null
        val following = context.terms.getOrNull(index + 1) ?: return null
        return context.terms[index].id.takeIf { following.kind == TermKind.PRATYAYA && (following.upadesha == "आम्" || following.id == "krt" && following.upadesha in setOf("आलुच्", "इष्णुच्")) }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val id = requireNotNull(nicBeforeAm(context))
        return DerivationChange(context.replaceTermVarna(id, 0, listOf(Svara.A, Vyanjana.YA), sutra),
            "6.4.55 replaces णि with अय् before आम्.")
    }
}
