package dev.panini.ashtadhyayi.vartika.adhyaya2.pada4

import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.derivation.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 2.4.54: संचक्ष्य, to be shunned. */
object VarjanePratishedhahVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:2.4.54:varjane", text = "वर्जने प्रतिषेधो वक्तव्यः",
    hindiExplanation = "छोड़ने के अर्थ में चक्षिङ् को ख्याञ् आदेश नहीं होता: संचक्ष्याः दुर्जनाः।",
    type = SutraType.NISHEDHA, chapter = 2, pada = 4, optional = false, kramaValue = 240054,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DHATU,
), DerivationSutra {
    override val source = SutraSource.Vartika("2.4.54", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/2/2.4.54.htm")

    /** 2.4.54 asks it. */
    internal fun keeps(state: DerivationState) = VartikaSetting.on && state.context.has(DerivationalEnvironment.VARJANIYA)

    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "$sutra is asked by 2.4.54.")
}
