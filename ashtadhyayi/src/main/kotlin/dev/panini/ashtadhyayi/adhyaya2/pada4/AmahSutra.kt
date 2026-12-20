package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 2.4.81 आमः: after आम् (3.1.35–3.1.39) the लिट् is deleted by luk. Its tiṅ substitute goes with it (1.1.56), so the
 * āmanta word is एधाम्; 3.1.40 then brings कृ, भू or अस् in लिट् (एधाञ्चक्रे).
 */
object AmahSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.81",
    text = "आमः",
    hindiExplanation = "आम् प्रत्यय के बाद लिट् का लुक् होता है।",
    type = SutraType.NITYA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240081,
    role = SutraRole.Apavada,
    action = SutraAction.LOPA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private fun targetId(context: DerivationState): String? {
        if (context.effectiveContext.rupa.lakara != Lakara.LIT) return null
        // Before 6.1.78 can join आम् to the root (जुहवाम्).
        val am = context.terms.indexOfFirst { it.upadesha == "आम्" && it.kind == TermKind.PRATYAYA }
        if (am < 0) return null
        return context.terms.drop(am + 1).firstOrNull { it.kind == TermKind.PRATYAYA }?.id
    }

    override fun matches(context: DerivationState): Boolean = targetId(context) != null

    override fun apply(context: DerivationState): DerivationChange =
        DerivationChange(context.removeTerm(requireNotNull(targetId(context)), sutra),
            "2.4.81 deletes the लिट् (with its tiṅ substitute) after आम् by luk.")
}
