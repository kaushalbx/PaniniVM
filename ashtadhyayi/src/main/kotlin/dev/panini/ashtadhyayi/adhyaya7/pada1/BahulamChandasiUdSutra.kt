package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.103 बहुलं छन्दसि: in the Veda a root in ॠ has उर् after other sounds than a labial too: ततुरि, जगुरि. It is given before कि, where the Kāśikā shows it.
 */
object BahulamChandasiUdSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.103",
    text = "बहुलं छन्दसि",
    hindiExplanation = "छन्द में ॠकारान्त धातु को बहुल रूप से उर् होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false, blocks = setOf("7.1.100", "7.4.11", "6.4.122"),
    kramaValue = 710103,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val affix = context.terms.indexOfFirst { it.id == "krt" && it.upadesha == "कि" }
        if (!context.context.has(DerivationalEnvironment.CHANDAS) || context.terms.none { it.id == "abhyasa" }) return null
        return context.terms.getOrNull(affix - 1)?.takeIf { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.varnas.lastOrNull() == Svara.RR }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.U, Vyanjana.RA), sutra), "7.1.103 puts उर् for the ॠ of ${root.surface}.")
    }}
