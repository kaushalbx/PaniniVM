package dev.panini.ashtadhyayi.vartika.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya6.pada1.*
import dev.panini.derivation.*
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 6.1.76: in the Veda the तुक् of 6.1.73 is optional after विश्वजन and न: विश्वजनच्छत्रम्, विश्वजनछत्रम्; न च्छायाम्, न छायाम्. */
object VishvajanadinamVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:6.1.76:vishvajanadi", text = "विश्वजनादीनां छन्दसि वा तुगागमो भवतीति वक्तव्यम्",
    hindiExplanation = "छन्द में विश्वजन आदि के बाद छ परे तुक् विकल्प से होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610076, priority = SutraPriority.APAVADA,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.VARNA, stage = SutraStage.VOWEL_SANDHI, blocks = setOf("6.1.73"),
), DerivationSutra {
    override val source = SutraSource.Vartika("6.1.76", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/6/6.1.76.htm")

    private val words = listOf("विश्वजन", "न").map { it.toVarnas() }

    override val hasAlternatives = true

    private fun site(state: DerivationState) = if (sutra in state.appliedSutras || !state.context.has(DerivationalEnvironment.CHANDAS)) null
        else state.cheTukSites().firstOrNull { site -> site.cha.index == 0 && state.terms.single { it.id == site.vowel.termId }.varnas in words }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val site = requireNotNull(site(state))
        return listOf(DerivationChange(state.insertTuk(site, sutra), "$text: तुक् before छ्."),
            DerivationChange(state.blockSutra("6.1.73", number).retainTermVarna(site.cha.termId, 0, dev.panini.shiksha.Vyanjana.CHA, sutra), "$text is optional: no तुक्."))
    }
}
