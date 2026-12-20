package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.121 थलि च सेटि: before थल् with इट् too the अ of 6.4.120 becomes ए and the abhyāsa goes: पेचिथ, शेकिथ; but पपक्थ without
 * इट्, and चकणिथ, where the abhyāsa has a substitute (Kāśikā).
 */
object ThaliCaSetiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.121",
    text = "थलि च सेटि",
    hindiExplanation = "सेट् थल् परे रहते भी एकहल्मध्य अकार को एकार और अभ्यास का लोप होता है: पेचिथ, शेकिथ।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640121,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState) = context.setThal() && AtaEkahalmadhyeAnadesaderLitiSutra.governs(context)

    override fun apply(context: DerivationState) = DerivationChange(
        context.withEtva(context.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }, sutra),
        "6.4.121 gives the root ए and drops the abhyāsa.")
}
