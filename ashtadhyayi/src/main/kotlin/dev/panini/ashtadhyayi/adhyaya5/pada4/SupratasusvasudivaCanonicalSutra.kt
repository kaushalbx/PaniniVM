package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 5.4.120 सुप्रातसुश्वसुदिवशारिकुक्षचतुरश्रैणीपदाजपदप्रोष्ठपदाः: the listed bahuvrīhis are given ready-made with
 * अच्. सुप्रातः, सुश्वः, सुदिवः.
 */
object SupratasusvasudivaCanonicalSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.120",
    text = "सुप्रातसुश्वसुदिवशारिकुक्षचतुरश्रैणीपदाजपदप्रोष्ठपदाः",
    hindiExplanation = "सुप्रात, सुश्व, सुदिव, शारिकुक्ष, चतुरश्र, एणीपद, अजपद, प्रोष्ठपद निपातित हैं।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540120,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 60,
), SamasaSutra {
    private enum class Prescription { UNCHANGED, FINAL_S_LOPA, FINAL_I_TO_A, PADA_SHORTENING }
    private val prescriptions = mapOf(
        ("सु" to "प्रात") to Prescription.UNCHANGED,
        ("सु" to "श्वस्") to Prescription.FINAL_S_LOPA,
        ("सु" to "दिव") to Prescription.UNCHANGED,
        ("शारि" to "कुक्षि") to Prescription.FINAL_I_TO_A,
        ("चतुर्" to "अश्र") to Prescription.UNCHANGED,
        ("एणी" to "पाद") to Prescription.PADA_SHORTENING,
        ("अज" to "पाद") to Prescription.PADA_SHORTENING,
        ("प्रोष्ठ" to "पाद") to Prescription.PADA_SHORTENING,
    )

    override fun matches(context: SamasaRuleContext) = context.padas.size >= 2 &&
        (context.purvaPada.upadesha to context.uttaraPada.upadesha) in prescriptions

    override fun apply(context: SamasaRuleContext): SamasaRuleResult.Formed {
        val member = context.uttaraPada.varnas
        val replacement = when (prescriptions.getValue(context.purvaPada.upadesha to context.uttaraPada.upadesha)) {
            Prescription.UNCHANGED -> member
            Prescription.FINAL_S_LOPA -> member.dropLast(1)
            Prescription.FINAL_I_TO_A -> member.dropLast(1) + Svara.A
            Prescription.PADA_SHORTENING -> member.mapIndexed { index, varna ->
                if (index == 1) Svara.A else varna
            }
        }
        return formedWithFinalMember(context, replacement)
    }
}
