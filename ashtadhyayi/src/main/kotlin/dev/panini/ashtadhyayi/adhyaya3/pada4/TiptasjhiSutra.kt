package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.core.Lakara
import dev.panini.core.PadaType
import dev.panini.core.TingAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.derivation.WholeAffixDesignationPolicy
import dev.panini.derivation.term
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

object TiptasjhiSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.4.78",
    text = "तिप्तस्झि",
    hindiExplanation = "लट् के स्थान पर पुरुष-वचनानुसार तिङ् प्रत्यय होता है।",
    type = SutraType.NITYA,
    chapter = 3,
    pada = 4,
    optional = false,
    kramaValue = 340078,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val lastTerm = context.terms.lastOrNull() ?: return false
        val upadeshaOrSurface = lastTerm.upadesha ?: lastTerm.surface
        // 3.1.35 adds आम् to a pratyayānta root while लिट् still stands (कासप्रत्ययादाममन्त्रे लिटि): योजयाञ्चकार.
        if (dev.panini.ashtadhyayi.adhyaya3.pada1.KasPratyayadAmAmantreLitSutra.matches(context)) return false
        return lastTerm.kind == TermKind.PRATYAYA &&
            upadeshaOrSurface in Lakara.entries.map { it.upadesha } &&
            context.effectiveContext.rupa.let { it.purusha != null && it.vacana != null }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val lastTerm = context.terms.last()
        val dhatuTerm = context.terms.firstOrNull { it.kind == TermKind.DHATU }
        val lookupName = dhatuTerm?.upadesha ?: dhatuTerm?.surface ?: ""
        val dhatus = DhatuPatha.all.filter { it.upadesha == lookupName || it.derivationalSurface == lookupName }
        val pada = dhatus.firstOrNull()?.pada ?: PadaType.PARASMAIPADA
        val targetPada = context.effectiveContext.rupa.pada ?: when (pada) {
            PadaType.PARASMAIPADA -> PadaType.PARASMAIPADA
            PadaType.ATMANEPADA -> PadaType.ATMANEPADA
            PadaType.UBHAYAPADA -> PadaType.PARASMAIPADA
        }

        val baseTerm = context.effectiveContext.rupa.let { morphology ->
            requireNotNull(TingAffix.select(requireNotNull(morphology.purusha), requireNotNull(morphology.vacana), targetPada)).term()
        }
        val selected = context.replaceWholeAffix(
                id = lastTerm.id,
                surface = baseTerm.surface,
                sutra = sutra,
                policy = WholeAffixDesignationPolicy.FreshUpadesha,
                upadesha = baseTerm.upadesha,
                replacementId = baseTerm.id,
            )
        val ending = selected.terms.first { it.id == baseTerm.id }
        return DerivationChange(
            selected.replaceTerm(ending.id, ending.copy(sourceTingAffix = baseTerm.sourceTingAffix)),
            "3.4.78 substitutes the requested tiṅ termination for ${lastTerm.surface}.",
        )
    }
}
