package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.137 न संयोगाद्वमन्तात्: पर्वणा, अथर्वणा, चर्मणा; but साम्ना, तक्ष्णा. */
object NaSamyogadvamantatSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.137", text = "न संयोगाद्वमन्तात्",
    hindiExplanation = "व्, म् अन्त वाले संयोग के बाद अन् के अ का लोप नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 4, optional = false, kramaValue = 640137,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(stem: DerivationTerm) = stem.varnas.takeLast(4).let { it.size == 4 && it[0] is Vyanjana && it[1] in setOf(Vyanjana.VA, Vyanjana.MA) } ||
        stem.varnas.takeLast(3) == listOf(Vyanjana.VA, Svara.A, Vyanjana.NA)

    /** 6.4.134 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.4.137 acts through 6.4.134.")
}
