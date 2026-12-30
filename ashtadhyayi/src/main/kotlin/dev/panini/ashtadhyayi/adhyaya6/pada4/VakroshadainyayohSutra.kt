package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.61 वाऽऽक्रोशदैन्ययोः: क्षितायुरेधि, क्षीणायुरेधि; क्षितोऽयं तपस्वी, क्षीणोऽयं तपस्वी. */
object VakroshadainyayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.61", text = "वाऽऽक्रोशदैन्ययोः",
    hindiExplanation = "कोसने और दीनता में क्त परे क्षि को विकल्प से दीर्घ होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640061,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false

    /** The root and the kṛt affix right after it. */
    private fun site(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (root, affix) -> root.kind == TermKind.DHATU && root.id != "abhyasa" && !affix.itProcessingPending && root.varnas == "क्षि".toVarnas() && affix.upadesha == "क्त" }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && (context.says(DerivationalEnvironment.AKROSHA) || context.says(DerivationalEnvironment.DAINYA)) && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(site(context)).first.let { context.replaceTermVarna(it.id, it.varnas.lastIndex, listOf(Svara.II), sutra) }, "6.4.61 lengthens क्षि before क्त in cursing or pity.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.4.61 declined.", applied = false))
}
