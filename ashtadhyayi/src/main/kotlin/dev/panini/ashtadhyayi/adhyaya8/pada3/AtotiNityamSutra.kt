package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.3.3 आतोऽटि नित्यम्: before the रु of 8.3.9 an आ is always nasal, where 8.3.2 gives other vowels the option: महाँ असि, देवाँ अच्छा;
 * not of another vowel, and not before a sound outside अट् (भवांश्चरति).
 */
object AtotiNityamSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.3",
    text = "आतोऽटि नित्यम्",
    hindiExplanation = "अट् परे रु से पूर्व आकार को नित्य अनुनासिक होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830003,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState) = atoAtiTarget(state)?.takeIf {
        !it.phonologicalText.effectiveVarnas[it.varnas.lastIndex - 1].isAnunasika() }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val term = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(term.id, term.varnas.lastIndex - 1, listOf(Svara.AA), sutra, nasalizedReplacement = true),
            "8.3.3 nasalises the आ before the source of रु, without option.")
    }
}
