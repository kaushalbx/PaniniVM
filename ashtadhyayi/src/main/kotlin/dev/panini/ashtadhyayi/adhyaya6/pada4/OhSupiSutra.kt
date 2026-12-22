package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.83 ओः सुपि: a stem that is a root in उ or ऊ, of more than one vowel and with no cluster before that vowel, has यण् before a vowel-initial सुप्:
 * खलप्वौ, खलप्वः (Kāśikā). Not भू (6.4.85): स्वभुवौ.
 */
object OhSupiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.83",
    text = "ओः सुपि",
    hindiExplanation = "अनेकाच्, असंयोगपूर्व उवर्णान्त धातु को अजादि सुप् परे रहते यण् होता है: खलप्वौ।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640083,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun stem(context: DerivationState): DerivationTerm? = context.dhatuStemBeforeAc()?.first?.takeIf {
        it.varnas.lastOrNull() in setOf(Svara.U, Svara.UU) && anekacAsamyogapurvaStem(it.varnas) && !NaBhuSudhiyohSutra.forbids(it) }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Vyanjana.VA), sutra), "6.4.83 puts व् for the final उवर्ण of ${stem.surface} before a सुप्.")
    }
}
