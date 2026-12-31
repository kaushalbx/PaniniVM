package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.vartika.adhyaya6.pada4.NavIshthavatVartika
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.156 स्थूलदूरयुवह्रस्वक्षिप्रक्षुद्राणां यणादिपरं पूर्वस्य च गुणः: स्थविष्ठ, दवीयस्, यवीयस्, ह्रसिष्ठ, क्षेपीयस्, क्षोदिष्ठ: what begins with the यण् goes and the vowel before it takes guṇa. */
object SthuladurayuvahrasvakshiprakshudranamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.156", text = "स्थूलदूरयुवह्रस्वक्षिप्रक्षुद्राणां यणादिपरं पूर्वस्य च गुणः",
    hindiExplanation = "स्थूल आदि के यण् से आरम्भ होने वाले अन्त्य भाग का लोप और पूर्व को गुण होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640156,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, blocks = setOf("6.4.155", "6.4.148", "6.4.146", "7.2.115", "7.2.116") /* स्थवयति */,
), DerivationSutra {
    // स्थू-ल, दू-र, यु-वन्, ह्रस्-व, क्षिप्-र, क्षुद्-र.
    private val kept = mapOf("स्थूल" to "स्थो", "दूर" to "दो", "युवन्" to "यो", "ह्रस्व" to "ह्रस्", "क्षिप्र" to "क्षेप्", "क्षुद्र" to "क्षोद्")

    private fun target(state: DerivationState) = (state.bhaJunction()?.takeIf { it.affix.upadesha in ishthemeyas } ?: NavIshthavatVartika.junction(state))?.takeIf { it.stem.surface in kept }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarnaRange(at.stem.id, 0, at.stem.varnas.size, kept.getValue(at.stem.surface).toVarnas(), emptyMap(), sutra).let { if (it.stage < DerivationStage.ANGAKARYA && NavIshthavatVartika.junction(context) != null) it.copy(stage = DerivationStage.ANGAKARYA) else it },
            "6.4.156 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
