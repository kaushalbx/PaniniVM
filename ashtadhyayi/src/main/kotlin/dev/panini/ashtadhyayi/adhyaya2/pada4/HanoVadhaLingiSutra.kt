package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.isAshirling
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 2.4.42 हनो वध लिङि (in the ārdhadhātuka of 2.4.35, so āśīrliṅ only): हन् becomes वध: वध्यात्, वध्यास्ताम्. */
object HanoVadhaLingiSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.42",
    text = "हनो वध लिङि",
    hindiExplanation = "आर्धधातुक लिङ् (आशीर्लिङ्) में हन् को वध आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240042,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun target(context: DerivationState) =
        if (context.effectiveContext.isAshirling) context.hanForVadha(Lakara.LING, sutra) else null

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = context.replaceHanWithVadha(requireNotNull(target(context)), sutra)
}
