package dev.panini.ashtadhyayi.vartika.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource
import dev.panini.shiksha.toVarnas

/** Vārttika on 6.1.63: नस्य, नस्तः; but नासिक्य of a sound or a town (यति वर्णनगरयोर्नेति वक्तव्यम्). */
object NasNasikayahVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:6.1.63:nas-nasikayah", text = "नस् नासिकाया यत्तस्क्षुद्रेषु",
    hindiExplanation = "यत् और तस् परे नासिका को नस् होता है, वर्ण और नगर के अर्थ में यत् परे नहीं।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, kramaValue = 610063, optional = false,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA, stage = SutraStage.ANGAKARYA, blocks = setOf("6.4.148"),
), DerivationSutra {
    override val source = SutraSource.Vartika("6.1.63", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/6/6.1.63.htm")

    private fun stem(state: DerivationState) = state.takeIf { sutra !in it.appliedSutras && it.terms.size == 2 }?.terms?.let { (stem, affix) ->
        stem.takeIf { it.kind == TermKind.PRATIPADIKA && it.surface == "नासिका" && !affix.itProcessingPending && (affix.upadesha in setOf("तसिँ", "तसिल्") ||
            affix.upadesha == "यत्" && !state.says(DerivationalEnvironment.NAGARA) && !state.says(DerivationalEnvironment.VARNA_ARTHA)) } }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState) = requireNotNull(stem(context)).let { stem ->
        DerivationChange(context.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, "नस्".toVarnas(), emptyMap(), sutra), "$text: नस् stands for ${stem.surface}.") }
}
