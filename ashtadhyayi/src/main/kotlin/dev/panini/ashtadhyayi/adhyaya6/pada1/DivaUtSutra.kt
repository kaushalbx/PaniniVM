package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.131 दिव उत्: उ for the व् of the prātipadika दिव् as a pada (पदस्य from 6.1.109 एङः पदान्तादति). Kāśikā:
 * द्युभ्याम्, द्युभिः, द्युकामः; not the dhātu दिवुँ, and not before a vowel, where it is no pada (दिवौ, दिवः). The
 * तपर उत् is short. It is the apavāda of 6.1.66 लोपो व्योर्वलि.
 */
object DivaUtSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.131", text = "दिव उत्",
    hindiExplanation = "पदान्त दिव् प्रातिपदिक के वकार के स्थान पर उकार आदेश होता है (द्युभ्याम्)।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610131,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    priority = SutraPriority.APAVADA,
), DerivationSutra {
    internal fun isDiv(term: DerivationTerm) = term.kind == TermKind.PRATIPADIKA && term.upadesha == "दिव्"

    private val ajadiSup = setOf("औ", "जस्", "अम्", "औट्", "शस्", "टा", "ङे", "ङसि", "ङस्", "ओस्", "आम्", "ङि")

    private fun target(context: DerivationState) = context.terms.firstOrNull { term ->
        isDiv(term) && term.varnas.lastOrNull() == Vyanjana.VA &&
            context.samjnas.any { it.targetId == term.id && it.samjna == Samjna.PADA } &&
            // पदस्येति किम्? दिवौ, दिवः: before a vowel-initial case ending the stem is no pada (1.4.18), so दिवा, not द्युना.
            context.terms.last().let { it === term || it.upadesha !in ajadiSup }
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val term = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(term.id, term.varnas.lastIndex, listOf(Svara.U), sutra),
            "6.1.131 substitutes उ for the व् of the pada दिव्.")
    }
}
