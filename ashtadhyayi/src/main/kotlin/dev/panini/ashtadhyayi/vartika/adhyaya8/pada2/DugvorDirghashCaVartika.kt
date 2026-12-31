package dev.panini.ashtadhyayi.vartika.adhyaya8.pada2

import dev.panini.ashtadhyayi.adhyaya8.pada2.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 8.2.44: आदून, विगून. The root is दु गतौ, and not टुदु, which has a marker (Siddhāntakaumudī): दुत. */
object DugvorDirghashCaVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:8.2.44:dugvor-dirghah", text = "दुग्वोर्दीर्घश्चेति वक्तव्यम्",
    hindiExplanation = "दु और गु से परे निष्ठा के त को न होता है और धातु का स्वर दीर्घ होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, kramaValue = 820044, optional = false,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PRATYAYA, stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    override val source = SutraSource.Vartika("8.2.44", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/8/8.2.44.htm")

    private fun site(context: DerivationState) = context.nisthaSite()?.takeIf { it.id == "01.1094" || it.id == "06.0134" }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = requireNotNull(site(context)).let { site ->
        DerivationChange(context.nisthaNatva(site, sutra).replaceTermVarna(site.root.id, site.root.varnas.lastIndex, listOf(Svara.UU), sutra), "$text: न and a long vowel after ${site.root.surface}.")
    }
}
