package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.154 तुरिष्ठेमेयःसु: आसुतिं करिष्ठः, विजयिष्ठः, दोहीयसी धेनुः. */
object TurIshthemeyassuSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.154", text = "तुरिष्ठेमेयःसु",
    hindiExplanation = "इष्ठन्, इमनिच्, ईयसुन् परे तृ का लोप होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640154,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.155"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.bhaJunction()?.takeIf { it.affix.upadesha in ishthemeyas && it.stem.varnas.takeLast(2) == listOf(Vyanjana.TA, Svara.R) }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(target(context)).let { context.deleteTermVarnas(it.stem.id, it.stem.varnas.size - 2, 2, sutra) }, "6.4.154 drops the whole तृ.")
}
