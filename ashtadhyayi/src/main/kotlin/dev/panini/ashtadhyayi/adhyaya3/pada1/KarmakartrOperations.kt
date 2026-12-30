package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.says
import dev.panini.core.*
import dev.panini.derivation.*

/** The object is itself told as the agent (3.1.87): भिद्यते काष्ठं स्वयमेव. */
internal fun DerivationState.isKarmakartari() = says(DerivationalEnvironment.KARMAKARTR) || says(DerivationalEnvironment.TAPAH_KARMAN)

/** The root before च्लि and त of लुङ्, where 3.1.60–3.1.66 speak of चिण्, whatever the voice. */
internal fun DerivationState.cinSite(): CliSite? {
    if (effectiveContext.rupa.lakara != Lakara.LUNG) return null
    val index = terms.indexOfFirst { it.upadesha == "च्लि" }
    if (index <= 0 || !terms.last().hasCurrentAffix(TingAffix.TA)) return null
    val root = terms.take(index).lastOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
    return CliSite(root, terms[index], terms.last())
}
