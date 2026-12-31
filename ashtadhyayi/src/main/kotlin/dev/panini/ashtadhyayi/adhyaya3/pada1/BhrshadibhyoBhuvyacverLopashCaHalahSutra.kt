package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.NamadhatuSutra
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationalMeaning
import dev.panini.ganapatha.GanaPatha
import dev.panini.shiksha.Vyanjana

/**
 * 3.1.12 भृशादिभ्यो भुव्यच्वेर्लोपश्च हलः: भृशायते, शीघ्रायते; सुमनायते, of what was not so before and becomes so, with the last consonant gone. The words of लोहितादि
 * other than लोहित are here too (vārttika on 3.1.13): नीलायते.
 */
object BhrshadibhyoBhuvyacverLopashCaHalahSutra : NamadhatuSutra(
    "3.1.12", "भृशादिभ्यो भुव्यच्वेर्लोपश्च हलः",
    "भू होने के अर्थ में भृशादि शब्दों से, च्वि प्रत्यय के बाद नहीं, क्यङ् होता है और अन्त्य हल् का लोप होता है।",
    DerivationalMeaning.BHAVA, "क्यङ्",
) {
    override fun takes(stem: String, context: DerivationState) = !LohitadidajbhyahKyashSutra.takes(stem, context) && context.terms.first().let { term ->
        GanaPatha.isEligibleMember(32, stem, term.lexicalUses) || GanaPatha.isEligibleMember(33, stem, term.lexicalUses) }

    override fun apply(context: DerivationState): DerivationChange {
        val noun = context.terms.first()
        val shortened = if (noun.varnas.last() is Vyanjana) context.deleteTermVarnas(noun.id, noun.varnas.lastIndex, 1, sutra) else context
        return super.apply(context).let { given -> given.copy(state = shortened.addTerm(given.state.terms.last())) }
    }
}
