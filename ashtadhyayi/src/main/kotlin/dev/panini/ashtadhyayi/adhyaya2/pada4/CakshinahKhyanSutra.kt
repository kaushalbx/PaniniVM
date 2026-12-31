package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 2.4.54 चक्षिङः ख्याञ्: in the ārdhadhātuka चक्षिङ् is replaced by ख्याञ्: आख्याता, आख्यातुम्; its ञ् allows both padas
 * (आख्यास्यति, आख्यास्यते: Kāśikā). Before लिट् 2.4.55 makes it optional. Its vārttikas keep चक्ष् in
 * संचक्ष्याः and विचक्षणः, and allow क्शा (आक्शाता).
 *
 * Vārttikas: `AsanayoshCaPratishedhahVartika`, `KshadirApyayamAdeshahVartika`, `VarjanePratishedhahVartika`.
 */
object CakshinahKhyanSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.54",
    text = "चक्षिङः ख्याञ्",
    hindiExplanation = "आर्धधातुक विषय में चक्षिङ् को ख्याञ् आदेश होता है: ख्याता; लिट् में विकल्प से।",
    type = SutraType.NITYA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240054,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rootForAdesha("02.0007")
        ?.takeIf { sutra !in context.appliedSutras && context.ardhadhatukaVishaya() && !context.meansLit && !dev.panini.ashtadhyayi.vartika.adhyaya2.pada4.VarjanePratishedhahVartika.keeps(context) &&
            !dev.panini.ashtadhyayi.vartika.adhyaya2.pada4.AsanayoshCaPratishedhahVartika.keeps(context) }

    override val hasAlternatives = true

    /** ख्याञ्, or by the vārttika क्शा. */
    override fun applyAll(state: DerivationState) = listOfNotNull(apply(state),
        if (dev.panini.ashtadhyayi.vartika.VartikaSetting.on) dev.panini.ashtadhyayi.vartika.adhyaya2.pada4.KshadirApyayamAdeshahVartika.instead(state, requireNotNull(root(state))) else null)

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceRootWith(root, "02.0055", sutra), "2.4.54 replaces the root ${root.surface}.")
    }
}
