package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.*
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.*

/** 6.1.28 प्यायः पी (in 6.1.22's निष्ठायाम्): प्याय् becomes पी, and 8.2.45 ओदितश्च gives न: पीनम्. */
object PyayahPiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.28",
    text = "प्यायः पी",
    hindiExplanation = "निष्ठा परे होने पर प्याय् को पी आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610028,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private val substitute = listOf<Varna>(Vyanjana.PA, Svara.II)

    private fun root(context: DerivationState) = context.bareRootBeforeNistha("ओँप्यायीँ", substitute)

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(
            context.replaceTermVarnaRange(root.id, 0, root.varnas.size, substitute, emptyMap(), sutra),
            "6.1.28 replaces the root before the niṣṭhā.",
        )
    }
}
