package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.75 अस्थिदधिसक्थ्यक्ष्णामनङुदात्तः: before a vowel-initial ending of the third case on, the last sound of the neuters अस्थि, दधि, सक्थि and अक्षि becomes अन्:
 * दध्ना, अस्थ्ने, अक्ष्णः (Kāśikā); 6.4.134 then drops its अ. Not in दधिनी, which is not of the third case, nor in दधिभ्याम्. A stem that ends in one of them is
 * taken too (परमदध्ना); the Kāśikā's प्रियदध्ना of a man, where the whole is no neuter, is not given.
 */
object AsthidadhisakthyaksnamAnangUdattahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.75",
    text = "अस्थिदधिसक्थ्यक्ष्णामनङुदात्तः",
    hindiExplanation = "तृतीया आदि अजादि विभक्ति परे रहते अस्थि, दधि, सक्थि और अक्षि को अनङ् आदेश होता है: दध्ना, अक्ष्णा।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710075,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    // It is later than 7.1.54 (दध्नाम्) and an exception to 7.1.73 and to the rules for a stem in इ.
    blocks = setOf("7.1.54", "7.1.73", "7.1.74", "7.3.111", "7.3.119", "7.3.120"),
), DerivationSutra {
    private val stems = listOf("अस्थि", "दधि", "सक्थि", "अक्षि").map { it.toVarnas() }

    private fun stem(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras) return null
        val affix = context.terms.last()
        val sup = affix.sourceSupAffix ?: return null
        if (sup.vibhakti in setOf(Vibhakti.PRATHAMA, Vibhakti.DVITIYA) || affix.varnas.firstOrNull() !is Svara) return null
        return named(context)
    }

    /** The stem is one of the four, so 7.3.120 leaves its टा to this rule even while the ट् still stands. */
    fun named(context: DerivationState): DerivationTerm? {
        if (!HasMorphosyntax(linga = Linga.NAPUMSAKA).matches(context)) return null
        return context.terms.getOrNull(context.terms.size - 2)?.takeIf { stem -> stems.any { stem.varnas.takeLast(it.size) == it } }
    }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Svara.A, Vyanjana.NA), sutra).copy(stage = DerivationStage.ANGAKARYA),
            "7.1.75 puts अनङ् for the last sound of ${stem.surface} before a vowel-initial ending.")
    }
}
