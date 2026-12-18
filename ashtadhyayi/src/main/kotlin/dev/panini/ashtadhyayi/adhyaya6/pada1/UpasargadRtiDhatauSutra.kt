package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.1.91 उपसर्गादृति धातौ — an अवर्ण-final upasarga before an ऋ-initial dhātu takes vṛddhi
 * (आर्) as the single substitute, against 6.1.87's guṇa: प्र + ऋच्छति → प्रार्च्छति.
 */
object UpasargadRtiDhatauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.91",
    text = "उपसर्गादृति धातौ",
    hindiExplanation = "अवर्णान्त उपसर्ग से परे ऋकारादि धातु हो तो वृद्धि एकादेश होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610091,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.87"),
), DerivationSutra {
    private fun target(state: DerivationState): Int? = upasargaRtiSite(state, sutra, namadhatu = false)

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = upasargaRtiVrddhi(context, requireNotNull(target(context)), sutra)
}
