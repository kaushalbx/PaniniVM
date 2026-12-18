package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

private val ik: Set<Varna> = setOf(Svara.I, Svara.II, Svara.U, Svara.UU, Svara.R, Svara.RR)

/**
 * 1.2.11 लिङ्सिचावात्मनेपदेषु (with 1.2.9 इको झल् and 1.2.10 हलन्ताच्च): after a root whose final consonant follows
 * an इक् vowel, a झलादि सिच् in the ātmanepada is kit, so 1.1.5 withholds guṇa: अभित्त, अरुद्ध, not अभेत्त.
 */
object LingSicavAtmanepadesuSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.11",
    text = "लिङ्सिचावात्मनेपदेषु",
    hindiExplanation = "इक् के समीप हल् से परे झलादि लिङ् और सिच् आत्मनेपद में कित् होते हैं।",
    type = SutraType.ATIDESHA,
    chapter = 1,
    pada = 2,
    optional = false,
    kramaValue = 120011,
    role = SutraRole.Atidesha,
    action = SutraAction.ATIDESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (dhatu, sic) = jhaladiAtmanepadaSic(context) ?: return false
        if (sutra in sic.establishedBySutras) return false
        val v = dhatu.varnas
        return v.size >= 2 && v.last() is Vyanjana && v[v.size - 2] in ik
    }

    override fun apply(context: DerivationState): DerivationChange =
        markKit(context, requireNotNull(jhaladiAtmanepadaSic(context)).second, sutra,
            "1.2.11 makes the झलादि ātmanepada सिच् kit after a हलन्त root with an इक् before its final consonant.")
}
