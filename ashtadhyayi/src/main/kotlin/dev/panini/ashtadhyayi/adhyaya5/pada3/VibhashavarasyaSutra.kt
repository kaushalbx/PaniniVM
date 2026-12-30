package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.3.41 विभाषाऽवरस्य: अवस्तात्, अवरस्तात्. */
object VibhashavarasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.41", text = "विभाषाऽवरस्य",
    hindiExplanation = "अस्ताति परे अवर को विकल्प से अव् होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530041,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.148", "6.1.97", "6.1.101"),
), DerivationSutra {
    private fun stem(state: DerivationState) = state.newTaddhita()?.takeIf { (stem, affix) -> affix.upadesha == "अस्तातिँ" && stem.isIn("अवर") }?.first

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange = requireNotNull(stem(context)).let { stem ->
        DerivationChange(context.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, "अव्".toVarnas(), emptyMap(), sutra), "5.3.41 puts a shorter stem for ${stem.surface} before अस्ताति.")
    }
}
