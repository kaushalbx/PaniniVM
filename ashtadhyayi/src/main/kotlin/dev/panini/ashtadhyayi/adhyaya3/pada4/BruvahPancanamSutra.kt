package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import dev.panini.core.TingAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.WholeAffixDesignationPolicy
import dev.panini.derivation.hasCurrentAffix
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.ItStatus
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 3.4.84 ब्रुवः पञ्चानामादित आहो ब्रुवः: in लट्, the first five परस्मैपद endings after ब्रू optionally become णल्,
 * अतुस्, उस्, थल्, अथुस् (as in 3.4.82), and ब्रू itself becomes आह: आह, आहतुः, आहुः, आत्थ (8.2.35), आहथुः.
 * The other option keeps ब्रवीति. It is an apavāda of 3.4.78 and acts on the तिप् etc. as soon as they stand; the
 * णल् is still a तिङ् by sthānivadbhāva (1.1.56), so 3.1.68 adds शप् and 2.4.72 drops it.
 */
object BruvahPancanamSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.4.84", text = "ब्रुवः पञ्चानामादित आहो ब्रुवः",
    hindiExplanation = "लट् में ब्रू के बाद परस्मैपद के पहले पाँच प्रत्ययों को विकल्प से णल् आदि आदेश होते हैं, और ब्रू को आह आदेश होता है।",
    type = SutraType.VIBHASHA, chapter = 3, pada = 4, optional = true, kramaValue = 340084,
    role = SutraRole.Apavada, action = SutraAction.ADESHA, scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private val replacements = mapOf(
        TingAffix.TIP to Triple("णल्", listOf<Varna>(Vyanjana.NNA, Svara.A, Vyanjana.LA), WholeAffixDesignationPolicy.FreshUpadesha),
        TingAffix.TAS to Triple("अतुस्", listOf<Varna>(Svara.A, Vyanjana.TA, Svara.U, Vyanjana.SA), WholeAffixDesignationPolicy.Consume),
        TingAffix.JHI to Triple("उस्", listOf<Varna>(Svara.U, Vyanjana.SA), WholeAffixDesignationPolicy.Consume),
        TingAffix.SIP to Triple("थल्", listOf<Varna>(Vyanjana.THA, Svara.A, Vyanjana.LA), WholeAffixDesignationPolicy.FreshUpadesha),
        TingAffix.THAS to Triple("अथुस्", listOf<Varna>(Svara.A, Vyanjana.THA, Svara.U, Vyanjana.SA), WholeAffixDesignationPolicy.Consume),
    )
    private val ah = listOf<Varna>(Svara.AA, Vyanjana.HA)

    // The default form keeps ब्रू (ब्रवीति); आह is the option the speaker may take.
    override val appliesByDefault = false

    private fun root(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || context.effectiveContext.rupa.lakara != Lakara.LAT) return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        val entry = root.sourceDhatuId?.let { DhatuPatha.find(it) }
        if ((entry?.upadesha ?: root.upadesha) != "ब्रूञ्" || (entry?.gana ?: root.gana) != DhatuGana.ADADI) return null
        if (context.terms.any { it.kind == TermKind.DHATU && it.id != root.id && it.id != "abhyasa" }) return null
        return root
    }

    override fun matches(context: DerivationState): Boolean {
        root(context) ?: return false
        val ending = context.terms.last()
        return replacements.keys.any(ending::hasCurrentAffix)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        val ending = context.terms.last()
        val (upadesha, varnas, policy) = replacements.entries.single { ending.hasCurrentAffix(it.key) }.value
        val affixed = context.replaceWholeAffix(ending.id, varnas, sutra, policy, upadesha = upadesha)
        val replaced = affixed.replaceTermVarnaRange(root.id, 0, root.varnas.size, ah, emptyMap(), sutra)
        val term = replaced.terms.single { it.id == root.id }
        return DerivationChange(replaced.replaceTerm(root.id, term.copy(upadesha = "आह", itStatus = ItStatus.ANIT)),
            "3.4.84 replaces the ${ending.upadesha} ending after ब्रू with $upadesha, and ब्रू with आह.")
    }
}
