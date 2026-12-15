package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * अहन् itself, n-final as a pada (8.1.16 पदस्य). The Kāśikā excludes a लाक्षणिक अहन् (a + हन्), so the word is
 * known by its upadeśa, never by its letters. These two sūtras are apavādas of 8.2.7 नलोपः प्रातिपदिकान्तस्य: the
 * sūtra's own न-final form shows that the n is not deleted.
 */
internal object Ahan {
    fun isAhan(term: DerivationTerm) = term.kind == TermKind.PRATIPADIKA && term.upadesha == "अहन्" &&
        term.varnas.lastOrNull() == Vyanjana.NA

    /** The term after अहन् is a sup (अहन् + भ्याम्): 8.2.68. */
    fun beforeSup(context: DerivationState): DerivationTerm? = context.terms.zipWithNext().firstOrNull { (stem, next) ->
        isAhan(stem) && next.isSvadiAffix() && next.varnas.firstOrNull() is Vyanjana
    }?.first

    /** अहन् stands as a pada with no sup after it (अहन् + ददाति, or a compound's first member): 8.2.69 रोऽसुपि. */
    fun notBeforeSup(context: DerivationState): DerivationTerm? = context.terms.withIndex().firstOrNull { (index, stem) ->
        val next = context.terms.getOrNull(index + 1)
        isAhan(stem) && context.samjnas.any { it.targetId == stem.id && it.samjna == Samjna.PADA } &&
            (next == null || !next.isSvadiAffix())
    }?.value
}

/** 8.2.68 अहन्: रुँ for the n of अहन् as a pada before a sup. Kāśikā: अहोभ्याम्, अहोभिः. */
object AhanSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.68", text = "अहन्",
    hindiExplanation = "अहन् पद के नकार के स्थान पर रुँ आदेश होता है (अहोभ्याम्)।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820068,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.RUTVA,
), DerivationSutra {
    override fun matches(context: DerivationState) = Ahan.beforeSup(context) != null
    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.substituteFinalVarnaWithRutva(requireNotNull(Ahan.beforeSup(context)).id, number),
        "8.2.68 substitutes रुँ for the न् of the pada अहन्.")
}

/** 8.2.69 रोऽसुपि: र् (not रुँ) for the n of अहन् when no sup follows. Kāśikā: अहर्ददाति, अहर्भुङ्क्ते; अहरहः, अहर्गणः. */
object RoAsupiSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.69", text = "रोऽसुपि",
    hindiExplanation = "सुप् परे न होने पर अहन् के नकार के स्थान पर रेफ आदेश होता है (अहर्ददाति)।",
    type = SutraType.APAVADA, chapter = 8, pada = 2, optional = false, kramaValue = 820069,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.RUTVA, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override fun matches(context: DerivationState) = Ahan.notBeforeSup(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(Ahan.notBeforeSup(context))
        return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Vyanjana.RA), sutra),
            "8.2.69 substitutes र् for the न् of अहन् with no sup after it.")
    }
}
