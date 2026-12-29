package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.42 कुरुगार्हपतरिक्तगुर्वसूतजरत्यश्लीलदृढरूपापारेवडवातैतिलकद्रूपण्यकम्बलो दासीभाराणां च: कु॒रुगा॑र्हपतम्, असू॑तजरती, वसु॑नीतिः; पण्य॑कम्बलः as a name (Kāśikā).
 */
object KurugarhapatadiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.42",
    text = "कुरुगार्हपतरिक्तगुर्वसूतजरत्यश्लीलदृढरूपापारेवडवातैतिलकद्रूपण्यकम्बलो दासीभाराणां च",
    hindiExplanation = "कुरुगार्हपत आदि और दासीभार आदि में पूर्वपद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620042,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    /** The gaṇa as the Kāśikā gives it. */
    internal val gana = setOf(
        "कुरु" to "गार्हपत", "वृजि" to "गार्हपत", "रिक्त" to "गुरु", "असूता" to "जरती",
        "असूत" to "जरती", "अश्लील" to "दृढरूपा", "अश्लीला" to "दृढरूपा", "पारे" to "वडवा",
        "तैतिल" to "कद्रू", "पण्य" to "कम्बल", "दासी" to "भार", "देव" to "हूति",
        "देव" to "जूति", "देव" to "सूति", "देव" to "नीति", "वसु" to "नीति",
        "ओष" to "धि", "चन्द्र" to "मस्",
    )

    private fun governs(s: SamasaSvara): Boolean =
        s.first to s.second in gana && (s.second != "कम्बल" || SamasaSense.SAMJNA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.42: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
