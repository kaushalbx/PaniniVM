package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.3.48: त्रेस्त्रयः */
object TreStrayahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.3.48",
    text = "त्रेस्त्रयः",
    hindiExplanation = "उत्तरपद संख्या होने पर त्रि के स्थान पर त्रयः आदेश होता है।",
    type = SutraType.UTSARGA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630048,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = dev.panini.sutra.SutraStage.ANGAKARYA,
), DerivationSutra {

    private fun unit(context: DerivationState) =
        context.unitBeforeTen { ten, unit -> !ten.optional && unit.compoundNumeralStem() == CompoundNumeralStem.TRI }?.first

    override fun matches(context: DerivationState): Boolean = unit(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val unit = requireNotNull(unit(context))
        val replacement = listOf(Vyanjana.TA, Vyanjana.RA, Svara.A, Vyanjana.YA, Svara.A, Vyanjana.SA)
        return DerivationChange(
            state = context.substituteTermVarnas(
                unit.id, replacement, Svara.I, listOf(Vyanjana.YA, Svara.A, Vyanjana.SA), sutra,
            ),
            explanation = "$text: ${unit.surface} -> ${replacement.toDevanagari()}"
        )
    }
}
