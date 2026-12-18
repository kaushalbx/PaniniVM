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
 * 6.1.92 वा सुप्यापिशलेः: before a nāmadhātu (सुब्धातु) the vṛddhi of 6.1.91 is optional, in Āpiśali's view; otherwise
 * 6.1.87 gives guṇa. Kāśikā: उप + ऋषभीयति → उपार्षभीयति / उपर्षभीयति. The nāmadhātu is marked by the caller.
 */
object VaSupyApishalehSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.92",
    text = "वा सुप्यापिशलेः",
    hindiExplanation = "आपिशलि के मत में अवर्णान्त उपसर्ग से परे ऋकारादि नामधातु हो तो विकल्प से वृद्धि एकादेश होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = true,
    kramaValue = 610092,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.87"),
), DerivationSutra {
    override fun matches(context: DerivationState) = upasargaRtiSite(context, sutra, namadhatu = true) != null
    override fun apply(context: DerivationState) =
        upasargaRtiVrddhi(context, requireNotNull(upasargaRtiSite(context, sutra, namadhatu = true)), sutra)
}
