package dev.panini.ashtadhyayi.adhyaya2.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.1.2 सुबामन्त्रिते पराङ्गवत् स्वरे: a word with a case ending before a vocative that it goes with counts as part of it for the accent: परशुना वृश्चन्, मद्राणां राजन् are accented on their first vowel alone. */
object SubAmantriteParangavatSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.1.2", text = "सुबामन्त्रिते पराङ्गवत् स्वरे",
    hindiExplanation = "आमन्त्रित परे रहते सुबन्त स्वर के लिए उसका अङ्ग माना जाता है।",
    type = SutraType.ATIDESHA, chapter = 2, pada = 1, optional = false, kramaValue = 210002,
    role = SutraRole.Atidesha, action = SutraAction.ATIDESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun joins(words: List<VakyaWord>, at: Int) = words[at].kind == VakyaWordKind.SUBANTA && words[at].parangavat && words.getOrNull(at + 1)?.kind == VakyaWordKind.AMANTRITA

    /** 6.1.198, 8.1.19 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "2.1.2 acts through 6.1.198, 8.1.19.")
}
