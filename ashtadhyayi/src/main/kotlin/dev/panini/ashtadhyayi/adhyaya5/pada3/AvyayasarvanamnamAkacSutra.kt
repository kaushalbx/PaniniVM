package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 5.3.71 अव्ययसर्वनाम्नामकच् प्राक् टेः: उच्चकैः, सर्वक, यक: अकच् stands before the टि of an indeclinable or a pronoun, where another word has क.
 *
 * Vārttikas: `ShileKoMalopahVartika`, `TushnimahKamVartika`.
 */
object AvyayasarvanamnamAkacSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.71", text = "अव्ययसर्वनाम्नामकच् प्राक् टेः",
    hindiExplanation = "अव्यय और सर्वनाम में टि से पहले अकच् होता है।",
    type = SutraType.APAVADA, chapter = 5, pada = 3, optional = false, kramaValue = 530071,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("5.3.73", "5.3.74", "5.3.75", "5.3.76", "5.3.77", "5.3.85", "5.3.86", "5.3.87"),
), DerivationSutra {
    private val senses = setOf(DerivationalMeaning.AJNATA, DerivationalMeaning.KUTSITA, DerivationalMeaning.ANUKAMPA, DerivationalMeaning.NITI, DerivationalMeaning.ALPA, DerivationalMeaning.HRASVA)

    private fun stem(state: DerivationState) = state.terms.singleOrNull()?.takeIf { it.kind == TermKind.PRATIPADIKA && state.context.requestedMeaning in senses &&
        (state.says(DerivationalEnvironment.TINGANTA) || it.isIn("धिक्") || dev.panini.ganapatha.SvaradiGana.contains(it.surface) || dev.panini.ganapatha.SarvadiGana.contains(it.upadesha ?: it.surface)) }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange = requireNotNull(stem(context)).let { stem ->
        val ti = stem.tiIndex()
        DerivationChange(context.replaceTermVarnaRange(stem.id, ti, 1, listOf(Svara.A, Vyanjana.KA, stem.varnas[ti]), mapOf(2 to 0), sutra)
            .let { it.copy(context = it.context.copy(requestedMeaning = null)) }, "5.3.71 puts अकच् before the टि of ${stem.surface}.")
    }
}
