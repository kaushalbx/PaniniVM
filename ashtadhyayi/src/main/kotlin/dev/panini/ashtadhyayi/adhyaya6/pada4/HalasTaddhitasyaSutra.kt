package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.150 हलस्तद्धितस्य: before ई the य् of a taddhita goes after a consonant: गार्गी, वात्सी. Not in कारिकेयी, where a vowel stands before it, nor in
 * वैद्यी, whose य् is not a taddhita's.
 */
object HalasTaddhitasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.150",
    text = "हलस्तद्धितस्य",
    hindiExplanation = "हल् के बाद तद्धित के उपधा यकार का लोप होता है, ई परे।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640150,
    priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.148"),
    stage = SutraStage.ANGAKARYA,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private val withYa = setOf("यञ्", "ण्य", "ञ्य", "यत्", "ण्यत्", "य", "ष्यञ्", "ञ्यङ्")

    private fun target(state: DerivationState): TaddhitaJunction? = state.bhaBeforeNgi()?.takeIf {
        val sounds = it.stem.varnas
        it.stem.sourceSuffixUpadeshas.any(withYa::contains) && sounds.takeLast(2) == listOf(Vyanjana.YA, Svara.A) && sounds.getOrNull(sounds.size - 3) is Vyanjana
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.deleteTermVarnas(at.stem.id, at.stem.varnas.size - 2, 1, sutra), "6.4.150 drops the य् of ${at.stem.surface} before ई.")
    }
}
