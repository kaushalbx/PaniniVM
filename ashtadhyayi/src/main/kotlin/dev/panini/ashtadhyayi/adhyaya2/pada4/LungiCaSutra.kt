package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.derivation.isAshirling
import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.ItStatus
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 2.4.43 लुङि च (with 2.4.42 हनो वध लिङि and the adhikāra 2.4.35 आर्धधातुके): हन् is replaced by वध in लुङ्.
 * The substitute is अदन्त and anekāc, so 7.2.10 does not withhold इट्; 6.4.48 then drops its अ: अवधीत्, अवधिष्टाम्,
 * अवधिषुः, and in the passive अवधि.
 */
/**
 * 2.4.42 हनो वध लिङि (in the ārdhadhātuka of 2.4.35, so āśīrliṅ only): हन् becomes वध: वध्यात्, वध्यास्ताम्.
 */
object HanoVadhaLingiSutra : VadhaSubstitution(
    number = "2.4.42", text = "हनो वध लिङि", hindiExplanation = "आर्धधातुक लिङ् (आशीर्लिङ्) में हन् को वध आदेश होता है।",
    optional = false, kramaValue = 240042, atmanepada = null, lakara = Lakara.LING,
)

object LungiCaSutra : VadhaSubstitution(
    number = "2.4.43", text = "लुङि च", hindiExplanation = "लुङ् में हन् धातु के स्थान पर वध आदेश होता है।",
    optional = false, kramaValue = 240043, atmanepada = false, lakara = Lakara.LUNG,
)

/**
 * 2.4.44 आत्मनेपदेष्वन्यतरस्याम्: in the ātmanepada (आङ् + हन्, 1.3.28) the वध of 2.4.43 is optional: आवधिष्ट / आहत.
 */
object AtmanepadesvAnyatarasyamSutra : VadhaSubstitution(
    number = "2.4.44", text = "आत्मनेपदेष्वन्यतरस्याम्", hindiExplanation = "आत्मनेपद में लुङ् में हन् को विकल्प से वध आदेश होता है।",
    optional = true, kramaValue = 240044, atmanepada = true, lakara = Lakara.LUNG,
)

abstract class VadhaSubstitution(
    number: String, text: String, hindiExplanation: String, optional: Boolean, kramaValue: Int,
    private val atmanepada: Boolean?,
    private val lakara: Lakara,
) : Sutra<DerivationState, DerivationChange>(
    number = number, text = text, hindiExplanation = hindiExplanation,
    type = if (optional) SutraType.VIBHASHA else SutraType.NITYA, chapter = 2, pada = 4, optional = optional,
    kramaValue = kramaValue, role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
), DerivationSutra {
    private fun target(context: DerivationState): DerivationTerm? {
        if (context.effectiveContext.rupa.lakara != lakara) return null
        if (lakara == Lakara.LING && !context.effectiveContext.isAshirling) return null // 2.4.35 आर्धधातुके
        if (atmanepada != null && (context.effectiveContext.rupa.pada == dev.panini.core.PadaType.ATMANEPADA) != atmanepada) return null
        if (context.appliedSutras.any { it == "2.4.43" || it == "2.4.44" }) return null
        if (sutra in context.appliedSutras) return null
        return context.terms.firstOrNull {
            it.kind == TermKind.DHATU && it.id != "abhyasa" && it.upadesha == "हनँ" && it.gana == DhatuGana.ADADI
        }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = requireNotNull(target(context))
        val vadha = listOf(Vyanjana.VA, Svara.A, Vyanjana.DHA, Svara.A)
        val replaced = context.replaceTermVarnaRange(dhatu.id, 0, dhatu.varnas.size, vadha, emptyMap(), sutra)
        val term = replaced.terms.single { it.id == dhatu.id }
        return DerivationChange(
            replaced.replaceTerm(dhatu.id, term.copy(upadesha = "वध", itStatus = ItStatus.SET)),
            "$sutra replaces हन् with वध.",
        )
    }
}
