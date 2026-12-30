package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.vakya.Karya
import dev.panini.ashtadhyayi.vakya.ParaNimitta
import dev.panini.ashtadhyayi.vakya.Sthana
import dev.panini.ashtadhyayi.vakya.Sthani
import dev.panini.ashtadhyayi.vakya.Vakya
import dev.panini.ashtadhyayi.vakya.VakyaSutra
import dev.panini.core.SanadiAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.matchesAffix
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.4.42 जनसनखनां सञ्झलोः: जन्, सन् and खन् take आ for their final nasal (1.1.52) before सन् or a झलादि kit/ṅit
 * affix; the अ before it joins the आ (6.1.101): जातः, सातः, खातः, जातिः, सिषासति. It is the special rule for these
 * roots, so 6.4.15's lengthening and 6.4.37's nasal loss (षणुँ is a तनादि root) give way to it.
 */
object JanaSanaKhanamSanjhaloSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.42",
    text = "जनसनखनां सञ्झलोः",
    hindiExplanation = "जन्, सन्, खन् धातुओं के अन्त्य को सन् अथवा झलादि कित्-ङित् प्रत्यय परे आकार आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640042,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra, VakyaSutra {
    private val roots = setOf("जनँ", "जनीँ", "षणँ", "षणुँ", "खनुँ", "जन्", "सन्", "खन्")

    /** The Kāśikā: जनसनखनाम् अङ्गानाम् आकारादेशो भवति सनि झलादौ च क्ङिति (आत् from 6.4.41, 1.1.52 the final sound). */
    override val vakya = Vakya(
        sthani = Sthani(Sthana.ANTYA, dhatuUpadeshas = roots, antya = setOf(Vyanjana.NA), upadha = setOf(Svara.A)),
        para = ParaNimitta(adi = Pratyahara.JHAL, kngit = true, orAffixes = setOf("सन्")),
        karya = Karya.ADESHA,
        anuvrtti = "अङ्गस्य (6.4.1) जनसनखनाम् आत् (6.4.41) सनि झलि क्ङिति (6.4.15)",
    )

    override fun matches(context: DerivationState): Boolean {
        if (sutra in context.appliedSutras || "6.4.45" in context.appliedSutras) return false
        val root = context.verbalRoot() ?: return false
        val upadesha = root.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } ?: root.upadesha
        if (upadesha !in roots && root.upadesha !in roots) return false
        if (root.varnas.size != 3 || root.varnas[1] != Svara.A || root.varnas[2] != Vyanjana.NA) return false
        val following = context.followingAffix(root) ?: return false
        if (!isJhal(following.firstVarna)) return false
        return following.affix.matchesAffix(SanadiAffix.SAN) || context.isKngit(following.affix)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.verbalRoot())
        return DerivationChange(
            context.replaceTermVarnaRange(root.id, 1, 2, listOf(Svara.AA), emptyMap(), sutra),
            "6.4.42 substitutes आ for the final न of जन्, सन्, खन् before सन् or a झलादि kit/ṅit affix; the preceding अ merges with it (6.1.101).")
    }
}
