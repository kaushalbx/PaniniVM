package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 1.2.2 विज इट्: उद्विजिता, उद्विजितुम्; but उद्वेजनम्, which has no इट् (Kāśikā). 7.3.86 asks [forbidsGuna].
 */
object VijaItSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.2",
    text = "विज इट्",
    hindiExplanation = "विज् से परे इडादि प्रत्यय ङित् माना जाता है, इसलिए गुण नहीं होता: उद्विजिता।",
    type = SutraType.NITYA,
    chapter = 1,
    pada = 2,
    optional = false,
    kramaValue = 120002,
    role = SutraRole.Atidesha,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    /** The root is ओविजी and the affix after it begins with इट्. */
    fun forbidsGuna(context: DerivationState): Boolean = context.terms.any { it.id == "it-agama" } &&
        context.terms.any { it.kind == TermKind.DHATU && it.sourceDhatuId in setOf("06.0009", "07.0023") }

    /** It acts only through the guṇa rule that asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.2 makes the affix ṅit.")
}
