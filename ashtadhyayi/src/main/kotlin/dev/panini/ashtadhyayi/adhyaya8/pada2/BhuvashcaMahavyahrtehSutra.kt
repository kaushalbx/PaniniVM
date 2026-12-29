package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.2.71 भुवश्च महाव्याहृतेः: in the Veda the final स् of भुवस्, when it is the mahāvyāhṛti (the middle region) and not a case form of भू, becomes र् as well as
 * रुँ: भुव इत्यन्तरिक्षम् / भुवरित्यन्तरिक्षम्. The speaker states that it is the mahāvyāhṛti.
 */
object BhuvashcaMahavyahrtehSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.71",
    text = "भुवश्च महाव्याहृतेः",
    hindiExplanation = "छन्द में महाव्याहृति भुवस् के पदान्त स् को रुँ या र् होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 2,
    optional = true,
    kramaValue = 820071,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.RUTVA,
    blocks = setOf("8.2.66"),
), DerivationSutra {
    override val hasAlternatives = true
    override val appliesByDefault = false

    private fun target(context: DerivationState): DerivationTerm? = SasajusoRuhSutra.target(context)?.takeIf { it.varnas == bhuvas && context.context.has(DerivationalEnvironment.CHANDAS) && context.context.has(DerivationalEnvironment.MAHAVYAHRTI) }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val word = requireNotNull(target(state))
        return listOf(
            DerivationChange(state.replaceTermVarna(word.id, word.varnas.lastIndex, listOf(Vyanjana.RA), sutra), "8.2.71: the final स् of the mahāvyāhṛti भुवस् becomes र् (the other option)."),
            DerivationChange(state, "8.2.71 declined: 8.2.66 gives रुँ.", applied = false),
        )
    }

    private val bhuvas = "भुवस्".toVarnas()
}
