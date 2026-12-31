package dev.panini.ashtadhyayi.vartika.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/** Vārttika on 5.3.71: तूष्णीकाम्: काम् has the marker म्, so it stands after the last vowel. */
object TushnimahKamVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:5.3.71:tushnimah-kam", text = "अकच्प्रकरणे तूष्णीमः काम्प्रत्ययो वक्तव्यः",
    hindiExplanation = "तूष्णीम् में अन्त्य स्वर के बाद काम् होता है: तूष्णीकाम्।",
    type = SutraType.APAVADA, chapter = 5, pada = 3, kramaValue = 530071, optional = false,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA, blocks = setOf("5.3.71", "5.3.73", "5.3.74", "5.3.75", "5.3.76", "5.3.77", "5.3.85", "5.3.86"),
), DerivationSutra {
    override val source = SutraSource.Vartika("5.3.71", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/5/5.3.71.htm")

    private val senses = setOf(DerivationalMeaning.AJNATA, DerivationalMeaning.KUTSITA, DerivationalMeaning.ANUKAMPA, DerivationalMeaning.NITI, DerivationalMeaning.ALPA, DerivationalMeaning.HRASVA)

    private fun stem(state: DerivationState) = state.terms.singleOrNull()?.takeIf { it.kind == TermKind.PRATIPADIKA && state.context.requestedMeaning in senses && it.surface == "तूष्णीम्" }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange = requireNotNull(stem(context)).let { stem ->
        val vowel = stem.varnas.lastIndex - 1
        DerivationChange(context.replaceTermVarnaRange(stem.id, vowel, 1, listOf(stem.varnas[vowel], Vyanjana.KA, Svara.AA), mapOf(0 to 0), sutra)
            .let { it.copy(context = it.context.copy(requestedMeaning = null)) }, "$text: ${stem.surface} takes काम् after its last vowel.")
    }
}
