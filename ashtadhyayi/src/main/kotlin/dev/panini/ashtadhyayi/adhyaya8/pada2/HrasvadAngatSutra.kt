package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 8.2.27 ह्रस्वादङ्गात्: सिच् drops before a झल् after an aṅga ending in a short vowel: अकृत, अकृथाः, but अकृषाताम्. */
object HrasvadAngatSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.27",
    text = "ह्रस्वादङ्गात्",
    hindiExplanation = "ह्रस्वान्त अङ्ग से परे सकार का झल् परे होने पर लोप होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820027,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private val hrasva: Set<Varna> = setOf(Svara.A, Svara.I,
        Svara.U, Svara.R, Svara.L)

    override fun matches(context: DerivationState): Boolean {
        val index = context.liveSicIndex()
        if (index <= 0 || index == context.terms.lastIndex) return false
        if (context.angaWorkPending()) return false
        // Only the aṅga itself: an इट् joined to it by sandhi (अपविष्ट) is not its short final.
        if ((context.allEffectiveTerms + context.droppedTerms).any { it.id == "it-agama" }) return false
        val anga = context.terms[index - 1]
        if (anga.kind != TermKind.DHATU) return false
        val after = context.terms.drop(index + 1).firstOrNull { it.varnas.isNotEmpty() }?.varnas?.firstOrNull()
        return anga.varnas.lastOrNull() in hrasva && after in jhal
    }

    override fun apply(context: DerivationState): DerivationChange {
        val sic = context.terms[context.liveSicIndex()]
        return DerivationChange(context.removeTerm(sic.id, sutra),
            "8.2.27 drops सिच् before a झल् after an aṅga ending in a short vowel.")
    }
}
