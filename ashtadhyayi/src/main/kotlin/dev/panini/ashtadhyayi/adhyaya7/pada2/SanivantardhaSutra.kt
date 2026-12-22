package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.49 सनीवन्तर्धभ्रस्जदम्भुश्रिस्वृयूर्णुभरज्ञपिसनाम्: before सन् these roots take इट् optionally: शिश्रयिषति or शिश्रीषति, सिस्वरिषति or सुस्वूर्षति,
 * यियविषति or युयूषति, बिभरिषति or बुभूर्षति, दिदेविषति or दुद्यूषति, अर्दिधिषति or ईर्त्सति, दिदम्भिषति or धिप्सति, जिज्ञपयिषति or ज्ञीप्सति, सिसनिषति or
 * सिषासति; and by the vārttika (on 7.4.54) पिपतिषति or पित्सति, तितनिषति or तितांसति, दिदरिद्रिषति or दिदरिद्रासति (Kāśikā).
 */
object SanivantardhaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.49",
    text = "सनीवन्तर्धभ्रस्जदम्भुश्रिस्वृयूर्णुभरज्ञपिसनाम्",
    hindiExplanation = "इवन्त धातु तथा ऋध्, भ्रस्ज्, दम्भ्, श्रि, स्वृ, यु, ऊर्णु, भृ, ज्ञप्, सन् से परे सन् को विकल्प से इट् होता है: शिश्रयिषति, शिश्रीषति।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720049,
    role = SutraRole.Apavada,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    internal const val WITH_IT = "san:it"
    internal const val WITHOUT_IT = "san:anit"
    private val roots = setOf("01.1044", "01.1081", "02.0027", "09.0011", "01.1045", "01.0979", // श्रि, स्वृ, यु, युञ्, भृञ्, पत्
        "04.0001", "04.0002", "04.0003", "04.0004", "01.0641", // दिव्, सिव्, स्रिव्, ष्ठिव्
        "04.0160", "05.0027", "06.0004", "05.0026", "02.0034", "01.0535", "08.0002", "08.0001", "02.0068") // ऋध्, भ्रस्ज्, दम्भ्, ऊर्णु, सन्, तन्, दरिद्रा
    private const val JNAP = "10.0118"

    override val hasAlternatives = true

    internal fun governs(root: DerivationTerm): Boolean = root.sourceDhatuId in roots || ItSaniVaSutra.names(root)

    private fun names(root: DerivationTerm) = root.sourceDhatuId in roots

    /** Whether [san] takes इट् by this rule; null where the choice is not made here. */
    internal fun decided(san: DerivationTerm): Boolean? =
        if (WITH_IT in san.establishedBySutras) true else if (WITHOUT_IT in san.establishedBySutras) false else null

    private fun san(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.upadesha == "सन्" && it.kind == TermKind.PRATYAYA && !it.itProcessingPending }
        if (index < 1) return null
        // ज्ञप् with its णि counts as the root ज्ञपि.
        val jnapi = context.terms[index - 1].let { it.matchesAffix(SanadiAffix.NIC) && !it.itProcessingPending } && context.terms.getOrNull(index - 2)?.sourceDhatuId == JNAP
        if (!jnapi && (!names(context.terms[index - 1]) || context.terms.any { it.matchesAffix(SanadiAffix.NIC) })) return null
        return context.terms[index].takeIf { decided(it) == null }
    }

    override fun matches(context: DerivationState) = san(context) != null

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val san = requireNotNull(san(state))
        fun marked(mark: String) = state.replaceTerm(san.id, san.copy(establishedBySutras = san.establishedBySutras + mark))
        return listOf(DerivationChange(marked(WITH_IT), "7.2.49: this सन् takes इट् (one option)."),
            DerivationChange(marked(WITHOUT_IT), "7.2.49: this सन् takes no इट् (the other option)."))
    }
}
