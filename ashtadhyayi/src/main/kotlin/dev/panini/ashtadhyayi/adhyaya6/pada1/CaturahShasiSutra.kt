package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.167 चतुरः शसि: चतुर् is accented at its end before शस्: च॒तुरः॑. */
object CaturahShasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.167", text = "चतुरः शसि",
    hindiExplanation = "शस् परे चतुर् अन्तोदात्त होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610167,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.sup?.let { it.stem == "चतुर्" && it.vibhakti == Vibhakti.DVITIYA && it.vacana == Vacana.BAHUVACANA } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.1.167 accents the word with ${step.name}.")
    }
}
