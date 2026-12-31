package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.4.41 शाच्छोरन्यतरस्याम्: शो and छो may take इ before a kit affix in त्: निशितम्, निशातम्; अवच्छितम्, अवच्छातम्. */
object SacchoranyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.41", text = "शाच्छोरन्यतरस्याम्",
    hindiExplanation = "शो और छो को तकारादि कित् परे विकल्प से इ होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 4, optional = true, kramaValue = 740041,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun site(context: DerivationState) = rootBeforeTiKit(context, setOf("शो", "छो"))?.takeIf { it.varnas.last() == Svara.AA }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(site(context)).let { context.replaceTermVarna(it.id, it.varnas.lastIndex, listOf(Svara.I), sutra) }, "7.4.41 replaces the final आ with इ before the त-initial kit affix.")

    override fun applyAll(state: DerivationState) = if (state.says(DerivationalEnvironment.VRATA)) listOf(apply(state)) // श्यतेरित्त्वं व्रते नित्यम्: संशितव्रत.
        else listOf(apply(state), DerivationChange(state, "7.4.41 declined.", applied = false))
}
