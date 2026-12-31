package dev.panini.ashtadhyayi.vartika.adhyaya8.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource
import dev.panini.ashtadhyayi.adhyaya8.pada2.nisthaNatva
import dev.panini.ashtadhyayi.adhyaya8.pada2.nisthaSite

/** Vārttika on 8.2.44: सिनो ग्रासः स्वयमेव, the mouthful that binds of itself; सिता पाशेन सूकरी. */
object SinoterGrasakarmakartrkasyaVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:8.2.44:sinoter-grasa", text = "सिनोतेर्ग्रासकर्मकर्तृकस्येति वक्तव्यम्",
    hindiExplanation = "ग्रास कर्मकर्ता हो तो सि से परे निष्ठा के त को न होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, kramaValue = 820044, optional = false,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA, stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    override val source = SutraSource.Vartika("8.2.44", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/8/8.2.44.htm")

    private fun site(context: DerivationState) = context.nisthaSite()?.takeIf { it.id == "05.0002" && context.says(DerivationalEnvironment.GRASA_KARMAKARTR) }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.nisthaNatva(requireNotNull(site(context)), sutra), "$text")
}
