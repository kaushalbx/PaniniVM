package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.73 इकोऽचि विभक्तौ: a neuter stem in इ, उ or ऋ takes नुम् before a vowel-initial case ending: त्रपुणी, जतुनी, त्रपुणे (Kāśikā). Before आम्
 * the नुट् of 7.1.54 comes instead (वारीणाम्). The optional masculine forms of 7.1.74 (शुचये beside शुचिने) are not given.
 */
object IkociVibhaktauSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.73",
    text = "इकोऽचि विभक्तौ",
    hindiExplanation = "अजादि विभक्ति परे रहते इगन्त नपुंसक अङ्ग को नुम् आगम होता है: वारिणी, मधुनी, वारिणे।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710073,
    role = SutraRole.Apavada,
    action = SutraAction.AGAMA,
    scope = SutraScope.DHATU,
    // गुणेभ्यो नुम् पूर्वविप्रतिषेधेन (vārttika): वारिणे, not *वारये.
    blocks = setOf("7.3.108", "7.3.110", "7.3.111", "7.3.118", "7.3.119"),
), DerivationSutra {
    private fun stem(context: DerivationState): DerivationTerm? {
        if (!HasMorphosyntax(linga = Linga.NAPUMSAKA).matches(context) || sutra in context.appliedSutras || "7.1.77" in context.appliedSutras) return null
        val affix = context.terms.last()
        if (affix.sourceSupAffix == null || affix.itProcessingPending || affix.upadesha in setOf("आम्", "अम्") || affix.upadesha == "शि" || affix.varnas.firstOrNull() !is Svara) return null
        if (TrtiyadishuBhashitapumskamSutra.pending(context)) return null
        return context.terms.getOrNull(context.terms.size - 2)?.takeIf { it.varnas.lastOrNull() in setOf(Svara.I, Svara.U, Svara.R) && !TrtiyadishuBhashitapumskamSutra.masculine(it) }
    }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        return DerivationChange(context.insertTermVarnas(stem.id, stem.varnas.size, listOf(Vyanjana.NA), sutra).copy(stage = DerivationStage.ANGAKARYA),
            "7.1.73 adds नुम् to the neuter stem ${stem.surface} before a vowel-initial ending.")
    }
}
