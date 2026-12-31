package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.adhyaya6.pada4.followingAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 7.1.60 मस्जिनशोर्झलि: नश् takes नुम् before a झल्-initial affix, placed before the final consonant (Kāśikā: नंष्टा,
 * नंष्टुम्, नंष्टव्यम्; नशनम् before a vowel). Before a kit affix 6.4.24 drops it again (नष्टः), save the option of
 * 6.4.32 before क्त्वा (नंष्ट्वा). For मस्ज् too the नुम् goes before the final (vārttika on 1.1.47:
 * मस्जेरन्त्यात् पूर्वं नुममिच्छन्ति): मस्न्ज्, whose स् 8.2.29 drops: मङ्क्ता.
 */
object MasjiNashorJhaliSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.60",
    text = "मस्जिनशोर्झलि",
    hindiExplanation = "मस्ज् और नश् को झलादि प्रत्यय परे नुम् होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710060,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private val notJhal: Set<Varna> = setOf(Vyanjana.NA, Vyanjana.NNA, Vyanjana.NYA, Vyanjana.NGA, Vyanjana.MA,
        Vyanjana.YA, Vyanjana.VA, Vyanjana.RA, Vyanjana.LA)

    private fun root(context: DerivationState): DerivationTerm? {
        // 2.4.80: the mantra has प्रणक्, without नुम् (Kāśikā).
        if ("7.1.60" in context.appliedSutras || "2.4.80" in context.appliedSutras) return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        val id = root.sourceDhatuId ?: return null
        val upadesha = DhatuPatha.find(id)?.upadesha
        val eligible = (upadesha == "णशँ" && root.varnas == "नश्".toVarnas()) ||
            (upadesha == "टुमस्जोँ" && root.varnas in setOf("मस्ज्".toVarnas(), "मास्ज्".toVarnas()))
        if (!eligible) return null
        // An इट् still to come keeps the affix from beginning with a झल्: अनशिषाताम्.
        if (dev.panini.ashtadhyayi.adhyaya7.pada2.ArdhadhatukasyedValadehSutra.matches(context) ||
            context.terms.any { it.upadesha == "च्लि" }) return null
        val siyut = context.terms.getOrNull(context.terms.indexOf(root) + 1)?.takeIf { it.id == "siyut" }
        if (siyut?.itProcessingPending == true) return null
        val first = (if (siyut != null) siyut.varnas.firstOrNull() else context.followingAffix(root)?.firstVarna) ?: return null
        return root.takeIf { first is Vyanjana && first !in notJhal }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, root.varnas.lastIndex, 1, listOf(Vyanjana.NA, root.varnas.last()), mapOf(1 to 0), sutra),
            "7.1.60 adds नुम् to ${root.surface} before a झलादि affix.")
    }
}
