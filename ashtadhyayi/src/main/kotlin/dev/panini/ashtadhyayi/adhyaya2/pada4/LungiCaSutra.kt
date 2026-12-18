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

/**
 * 2.4.43 लुङि च (with 2.4.42 हनो वध लिङि and the adhikāra 2.4.35 आर्धधातुके): हन् is replaced by वध in लुङ्: अवधीत्,
 * अवधिष्टाम्, अवधिषुः, and in the passive अवधि. In the ātmanepada 2.4.44 makes it optional.
 */
object LungiCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.43",
    text = "लुङि च",
    hindiExplanation = "लुङ् में हन् धातु के स्थान पर वध आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240043,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun target(context: DerivationState) =
        if (context.effectiveContext.rupa.pada != PadaType.ATMANEPADA) context.hanForVadha(Lakara.LUNG, sutra) else null

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = context.replaceHanWithVadha(requireNotNull(target(context)), sutra)
}
