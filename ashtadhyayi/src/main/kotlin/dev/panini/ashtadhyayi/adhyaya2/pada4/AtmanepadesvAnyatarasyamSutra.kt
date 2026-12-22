package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.Lakara
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 2.4.44 आत्मनेपदेष्वन्यतरस्याम्: in the ātmanepada (आङ् + हन्, 1.3.28) the वध of 2.4.43 is optional: आवधिष्ट / आहत. */
object AtmanepadesvAnyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.44",
    text = "आत्मनेपदेष्वन्यतरस्याम्",
    hindiExplanation = "आत्मनेपद में लुङ् में हन् को विकल्प से वध आदेश होता है।",
    type = SutraType.VIBHASHA,
    chapter = 2,
    pada = 4,
    optional = true,
    kramaValue = 240044,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun target(context: DerivationState) =
        if (context.effectiveContext.rupa.pada == PadaType.ATMANEPADA) context.hanForVadha(Lakara.LUNG, sutra) else null

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = context.replaceHanWithVadha(requireNotNull(target(context)), sutra)
}
