package dev.panini.ashtadhyayi.vartika.adhyaya2.pada4

import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.derivation.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 2.4.54: विचक्षण, नृचक्षस्. */
object AsanayoshCaPratishedhahVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:2.4.54:asanayoh", text = "असनयोश्च प्रतिषेधो वक्तव्यः",
    hindiExplanation = "अस् और अन परे चक्षिङ् को ख्याञ् आदेश नहीं होता: विचक्षण, नृचक्षस्।",
    type = SutraType.NISHEDHA, chapter = 2, pada = 4, optional = false, kramaValue = 240054,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DHATU,
), DerivationSutra {
    override val source = SutraSource.Vartika("2.4.54", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/2/2.4.54.htm")

    private val anas = setOf("युच्", "ल्यु", "ल्युट्", "असुँन्", "असिँ")

    /** 2.4.54 asks it. */
    internal fun keeps(state: DerivationState) = VartikaSetting.on && (state.context.krtWords?.affix in anas || state.terms.any { it.upadesha in anas })

    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "$sutra is asked by 2.4.54.")
}
