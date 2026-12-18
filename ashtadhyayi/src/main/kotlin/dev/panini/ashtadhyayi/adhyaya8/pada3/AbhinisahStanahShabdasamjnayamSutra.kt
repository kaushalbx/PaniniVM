package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.86 अभिनिसः स्तनः शब्दसंज्ञायाम्: when the word names a sound (stated by the speaker), the स् of स्तन् after अभिनिस् optionally becomes ष्: अभिनिष्टानः / अभिनिस्तानः.
 */
internal object AbhinisahStanahShabdasamjnayamSutra : ShatvaSutra("8.3.86", "अभिनिसः स्तनः शब्दसंज्ञायाम्",
    "किसी ध्वनि के नाम में अभिनिस् के बाद स्तन् धातु के सकार को विकल्प से षकार होता है, जैसे अभिनिष्टानः, अभिनिस्तानः।", 830086, vibhasha = true) {
    override fun site(state: DerivationState): SaSite? =
        if (DerivationalEnvironment.SHABDA_SAMJNA !in state.context.environments) null else state.padadiSa({ it.upadesha == "अभिनिस्" || (it.upadesha == "निस्" && state.previousTerm(it)?.upadesha == "अभि") }, startsWithAny("स्तन", "स्तान"), compound = true, upasarga = true)
}
