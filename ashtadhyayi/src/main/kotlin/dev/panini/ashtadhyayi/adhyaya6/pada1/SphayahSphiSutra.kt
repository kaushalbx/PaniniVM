package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.*
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.*

/** 6.1.22 स्फायः स्फी निष्ठायाम्: स्फाय् becomes स्फी before the niṣṭhā: स्फीतः. */
object SphayahSphiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.22",
    text = "स्फायः स्फी निष्ठायाम्",
    hindiExplanation = "निष्ठा परे होने पर स्फाय् को स्फी आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610022,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private val substitute = listOf<Varna>(Vyanjana.SA, Vyanjana.PHA, Svara.II)

    private fun root(context: DerivationState) = context.bareRootBeforeNistha("स्फायीँ", substitute)

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(
            context.replaceTermVarnaRange(root.id, 0, root.varnas.size, substitute, emptyMap(), sutra),
            "6.1.22 replaces the root before the niṣṭhā.",
        )
    }
}
