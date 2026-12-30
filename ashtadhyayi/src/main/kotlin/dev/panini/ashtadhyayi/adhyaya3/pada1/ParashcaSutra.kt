package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.2 परश्च: कर्तव्यम्, तैत्तिरीयम्: what is called प्रत्यय stands after that to which it is given. */
object ParashcaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.2", text = "परश्च",
    hindiExplanation = "प्रत्यय प्रकृति के बाद आता है।",
    type = SutraType.PARIBHASHA, chapter = 3, pada = 1, optional = false, kramaValue = 310002,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The affixes of [state] that stand before every base: there are none in a right derivation. */
    fun misplaced(state: DerivationState): List<DerivationTerm> {
        val base = state.terms.indexOfFirst { it.kind == TermKind.DHATU || it.kind == TermKind.PRATIPADIKA }
        return if (base < 0) emptyList() else state.terms.take(base).filter { it.kind == TermKind.PRATYAYA && it.upadesha != "बहुच्" /* 5.3.68 पुरस्तात् तु */ }
    }

    /** It says where an affix is put, which every sūtra that gives one obeys. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "3.1.2: the affix stands after its base.")
}
