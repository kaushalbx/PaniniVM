package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.3.40 अस्ताति च: पुरस्तात्, अधस्तात्; अवर is left to 5.3.41. */
object AstatiCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.40", text = "अस्ताति च",
    hindiExplanation = "अस्ताति परे पूर्व को पुर् और अधर को अध् होता है।",
    type = SutraType.APAVADA, chapter = 5, pada = 3, optional = false, kramaValue = 530040,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.148", "6.1.97", "6.1.101"),
), DerivationSutra {
    private fun stem(state: DerivationState) = state.newTaddhita()?.takeIf { (stem, affix) -> affix.upadesha == "अस्तातिँ" && stem.isIn("पूर्व", "अधर") }?.first

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange = requireNotNull(stem(context)).let { stem ->
        DerivationChange(context.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, (if (stem.isIn("पूर्व")) "पुर्" else "अध्").toVarnas(), emptyMap(), sutra), "5.3.40 puts a shorter stem for ${stem.surface} before अस्ताति.")
    }
}
