package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.140 आतो धातोः: the आ of a stem that is a root in आ is dropped when the stem is भ (before a vowel-initial सुप् other than a
 * सर्वनामस्थान): कीलालपः पश्य, कीलालपा, शुभंयः (Kāśikā).
 */
object AtoDhatohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.140",
    text = "आतो धातोः",
    hindiExplanation = "भसंज्ञक, आकारान्त धातु के आ का लोप होता है: गोपः (शस्), गोपा (टा)।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640140,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun stem(context: DerivationState): DerivationTerm? = context.dhatuStemBeforeAc()?.takeIf { (stem, affix) ->
        stem.varnas.lastOrNull() == Svara.AA && !affix.hasSarvanamasthanaSupIdentity() }?.first

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        return DerivationChange(context.deleteTermVarnas(stem.id, stem.varnas.lastIndex, 1, sutra), "6.4.140 drops the आ of the root stem ${stem.surface}.")
    }
}
