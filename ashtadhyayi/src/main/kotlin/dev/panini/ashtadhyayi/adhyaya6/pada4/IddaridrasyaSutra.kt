package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya6.pada1.isAbhyasta
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.114 इद्दरिद्रस्य: the आ of दरिद्रा becomes इ before a consonant-initial kit or ṅit sārvadhātuka: दरिद्रितः, दरिद्रिवः; but दरिद्रति, दरिद्राति (Kāśikā).
 */
object IddaridrasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.114",
    text = "इद्दरिद्रस्य",
    hindiExplanation = "हलादि कित्-ङित् सार्वधातुक परे दरिद्रा के आ को इ होता है: दरिद्रितः।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640114,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        if (context.terms.any { it.upadesha == "सन्" }) return null // अदिदरिद्रासताम्
        // In the passive यक् comes between, and it is ārdhadhātuka: दरिद्र्यते.
        if (context.effectiveContext.rupa.prayoga in setOf(dev.panini.core.Prayoga.KARMANI, dev.panini.core.Prayoga.BHAVE)) return null
        if (listOf("6.4.112", "6.4.113", "6.4.114", "6.4.115", "6.4.116", "6.4.117", "6.4.118").any { it in context.appliedSutras } || "6.4.1" !in context.activeAdhikaras || !context.isAbhyasta()) return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId == "02.0068" } ?: return null
        return root.takeIf { it.varnas.lastOrNull() in setOf(Svara.AA, Svara.II) && isKngitSarvadhatuka(context, it) && nextInitial(context, it) is Vyanjana }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.I), sutra), "6.4.114 gives दरिद्रा a final इ.")
    }
}
