package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.75 णिजां त्रयाणां गुणः श्लौ: in श्लु the abhyāsa of निज्, विज् and विष् takes guṇa: नेनेक्ति, वेवेक्ति, वेवेष्टि; but निनेज in लिट् (Kāśikā).
 */
object NijamTrayanamGunahShlauSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.75",
    text = "णिजां त्रयाणां गुणः श्लौ",
    hindiExplanation = "श्लु में निज्, विज् और विष् के अभ्यास को गुण होता है: नेनेक्ति, वेवेक्ति, वेवेष्टि।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740075,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun abhyasa(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || context.droppedTerms.none { it.upadesha == "शप्" && it.deletionType == LopaType.SHLU }) return null
        if (context.terms.none { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId in setOf("03.0012", "03.0013", "03.0014") }) return null
        return context.terms.firstOrNull { it.id == "abhyasa" && it.varnas.lastOrNull() == Svara.I && context.samjnas.any { s -> s.targetId == it.id && s.samjna == Samjna.ABHYASA } }
    }

    override fun matches(context: DerivationState) = abhyasa(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val abhyasa = requireNotNull(abhyasa(context))
        return DerivationChange(context.replaceTermVarna(abhyasa.id, abhyasa.varnas.lastIndex, listOf(Svara.E), sutra), "7.4.75 gives the abhyāsa guṇa.")
    }
}
