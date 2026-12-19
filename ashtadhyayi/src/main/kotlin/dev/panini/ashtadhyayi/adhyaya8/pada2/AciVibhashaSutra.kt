package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.2.21 अचि विभाषा: before a vowel-initial affix, the र् of गॄ (निगरणे) optionally becomes ल्: गिलति, गिरति.
 */
object AciVibhashaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.21",
    text = "अचि विभाषा",
    hindiExplanation = "स्वर से आरम्भ होने वाला प्रत्यय परे रहते गॄ (निगलना) धातु के र् को विकल्प से ल् होता है, जैसे गिलति या गिरति।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 2,
    optional = true,
    kramaValue = 820021,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    // An option the speaker may take; the default form keeps the sound (अभिनत्, गिरति), as for 8.4.46–8.4.47.
    override val appliesByDefault = false

    private fun site(context: DerivationState) = context.giraRoot()?.takeIf { (root, ra) ->
        val after = root.varnas.drop(ra + 1) + context.terms.dropWhile { it.id != root.id }.drop(1).flatMap { it.varnas }
        sutra !in context.appliedSutras && after.firstOrNull() is Svara
    }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (root, ra) = requireNotNull(site(context))
        return DerivationChange(context.replaceTermVarna(root.id, ra, listOf(Vyanjana.LA), sutra), "8.2.21: the र् of गॄ becomes ल्.")
    }
}
