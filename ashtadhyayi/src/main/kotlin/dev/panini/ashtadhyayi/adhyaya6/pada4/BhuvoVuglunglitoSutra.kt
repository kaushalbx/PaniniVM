package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.matchesAffix
import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.4.88: भुवो वुग्लुङ्लिटोः. */
object BhuvoVuglunglitoSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.88", text = "भुवो वुग्लुङ्लिटोः",
    hindiExplanation = "लुङ् और लिट् में भू धातु के बाद वुक् का आगम होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640088,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DHATU,
    blocks = setOf("7.2.115", "7.3.84"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        context.effectiveContext.rupa.lakara in setOf(Lakara.LUNG, Lakara.LIT) &&
            context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.matchesUpadesha("भू") }.let { index ->
                index >= 0 && context.terms.getOrNull(index + 1)?.varnas?.firstOrNull() is Svara &&
                    // In लुङ् the vowel must be the ending's (अभूवन्, after 2.4.77): the इट् of सिच् is not (अभविषाताम्).
                    !(context.effectiveContext.rupa.lakara == Lakara.LUNG && context.terms[index + 1].id == "it-agama")
            } &&
            context.terms.none { it.id == "vuk" } &&
            // In लुङ् the root first meets च्लि or its substitute (3.1.43 ff.), not the ending: अभविषाताम्, not अभूविषाताम्.
            (context.effectiveContext.rupa.lakara != Lakara.LUNG || (context.terms + context.droppedTerms).any { it.upadesha in chliFamily }) &&
            // Before ṇit चिण् the vṛddhi of 7.2.115 is read: अभावि.
            context.terms.none { it.upadesha == "चिण्" } &&
            // भुवः is the root itself: a ṇyanta भावि meets णि, not the लुङ् affix (अबीभवत्).
            context.terms.none { it.matchesAffix(dev.panini.core.SanadiAffix.NIC) } && context.droppedTerms.none { it.matchesAffix(dev.panini.core.SanadiAffix.NIC) }

    private val chliFamily = setOf("च्लि", "सिँच्", "सिच्", "क्स", "चङ्", "अङ्", "चिण्")

    override fun apply(context: DerivationState): DerivationChange {
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.matchesUpadesha("भू") }
        val vuk = DerivationTerm("vuk", "व्", TermKind.AGAMA, upadesha = "वुक्", createdBySutra = "6.4.88")
        return DerivationChange(
            context.copy(terms = context.terms.take(index + 1) + vuk + context.terms.drop(index + 1)),
            "6.4.88 inserts the effective व् of वुक् after भू in ${context.effectiveContext.rupa.lakara}.",
        )
    }
}
