package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.ItMarker
import dev.panini.core.Lakara
import dev.panini.core.SanadiAffix
import dev.panini.derivation.*
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.*

/** 6.1.58 सृजिदृशोर्झल्यमकिति: सृज् and दृश् take अम् before a jhal-initial affix that is not kit: द्रक्ष्यति, द्रष्टा, स्रष्टा. */
object SrjidrsorJhalyAmAkitiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.58", text = "सृजिदृशोर्झल्यमकिति",
    hindiExplanation = "सृज् और दृश् धातु को झलादि अकित् प्रत्यय परे रहते अम् आगम होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610058,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA, blocks = setOf("7.3.86"),
), DerivationSutra {
    private val roots = setOf(
        listOf(Vyanjana.DA, Svara.R, Vyanjana.SHA), listOf(Vyanjana.SA, Svara.R, Vyanjana.JA))
    /** The jhal sounds that begin an affix of these roots. */
    private val jhal = setOf(Vyanjana.SA, Vyanjana.TA, Vyanjana.THA, Vyanjana.DHA)

    internal fun governs(root: DerivationTerm) = root.varnas in roots

    override fun matches(context: DerivationState): Boolean {
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val root = context.terms.getOrNull(index) ?: return false
        return root.varnas in roots && jhaladiAkit(context, root)
    }

    /** झल्यम् … अकिति: the affix after [root] begins with a झल् and is not kit. In लिट् only थल् without इट् is (दद्रष्ठ). */
    internal fun jhaladiAkit(context: DerivationState, root: DerivationTerm): Boolean {
        val affix = context.terms.getOrNull(context.terms.indexOf(root) + 1) ?: return false
        if (context.effectiveContext.rupa.lakara == Lakara.LIT) return affix.upadesha == "थल्" && !affix.itProcessingPending &&
            affix.varnas.firstOrNull() == Vyanjana.THA && !dev.panini.ashtadhyayi.adhyaya7.pada2.ArdhadhatukasyedValadehSutra.matches(context)
        // The इट् an affix may take is settled first (7.2.35, 7.2.44, 7.2.45): तर्पिता, but त्रप्ता.
        if (dev.panini.ashtadhyayi.adhyaya7.pada2.SvaratisutisuyatiSutra.matches(context) || dev.panini.ashtadhyayi.adhyaya7.pada2.RadhadibhyashCaSutra.matches(context) ||
            dev.panini.ashtadhyayi.adhyaya7.pada2.ArdhadhatukasyedValadehSutra.matches(context)) return false
        return affix.kind == TermKind.PRATYAYA && affix.sourceTingAffix == null && !affix.matchesAffix(SanadiAffix.SAN) &&
            !affix.itProcessingPending && affix.itDesignations.isEmpty() && affix.varnas.firstOrNull() in jhal &&
            !affix.hasEffectiveMarker(ItMarker.KIT) && !affix.hasEffectiveMarker(ItMarker.NGIT) &&
            !dev.panini.ashtadhyayi.adhyaya1.pada2.isKitSic(affix)
    }

    // मित्, so after the last vowel (1.1.47); ऋ before that अ is then र् by 6.1.77.
    override fun apply(context: DerivationState): DerivationChange {
        val root = context.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        return DerivationChange(context.replaceTermVarna(root.id, 1, listOf(Vyanjana.RA, Svara.A), sutra),
            "6.1.58 adds अम् to ${root.surface}; with 6.1.77 its ऋ is र.")
    }
}
