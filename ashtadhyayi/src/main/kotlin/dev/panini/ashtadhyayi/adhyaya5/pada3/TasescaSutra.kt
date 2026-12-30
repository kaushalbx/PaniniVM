package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.3.8 तसेश्च: कुतः, यतः, बहुतः: after किम्, a pronoun or बहु, the तसि of 5.4.44 and the sūtras after it is तसिल्. */
object TasescaSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.8", text = "तसेश्च",
    hindiExplanation = "किम्, सर्वनाम और बहु के बाद तसि को तसिल् आदेश होता है।",
    type = SutraType.APAVADA, chapter = 5, pada = 3, optional = false, kramaValue = 530008,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun tasi(state: DerivationState) = state.newTaddhita()?.takeIf { (stem, affix) -> affix.upadesha == "तसिँ" &&
        (stem.isIn("किम्", "बहु") || stem.upadesha !in setOf("द्वि", "युष्मद्", "अस्मद्", "भवत्") && dev.panini.ganapatha.SarvadiGana.contains(stem.upadesha ?: stem.surface)) }

    override fun matches(context: DerivationState) = tasi(context) != null

    override fun apply(context: DerivationState): DerivationChange = requireNotNull(tasi(context)).let { (_, affix) ->
        DerivationChange(context.copy(terms = context.terms.map { if (it.id == affix.id) PancamyasTasilSutra.tasil(sutra) else it }), "5.3.8 puts तसिल् for तसि.")
    }
}
