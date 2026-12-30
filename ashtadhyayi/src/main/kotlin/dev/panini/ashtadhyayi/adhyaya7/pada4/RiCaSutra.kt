package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.4.51 रि च: the स् of तास् is dropped before an ending in र् too: कर्तारौ, अध्येतारः. */
object RiCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.51", text = "रि च",
    hindiExplanation = "रेफादि प्रत्यय परे तास् के सकार का लोप होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 4, optional = false, kramaValue = 740051,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun site(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (tas, ending) ->
        (tas.upadesha == "तासि" || tas.id == "tasi") && tas.varnas.lastOrNull() == Vyanjana.SA && ending.varnas.firstOrNull() == Vyanjana.RA }?.first

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(site(context)).let { context.deleteTermVarnas(it.id, it.varnas.lastIndex, 1, sutra) }, "7.4.51 drops the स् of तास् before र्.")
}
