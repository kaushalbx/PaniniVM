package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.4.34 अशनायोदन्यधनाया बुभुक्षापिपासागर्धेषु: before क्यच् अशन is अशना for hunger, उदक is उदन् for thirst and धन is धना for greed: अशनायति, उदन्यति, धनायति. */
object AshanayodanyadhanayaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.34", text = "अशनायोदन्यधनाया बुभुक्षापिपासागर्धेषु",
    hindiExplanation = "भूख, प्यास और लोभ के अर्थ में अशनाय, उदन्य और धनाय निपातित हैं।",
    type = SutraType.APAVADA, chapter = 7, pada = 4, optional = false, kramaValue = 740034,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.4.33", "7.4.25", "8.2.7"),
), DerivationSutra {
    private val forms = mapOf("अशन" to ("अशना" to DerivationalEnvironment.BUBHUKSHA), "उदक" to ("उदन्" to DerivationalEnvironment.PIPASA), "धन" to ("धना" to DerivationalEnvironment.GARDHA))
    private fun site(context: DerivationState) = kyacStem(context, forms.keys)?.takeIf { context.says(forms.getValue(it.upadesha).second) }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(site(context)).let { context.replaceTermVarnaRange(it.id, 0, it.varnas.size, forms.getValue(it.upadesha).first.toVarnas(), emptyMap(), sutra) }, "7.4.34 gives the stem that the sense asks for.")
}
