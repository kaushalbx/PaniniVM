package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 3.2.71: where the stem is a pada, श्वेतवाह्, उक्थशास्, पुरोडाश् end in अस्: श्वेतवाः, श्वेतवोभ्याम्, श्वेतवोभिः; but श्वेतवाहौ, श्वेतवाहः. */
object ShvetavahadinamDasVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:3.2.71:shvetavahadinam-das", text = "श्वेतवहादीनां डस्पदस्येति वक्तव्यम्",
    hindiExplanation = "श्वेतवाह् आदि को पद में डस् होता है।",
    type = SutraType.APAVADA, chapter = 3, pada = 2, optional = false, kramaValue = 710001, // It is read where the pada is made: 3.1.91 governs only what follows a root.
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val source = SutraSource.Vartika("3.2.71", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/3/3.2.71.htm")
    private val inPada = mapOf("श्वेतवाह्" to "श्वेतवस्", "उक्थशास्" to "उक्थशस्", "पुरोडाश्" to "पुरोडस्")
    private val nonPada = setOf("औ", "जस्", "अम्", "औट्", "शस्", "टा", "ङे", "ङसिँ", "ङसि", "ङस्", "ओस्", "आम्", "ङि")
    private fun site(state: DerivationState) = state.terms.takeLast(2).takeIf { it.size == 2 && it[1].sourceSupAffix != null && it[1].upadesha !in nonPada }?.first()?.takeIf { it.upadesha in inPada }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = requireNotNull(site(context)).let { stem -> inPada.getValue(requireNotNull(stem.upadesha)).let { other ->
        DerivationChange(context.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, other.toVarnas(), emptyMap(), sutra).let { made -> made.replaceTerm(stem.id, made.terms.first { it.id == stem.id }.copy(upadesha = other)) }, "$text: $other for ${stem.surface} as a pada.") } }
}
