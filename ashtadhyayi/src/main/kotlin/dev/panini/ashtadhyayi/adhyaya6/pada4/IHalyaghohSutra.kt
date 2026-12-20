package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.core.Lakara
import dev.panini.core.PadaType
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 6.4.113: ई हल्यघोः. */
object IHalyaghohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.113", text = "ई हल्यघोः",
    hindiExplanation = "हलादि कित् या ङित् सार्वधातुक के परे श्ना के आकार को ईकार होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640113,
    role = SutraRole.Apavada, action = SutraAction.ADESHA, scope = SutraScope.PRATYAYA,
    dependencies = setOf("6.4.1", "3.4.113"), stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        // अभ्यस्तानाम् too, but not घु (दा, धा): मिमीते, जिहीते, जहीतः (Kāśikā). हा before हि and दरिद्रा have their own rules (6.4.117, 6.4.114).
        abhyasta(context)?.let { root -> return isKngitSarvadhatuka(context, root) && nextInitial(context, root).let { it is Vyanjana && it != Vyanjana.YA } }
        val shna = shna(context) ?: return false
        val lingAtmanepada = context.effectiveContext.rupa.lakara == Lakara.LING &&
            context.effectiveContext.rupa.pada == PadaType.ATMANEPADA
        return !lingAtmanepada && isKngitSarvadhatuka(context, shna) &&
            nextInitial(context, shna) is Vyanjana
    }

    private fun abhyasta(context: DerivationState) = reduplicated(context)?.takeIf {
        listOf("6.4.113", "6.4.114", "6.4.116", "6.4.117", "6.4.118").none { it in context.appliedSutras } &&
        it.sourceDhatuId != "02.0068" && it.upadesha !in setOf("डुदाञ्", "डुधाञ्", "दा", "धा") &&
            !(context.effectiveContext.rupa.lakara == Lakara.LOT && "3.4.87" in context.appliedSutras && it.sourceDhatuId == "03.0009") }

    override fun apply(context: DerivationState): DerivationChange {
        abhyasta(context)?.let { root -> return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.II), sutra),
            "6.4.113 substitutes ई for the आ of the doubled root before a consonant-initial kit or ṅit sārvadhātuka.") }
        val shna = requireNotNull(shna(context))
        return DerivationChange(
            context.replaceTermVarna(shna.id, shna.varnas.lastIndex, listOf(Svara.II), sutra),
            "6.4.113 substitutes ī for the ā of श्ना before a consonant-initial k/ṅ-it sārvadhātuka.",
        )
    }
}
