package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.42 शदेरगतौ तः: when it does not mean moving (`AGATI`), the द् of शद् is त् before णि: पुष्पाणि शातयति; but गाः शादयति गोपालकः
 * (Kāśikā).
 */
object ShaderAgatauTahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.42",
    text = "शदेरगतौ तः",
    hindiExplanation = "गति से भिन्न अर्थ में णि परे रहते शद् के द् को त् होता है: शातयति।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730042,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) }
        if (nic < 1 || DerivationalEnvironment.AGATI !in context.effectiveContext.environments) return null
        return context.terms[nic - 1].takeIf { it.sourceDhatuId in setOf("01.0991", "06.0164") && it.varnas.lastOrNull() == Vyanjana.DA }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.TA), sutra), "7.3.42 replaces the द् of शद् with त् before णि.")
    }
}
