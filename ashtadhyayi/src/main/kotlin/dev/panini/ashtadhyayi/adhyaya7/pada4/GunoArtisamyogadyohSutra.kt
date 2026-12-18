package dev.panini.ashtadhyayi.adhyaya7.pada4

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

/** 7.4.29 गुणोऽर्तिसंयोगाद्योः: अर्यात्, स्मर्यात् (it overrides both 7.4.28 and 1.1.5). */
object GunoArtisamyogadyohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.29",
    text = "गुणोऽर्तिसंयोगाद्योः",
    hindiExplanation = "ऋ धातु और संयोगादि ऋकारान्त धातु को यकारादि कित् लिङ् परे गुण होता है।",
    type = SutraType.APAVADA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740029,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    blocks = setOf("7.4.28"),
), DerivationSutra {
    private fun root(context: DerivationState) = rootBeforeKitYasut(context)?.takeIf(::takesArtiGuna)
    override fun matches(context: DerivationState) = root(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.A, Vyanjana.RA), sutra),
            "7.4.29 gives guṇa to the ऋ before the kit liṅ.")
    }
}
