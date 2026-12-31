package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.4.48 नादिन्याक्रोशे पुत्रस्य: in abuse, the त् of पुत्र before आदिनी is not doubled: पुत्रादिनी त्वमसि पापे. A plain statement may double it: पुत्त्रादिनी व्याघ्री.
 * 8.4.47 asks [forbidden].
 */
object NadinyAkroshePutrasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.48",
    text = "नादिन्याक्रोशे पुत्रस्य",
    hindiExplanation = "आक्रोश में आदिनी परे पुत्र के तकार को द्वित्व नहीं होता।",
    type = SutraType.NISHEDHA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840048,
    role = SutraRole.Nishedha,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    /** The sound positions of such a त्. */
    internal fun forbidden(state: DerivationState, varnas: List<Varna>): Set<Int> {
        if (DerivationalEnvironment.AKROSHA !in state.context.environments) return emptySet()
        return listOf("पुत्रादिन्", dev.panini.ashtadhyayi.vartika.adhyaya8.pada4.TatpareCaVartika.word).map { it.toVarnas() }.flatMap { word ->
            varnas.indices.filter { i -> varnas.subList(i, minOf(varnas.size, i + word.size)) == word }.map { it + 2 } }.toSet()
    }

    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "8.4.48 keeps 8.4.47 from the त् of पुत्र.")
}
