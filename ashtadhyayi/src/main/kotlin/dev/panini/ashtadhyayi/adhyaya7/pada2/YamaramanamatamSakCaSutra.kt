package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.adhyaya2.pada4.GatisthaghupabhubhyahSicahParasmaipadesuSutra
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.2.73 यमरमनमातां सक् च: before parasmaipada सिच्, यम् (उपरमे), रम् (क्रीडायाम्), नम् and the आ-final roots take the
 * augment सक् (kit, placed at the root's end by 1.1.46) and सिच् takes इट्: अयंसीत्, अरंसीत्, अनंसीत्, अयासीत्.
 * With इट् present, 7.2.4 नेटि and 7.2.5 keep the root vowel unchanged, and 8.2.28 drops सिच् before ईट्.
 */
object YamaramanamatamSakCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.73", text = "यमरमनमातां सक् च",
    hindiExplanation = "यम्, रम्, नम् और आकारान्त धातुओं को परस्मैपद सिच् परे सक् आगम और सिच् को इट् होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 2, optional = false, kramaValue = 720073,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DHATU,
), DerivationSutra {
    private val namedRoots = setOf("यमँ", "रमुँ", "णमँ")

    private fun locus(context: DerivationState): Pair<DerivationTerm, Int>? {
        if (sutra in context.appliedSutras || context.terms.any { it.id == "it-agama" }) return null
        if (dev.panini.ashtadhyayi.adhyaya6.pada4.DaridraterArdhadhatukeSutra.matches(context)) return null // अदरिद्रीत्
        val sicIndex = context.terms.indexOfFirst { isLiveSic(it) }
        if (sicIndex <= 0) return null
        if (context.terms.last().sourceTingAffix?.pada != dev.panini.core.PadaType.PARASMAIPADA) return null
        // गा, स्था, घु, पा and भू lose सिच् by 2.4.77 instead: अदात्, अस्थात्.
        if (GatisthaghupabhubhyahSicahParasmaipadesuSutra.matches(context)) return null
        val dhatu = context.terms[sicIndex - 1].takeIf { it.kind == TermKind.DHATU } ?: return null
        val eligible = rootUpadesha(dhatu) in namedRoots || dhatu.varnas.lastOrNull() == Svara.AA
        return if (eligible) dhatu to sicIndex else null
    }

    override fun matches(context: DerivationState) = locus(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (dhatu, sicIndex) = requireNotNull(locus(context))
        val sic = context.terms[sicIndex]
        val itAgama = DerivationTerm(
            "it-agama", "इट्", TermKind.AGAMA, upadesha = "इट्", createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA, augmentTargetId = sic.id, mergeIntoAugmentTarget = false,
        )
        val withIt = context.copy(terms = context.terms.take(sicIndex) + itAgama + context.terms.drop(sicIndex))
        val sak = DerivationTerm(
            id = "${dhatu.id}-sak", surface = "सँक्", upadesha = "सँक्", kind = TermKind.AGAMA,
            createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA, augmentTargetId = dhatu.id,
        )
        val dhatuIndex = withIt.terms.indexOfFirst { it.id == dhatu.id }
        return DerivationChange(
            withIt.copy(terms = withIt.terms.take(dhatuIndex + 1) + sak + withIt.terms.drop(dhatuIndex + 1)).copy(stage = maxOf(context.stage, DerivationStage.IT_PROCESSED)),
            "7.2.73 adds सक् to ${dhatu.surface} and इट् to सिच्.",
        )
    }
}
