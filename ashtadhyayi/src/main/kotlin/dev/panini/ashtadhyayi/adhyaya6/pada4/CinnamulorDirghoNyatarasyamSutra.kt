package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya7.pada2.MitDhatus
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.93 चिण्णमुलोर्दीर्घोऽन्यतरस्याम्: before a णि that चिण् or णमुल् follows, the upadhā of a मित् root is optionally long:
 * अशमि or अशामि, शमंशमम् or शामंशामम्; and before an affix treated as चिण् (6.4.62), शामिष्यते beside शमिष्यते (Kāśikā).
 */
object CinnamulorDirghoNyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.93",
    text = "चिण्णमुलोर्दीर्घोऽन्यतरस्याम्",
    hindiExplanation = "चिण् या णमुल् परे वाले णि से पहले मित् धातु की उपधा विकल्प से दीर्घ होती है: अशमि, अशामि।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 4,
    optional = true,
    kramaValue = 640093,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun site(context: DerivationState): DerivationTerm? {
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) }
        if (nic < 1 || sutra in context.appliedSutras || context.terms.any { it.itProcessingPending }) return null
        val after = CinvadSutra.gradingAffix(context.terms, nic) ?: return null
        if (after.upadesha !in setOf("चिण्", "णमुल्") && CinvadSutra.CINVAT !in after.establishedBySutras) return null
        val root = context.terms[nic - 1]
        if (root.kind != TermKind.DHATU || !MitDhatus.isListedMit(root) && !MitDhatus.isMitIn(context, root)) return null
        return root.takeIf { it.varnas.size >= 2 && it.varnas[it.varnas.lastIndex - 1] == Svara.A }
    }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(site(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex - 1, listOf(Svara.AA), sutra),
            "6.4.93 lengthens the upadhā of the मित् root ${root.surface} before णि with चिण् or णमुल्.")
    }
}
