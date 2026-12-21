package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.194 उपाद् द्व्यजजिनमगौरादयः: उ॒प॒दे॒वः, उ॒प॒सो॒मः, उ॒पा॒जि॒नम्; but उप॑गौरः (Kāśikā).
 */
object UpadDvyajajinamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.194",
    text = "उपाद् द्व्यजजिनमगौरादयः",
    hindiExplanation = "तत्पुरुष में उप के बाद दो स्वर वाला शब्द और अजिन अन्त में उदात्त होते हैं, गौर आदि को छोड़कर।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620194,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.first == "उप" && (s.secondVowels == 2 || s.second == "अजिन") && s.second !in setOf("गौर", "तैष", "तैट", "लट", "लोट", "जिह्वा", "कृष्णा", "कन्या", "गुड", "कल्प", "पाद")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.194: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
