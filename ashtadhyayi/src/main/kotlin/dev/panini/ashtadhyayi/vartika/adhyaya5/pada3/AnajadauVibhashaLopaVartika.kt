package dev.panini.ashtadhyayi.vartika.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya5.pada3.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 5.3.83: देवक beside देवदत्तक. */
object AnajadauVibhashaLopaVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:5.3.83:anajadau-vibhasha", text = "अनजादौ विभाषा लोपो वक्तव्यः",
    hindiExplanation = "जो प्रत्यय अजादि नहीं है उसके परे भी नाम के दूसरे स्वर के बाद का भाग विकल्प से लुप्त होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, kramaValue = 530083, optional = true,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val source = SutraSource.Vartika("5.3.83", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/5/5.3.83.htm")

    override val appliesByDefault = false

    private fun stem(state: DerivationState) = state.newTaddhita()?.takeIf { (stem, affix) -> affix.createdBySutra == "5.3.76" && state.says(DerivationalEnvironment.MANUSHYA_NAMAN) &&
        !affix.itProcessingPending && sutra !in state.appliedSutras && stem.keptBefore(2) < stem.varnas.size &&
        // कुबेरक would lose the vowel before क.
        stem.varnas[stem.keptBefore(2) - 1] is dev.panini.shiksha.Svara }?.first

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState) = requireNotNull(stem(context)).let { stem ->
        val kept = stem.keptBefore(2)
        DerivationChange(context.deleteTermVarnas(stem.id, kept, stem.varnas.size - kept, sutra), "$text elides what follows the second vowel of ${stem.surface}.")
    }

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "$number declined.", applied = false))
}
