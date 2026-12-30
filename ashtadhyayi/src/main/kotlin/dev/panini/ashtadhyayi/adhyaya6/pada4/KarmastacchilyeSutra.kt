package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.172 कार्मस्ताच्छील्ये: कर्मशीलः कार्मः; elsewhere कार्मणः. */
object KarmastacchilyeSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.172", text = "कार्मस्ताच्छील्ये",
    hindiExplanation = "स्वभाव अर्थ में कर्मन् से ण परे कार्म होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640172,
    role = SutraRole.Vidhi, action = SutraAction.VIDHI, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.144", "6.4.167"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.bhaJunction()?.takeIf { it.affix.upadesha == "ण" && it.stem.upadesha == "कर्मन्" && it.stem.varnas.takeLast(2) == an }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(target(context)).let { context.deleteTermVarnas(it.stem.id, it.stem.varnas.size - 2, 2, sutra) }, "6.4.172 gives कार्म of one whose habit is work.")
}
