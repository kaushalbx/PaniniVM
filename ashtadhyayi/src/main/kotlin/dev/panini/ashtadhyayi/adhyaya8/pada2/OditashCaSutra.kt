package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.core.KrtAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAnyAffix
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.2.45 ओदितश्च (in 8.2.42's निष्ठातो नः): the त of a niṣṭhā (क्त, क्तवतु) directly after an ओदित् root becomes न्:
 * टुओँश्वि + क्त gives शून, भन्जोँ + क्त gives भग्न.
 */
object OditashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.45", text = "ओदितश्च",
    hindiExplanation = "ओदित् धातु से परे निष्ठा के तकार को नकार होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820045,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun target(context: DerivationState): DerivationTerm? {
        val rootIndex = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        if (rootIndex < 0) return null
        val root = context.terms[rootIndex]
        val upadesha = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha
        // The ओ it is written as a letter (टुओँश्वि) or as a vowel sign on the final consonant (भन्जोँ).
        // The gaṇasūtra स्वादय ओदितः makes the divādi षूङ् … व्रीङ् ओदित् too: सून, दीन, लीन.
        val svadi = root.sourceDhatuId?.let { it.startsWith("04.") && it.substringAfter('.').toIntOrNull() in 27..35 } == true
        if (!upadesha.contains("ओँ") && !upadesha.contains("ोँ") && !svadi) return null
        val affix = context.terms.getOrNull(rootIndex + 1) ?: return null
        return affix.takeIf {
            it.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU) && it.varnas.firstOrNull() == Vyanjana.TA
        }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val affix = requireNotNull(target(context))
        return DerivationChange(
            context.replaceTermVarna(affix.id, 0, listOf(Vyanjana.NA), sutra),
            "8.2.45 replaces the niṣṭhā त with न after an ओदित् root.",
        )
    }
}
