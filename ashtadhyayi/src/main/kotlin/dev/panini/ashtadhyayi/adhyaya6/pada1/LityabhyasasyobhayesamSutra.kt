package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.1.17 लिट्यभ्यासस्योभयेषाम्: in लिट् the abhyāsa of the roots of 6.1.15 takes samprasāraṇa whatever the ending,
 * before 7.4.60 trims it: उवाद, उवाच, उवाप, इयाज. The root itself changes only before a kit ending
 * (6.1.15, 6.1.16): ऊदतुः, जगृहतुः.
 */
object LityabhyasasyobhayesamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.17", text = "लिट्यभ्यासस्योभयेषाम्",
    hindiExplanation = "लिट् परे वच् आदि तथा ग्रह् आदि धातुओं के अभ्यास को सम्प्रसारण होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610017,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun target(context: DerivationState): Int? {
        if (sutra in context.appliedSutras || context.effectiveContext.rupa.lakara != Lakara.LIT) return null
        val abhyasa = context.terms.firstOrNull { it.id == "abhyasa" } ?: return null
        if (context.samjnas.none { it.targetId == abhyasa.id && it.samjna == Samjna.ABHYASA }) return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        // तित्याज in the Veda (6.1.36).
        val tityaja = root.sourceDhatuId == "01.1141" && dev.panini.derivation.DerivationalEnvironment.CHANDAS in context.context.environments
        if (!tityaja && !VacisvapiyajadinamKitiSutra.isVacadi(root) && !isGrahadi(root)) return null
        if (VibhashaShvehSutra.governs(context) || VenahSutra.forbids(context)) return null
        // 1.1.45 इग्यणः, and by 6.1.37 only the last यण् before a vowel: ग्रह् → गृह्, व्यध् → विध्.
        return NaSamprasaraneSutra.site(abhyasa.varnas, if (LitiVayoYahSutra.governs(root)) setOf(Vyanjana.VA) else setOf(Vyanjana.YA, Vyanjana.VA, Vyanjana.RA))
    }

    // The roots of 6.1.16: ग्रह्, ज्या, वे (as वय्), व्यध्, वश्, व्यच्, व्रश्च्, प्रच्छ्, भ्रस्ज्.
    private val grahadi = setOf("ग्रह्", "ज्या", "व्यध्", "वश्", "व्यच्", "व्रस्च्", "प्रच्छ्", "भ्रस्ज्")

    private fun isGrahadi(root: dev.panini.derivation.DerivationTerm): Boolean =
        root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.sourceSurface } in grahadi

    override fun matches(context: DerivationState) = context.terms.none { it.upadesha == "सन्" || it.upadesha == "यङ्" } && // the abhyāsa of लिट् only: परीपृच्छाञ्चक्रे
        target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val index = requireNotNull(target(context))
        val abhyasa = context.terms.first { it.id == "abhyasa" }
        val vowel = when (abhyasa.varnas[index]) { Vyanjana.YA -> Svara.I; Vyanjana.RA -> Svara.R; else -> Svara.U }
        return DerivationChange(context.replaceTermVarna(abhyasa.id, index, listOf(vowel), sutra),
            "6.1.17 gives the abhyāsa samprasāraṇa (1.1.45) in लिट्.")
    }
}
