package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.151 मन्क्तिन्व्याख्यानशयनासनस्थानयाजकादिक्रीताः: गो॒स्था॒नम्, पा॒णि॒नि॒कृ॒तिः, ब्रा॒ह्म॒ण॒या॒ज॒कः, गो॒क्री॒तः (Kāśikā).
 */
object ManktinvyakhyanaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.151",
    text = "मन्क्तिन्व्याख्यानशयनासनस्थानयाजकादिक्रीताः",
    hindiExplanation = "कारक से परे मन् और क्तिन् में अन्त होने वाले, व्याख्यान, शयन, आसन, स्थान, याजक आदि और क्रीत अन्तोदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620151,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && !s.karmadharaya && s.purvapada != "AVYAYA" && !(s.first to s.second in YuktarohyadayashCaSutra.gana) && (SamasaSense.MAN_KTIN in s.senses || s.second in setOf("व्याख्यान", "शयन", "आसन", "स्थान", "क्रीत") || dev.panini.ganapatha.GanaPatha.isEligibleMember(16, s.second, emptySet()))

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.151: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
