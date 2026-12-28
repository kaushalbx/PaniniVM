package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.TermKind
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.4.28 रिङ् शयग्लिङ्क्षु (with 7.4.27 अकृत्सार्वधातुकयोः): the final ऋ becomes रि before the kit liṅ: क्रियात्, ह्रियात्. */
object RingShayaglingkshuSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.28",
    text = "रिङ् शयग्लिङ्क्षु",
    hindiExplanation = "श, यक् और यकारादि आर्धधातुक लिङ् परे ऋकारान्त अङ्ग को रिङ् आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740028,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState) =
        (rootBeforeKitYasut(context) ?: beforeSha(context))?.takeIf { it.varnas.lastOrNull() == Svara.R && it.sourceDhatuId != "02.0067" && !takesArtiGuna(it) }
    /** Before श too, where no 7.4.29 guṇa follows: म्रियते, द्रियते. */
    private fun beforeSha(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.upadesha == "श" && it.id != "krt" && it.kind == TermKind.PRATYAYA && !it.itProcessingPending && it.varnas == listOf(Svara.A) }
        return context.terms.getOrNull(index - 1)?.takeIf { it.kind == TermKind.DHATU }
    }
    override fun matches(context: DerivationState) = root(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.RA, Svara.I), sutra),
            "7.4.28 replaces the final ऋ with रि (रिङ्) before the kit liṅ.")
    }
}
