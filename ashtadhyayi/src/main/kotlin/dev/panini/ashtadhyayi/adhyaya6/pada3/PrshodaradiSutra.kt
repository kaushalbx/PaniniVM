package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/**
 * 6.3.109 पृषोदरादीनि यथोपदिष्टम्: words whose losses, augments and changes no other sūtra teaches are right as the learned say them: पृषदुदरं यस्य पृषोदरम्. The list is the
 * Kāśikā's. The members of the names (वारिवाहक, a cloud: बलाहक) also make an ordinary compound, so for those the speaker says that a name is meant.
 */
object PrshodaradiSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.109", text = "पृषोदरादीनि यथोपदिष्टम्",
    hindiExplanation = "पृषोदर आदि शब्द, जिनके लोप, आगम और वर्णविकार शास्त्र में नहीं कहे गए, शिष्टों के उच्चारण के अनुसार साधु हैं।",
    type = SutraType.NITYA, chapter = 6, pada = 3, optional = false, kramaValue = 630109,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, samasaPriority = 60,
), SamasaSutra, UniversalSamasaTransformation {
    private val said = mapOf(("पृषत्" to "उदर") to "पृषोदर", ("पृषत्" to "उद्वान") to "पृषोद्वान")
    private val names = mapOf(("वारि" to "वाहक") to "बलाहक", ("जीवन" to "मूत") to "जीमूत", ("शव" to "शयन") to "श्मशान", ("ऊर्ध्व" to "ख") to "उलूखल", ("पिशित" to "आश") to "पिशाच")

    private fun form(context: SamasaRuleContext): String? {
        if (context.padas.size != 2) return null
        val members = context.purvaPada.upadesha to context.uttaraPada.upadesha
        return said[members] ?: names[members].takeIf { SamasaSemanticRelation.PROPER_NAME in context.semanticRelations }
    }

    override fun matches(context: SamasaRuleContext) = form(context) != null

    override fun apply(context: SamasaRuleContext): SamasaRuleResult =
        SamasaRuleResult.Formed(requireNotNull(form(context)), "6.3.109: the word is right as the learned say it.", wholeStemOverride = true)
}
