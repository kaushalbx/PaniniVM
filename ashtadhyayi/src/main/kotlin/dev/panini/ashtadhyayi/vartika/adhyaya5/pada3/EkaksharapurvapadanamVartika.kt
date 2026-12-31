package dev.panini.ashtadhyayi.vartika.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.ashtadhyayi.adhyaya5.pada3.PriyanamanOperations
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource
import dev.panini.shiksha.toVarnas

/** Vārttika on 5.3.83: वाचिक of वागाशीर्दत्त, स्रुचिक, त्वचिक. With the later member gone the first is no pada, so its own च् is back. */
object EkaksharapurvapadanamVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:5.3.83:ekakshara-purvapadanam", text = "एकाक्षरपूर्वपदानामुत्तरपदलोपो वक्तव्यः",
    hindiExplanation = "जिस नाम का पूर्वपद एकाक्षर है उसके उत्तरपद का लोप होता है: वाचिक, स्रुचिक, त्वचिक।",
    type = SutraType.APAVADA, chapter = 5, pada = 3, kramaValue = 530083, optional = false,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA, blocks = setOf("5.3.83"),
), DerivationSutra {
    override val source = SutraSource.Vartika("5.3.83", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/5/5.3.83.htm")

    private val members = mapOf("वाग्" to "वाच्", "स्रुग्" to "स्रुच्", "त्वग्" to "त्वच्", "वाक्" to "वाच्", "स्रुक्" to "स्रुच्", "त्वक्" to "त्वच्").mapKeys { it.key.toVarnas() }

    private fun member(stem: DerivationTerm) = members.entries.firstOrNull { (first, _) -> stem.varnas.size > first.size && stem.varnas.take(first.size) == first }?.value

    private fun stem(state: DerivationState) = state.newTaddhita()?.takeIf { (stem, affix) -> affix.createdBySutra in PriyanamanOperations.taught && !affix.itProcessingPending &&
        sutra !in state.appliedSutras && member(stem) != null }?.first

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState) = requireNotNull(stem(context)).let { stem ->
        DerivationChange(context.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, requireNotNull(member(stem)).toVarnas(), emptyMap(), sutra), "$text: of ${stem.surface} the first member stays.") }
}
