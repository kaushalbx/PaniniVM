package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.6 जक्षित्यादयः षट्: जक्ष् and the six roots after it (जागृ, दरिद्रा, चकास्, शास्, दीधी, वेवी) are called अभ्यस्त though they are not doubled: जक्षति, जाग्रति,
 * दरिद्रति, चकासति, शासति (Kāśikā). The rules for an abhyasta ask [DerivationState.isAbhyasta].
 */
object JakshityadayahShatSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.6",
    text = "जक्षित्यादयः षट्",
    hindiExplanation = "जक्ष् और उसके बाद की छह धातुएँ भी अभ्यस्त कहलाती हैं: जक्षति, जाग्रति, दरिद्रति।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610006,
    role = SutraRole.Samjna,
    action = SutraAction.SAMJNA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val roots = setOf("02.0066", "02.0067", "02.0068", "02.0069", "02.0070", "02.0071", "02.0072")

    internal fun governs(root: DerivationTerm) = root.sourceDhatuId in roots

    /** It acts only by what the abhyasta rules read. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.6 counts the root as abhyasta.")
}

/** उभे अभ्यस्तम् (6.1.5), a root with its abhyāsa, or one of 6.1.6. */
internal fun DerivationState.isAbhyasta(): Boolean = samjnas.any { it.targetId == "abhyasa" && it.samjna == Samjna.ABHYASA } ||
    terms.any { it.kind == TermKind.DHATU && JakshityadayahShatSutra.governs(it) && effectiveContext.requestedSanadi.isEmpty() }
