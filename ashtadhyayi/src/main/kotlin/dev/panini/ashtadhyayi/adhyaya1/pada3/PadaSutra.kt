package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.NiyamaCondition
import dev.panini.analysis.PadaRuleContext
import dev.panini.analysis.PadaRuleResult
import dev.panini.analysis.UpasargaPadaNiyamas
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** A rule of 1.3.12–1.3.93: which pada the tiṅ of a root has. Senses are stated by the speaker ([PadaRuleContext.environments]). */
abstract class PadaSutra(number: String, text: String, hindi: String, val padas: Set<PadaType>, optional: Boolean = false,
    action: SutraAction = SutraAction.NIYAMA) : Sutra<PadaRuleContext, PadaRuleResult>(
    number = number, text = text, hindiExplanation = hindi, type = if (optional) SutraType.VIBHASHA else SutraType.NITYA, chapter = 1, pada = 3,
    optional = optional, kramaValue = 130000 + number.substringAfterLast('.').toInt(), role = SutraRole.Vidhi, action = action, scope = SutraScope.DHATU,
) {
    /** Whether the rule holds; null where the speaker has not said enough to tell, and either pada may then be asked for. */
    open fun answer(context: PadaRuleContext): Boolean? = matches(context)

    override fun apply(context: PadaRuleContext) = PadaRuleResult(padas)
}

/** A rule that speaks of a whole class of roots, and gives way to every rule that names a root (1.3.12, 1.3.72, 1.3.74, 1.3.78, 1.3.86–1.3.88). */
abstract class GeneralPadaSutra(number: String, text: String, hindi: String, padas: Set<PadaType>) : PadaSutra(number, text, hindi, padas)

/** A rule that names an upasarga with its roots; what it names stands in [UpasargaPadaNiyamas], which the analysis of a written verb reads too. */
abstract class UpasargaPadaSutra(number: String, text: String, hindi: String) : PadaSutra(number, text, hindi,
    setOf(UpasargaPadaNiyamas.all.first { it.sutra == number }.pada)) {
    private val rows = UpasargaPadaNiyamas.all.filter { it.sutra == number }

    override fun answer(context: PadaRuleContext): Boolean? {
        if (context.sanadi.isNotEmpty()) return false
        val nearest = context.upasargas.lastOrNull() ?: return false
        val row = rows.firstOrNull { nearest in it.upasargas && context.dhatu.upadesha in it.dhatuUpadeshas } ?: return false
        if (row.unless?.let(context::says) == true) return false
        val stated = row.sense?.let(context::says)
        return when (row.condition) {
            NiyamaCondition.ALWAYS -> true
            // Where the sūtra only leaves a sense out, it holds unless that sense is stated.
            NiyamaCondition.MEANING -> when {
                row.sense == null && row.unless != null || stated == true -> true
                row.sense == DerivationalEnvironment.KARTR_ABHIPRAYA && context.says(DerivationalEnvironment.PARARTHA) -> false
                else -> null
            }
            NiyamaCondition.AKARMAKA -> context.akarmaka
            NiyamaCondition.AKARMAKA_OR_MEANING -> if (stated == true) true else context.akarmaka
            NiyamaCondition.SAKARMAKA, NiyamaCondition.UNLESS_AKARMAKA -> context.akarmaka?.not()
        }
    }

    override fun matches(context: PadaRuleContext): Boolean = answer(context) == true
}

/** The padas allowed, and the sūtras that say so. */
data class PadaDecision(val padas: Set<PadaType>, val sutras: List<String>)

/** Asks the pada rules in their order: a rule that names its root before a general one, and of two such the later (1.4.2). */
object PadaNiyama {
    private val rules by lazy { Adhyaya1Pada3.sutras.filterIsInstance<PadaSutra>() }
    private val specific by lazy { rules.filter { it !is GeneralPadaSutra && it != BhavakarmanohSutra } }
    private val general by lazy { rules.filterIsInstance<GeneralPadaSutra>() }

    fun decide(context: PadaRuleContext): PadaDecision {
        if (BhavakarmanohSutra.matches(context)) return PadaDecision(BhavakarmanohSutra.padas, listOf(BhavakarmanohSutra.number))
        // 1.3.62 passes on what the root itself has, so a rule that names the सन् comes before it.
        specific.filter { it.matches(context) }.let { found -> found.lastOrNull { it != PurvavatsanahSutra } ?: found.lastOrNull() }
            ?.let { return PadaDecision(it.apply(context).padas, listOf(it.number)) }
        val ordinary = general.filter { it.matches(context) }
        val open = specific.filter { it.answer(context) == null }
        return PadaDecision((ordinary + open).flatMap { it.padas }.toSet(), (ordinary + open).map { it.number })
    }
}
