package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.145 अह्नष्टखोरेव: the ṭi of अहन् goes before ट and ख only (अहीन); so आह्निक, by 6.4.134. */
object AhnashtakhorevaTiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.145", text = "अह्नष्टखोरेव",
    hindiExplanation = "अहन् की टि का लोप केवल ट और ख परे होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640145,
    role = SutraRole.Niyama, action = SutraAction.NIYAMA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("6.4.144"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.bhaJunction()?.takeIf {
        it.stem.upadesha == "अहन्" && it.affix.upadesha != "ख" && it.stem.varnas.takeLast(2) == an && !state.forbidden(it, "6.4.144") }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.forbid(at, "6.4.144", sutra), "6.4.145 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
