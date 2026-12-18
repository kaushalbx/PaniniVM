package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.4.110: kṛ + u takes u for its a before any k/ṅ-it sārvadhātuka: kurutaḥ, kuru, but karoti. */
object AtaUtSarvadhatukeSutra : Sutra<DerivationState, DerivationChange>(
    "6.4.110",
    "अत उत् सार्वधातुके",
    "करोतेः उकारान्त अङ्ग के अकार को क्ङित् सार्वधातुक परे उकार होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640110,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU } ?: return false
        return root.varnas == listOf(Vyanjana.KA, Svara.A, Vyanjana.RA) && context.terms.any { it.kind == TermKind.PRATYAYA && it.upadesha == "उ" } &&
            "6.4.110" !in context.appliedSutras &&
            (("3.4.87" in context.appliedSutras && context.effectiveContext.rupa.lakara == Lakara.LOT) ||
                isKngitSarvadhatuka(context, context.terms.first { it.kind == TermKind.PRATYAYA && it.upadesha == "उ" }))
    }
    override fun apply(context: DerivationState): DerivationChange {
        val root = context.terms.first { it.kind == TermKind.DHATU }
        return DerivationChange(context.replaceTermVarna(root.id, 1, listOf(Svara.U), sutra),
            "6.4.110 substitutes u in the kṛ aṅga before a k/ṅ-it sārvadhātuka ending.")
    }
}
