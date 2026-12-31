package dev.panini.ashtadhyayi

import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.Linga
import dev.panini.core.SamasaType
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.SamasaRulePhase
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation
import dev.panini.sutra.samasaRulePhaseOf

private fun kramaOf(number: String) = placeOf(number).split('.').let { (a, p, n) -> a.toInt() * 100000 + p.toInt() * 10000 + n.toInt() }

/** A sūtra that forms a compound, orders its members, gives it number or gender, or changes a member. [types] are the compounds it speaks of. */
abstract class SamasaVidhiSutra(
    number: String, text: String, hindi: String, private val types: Set<SamasaType>, vibhasha: Boolean = false, priority: Int = 20, nishedha: Boolean = false,
) : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = number, text = text, hindiExplanation = hindi, type = if (nishedha) SutraType.NISHEDHA else if (vibhasha) SutraType.VIBHASHA else SutraType.NITYA,
    chapter = placeOf(number).substringBefore('.').toInt(), pada = placeOf(number).split('.')[1].toInt(), optional = vibhasha, kramaValue = kramaOf(number),
    role = if (nishedha) SutraRole.Nishedha else SutraRole.Vidhi, action = if (nishedha) SutraAction.NISHEDHA else SutraAction.VIDHI, scope = SutraScope.DERIVATION,
    samasaType = types.first(), samasaPriority = priority, samasaPhase = samasaRulePhaseOf(placeOf(number).substringBefore('.').toInt(), placeOf(number).split('.')[1].toInt(), kramaOf(number)),
), SamasaSutra, UniversalSamasaTransformation {
    protected abstract fun applies(context: SamasaRuleContext): Boolean

    override fun matches(context: SamasaRuleContext) = context.samasaType in types && context.padas.size >= 2 && applies(context)

    override fun apply(context: SamasaRuleContext): SamasaRuleResult = formed(context)

    /** The members as they are, but for [edits]; [keptCase] is the ending the first member does not lose (अलुक्). */
    protected fun formed(context: SamasaRuleContext, edits: Map<Int, String> = emptyMap(), keptCase: Vibhakti? = null, linga: Linga? = null, vacana: Vacana? = null, orLinga: Linga? = null) =
        SamasaRuleResult.Formed(context.padas.mapIndexed { index, pada -> edits[index] ?: pada.upadesha }.joinToString(""), "$number $text: ${context.padas.joinToString(" + ") { it.upadesha }}.",
            memberEdits = edits, keptCase = keptCase, linga = linga, vacana = vacana, orLinga = orLinga)
}

/** A द्वन्द्व that is one thing, in the neuter singular (2.4.2–2.4.16 with 2.4.17). */
abstract class DvandvaEkavadSutra(number: String, text: String, hindi: String, vibhasha: Boolean = false, priority: Int = 20) :
    SamasaVidhiSutra(number, text, hindi, setOf(SamasaType.DVANDVA), vibhasha, priority) {
    override fun apply(context: SamasaRuleContext): SamasaRuleResult = formed(context, linga = Linga.NAPUMSAKA, vacana = Vacana.EKAVACANA)
}

/** A तत्पुरुष, neither with नञ् nor a कर्मधारय, that is neuter (2.4.19–2.4.25). */
abstract class TatpurushaNapumsakaSutra(number: String, text: String, hindi: String, vibhasha: Boolean = false) :
    SamasaVidhiSutra(number, text, hindi, setOf(SamasaType.TATPURUSA), vibhasha, 30) {
    override fun apply(context: SamasaRuleContext): SamasaRuleResult = formed(context, linga = Linga.NAPUMSAKA)
}

/** A sūtra by which the first member keeps its ending before the second (6.3.1 अलुगुत्तरपदे). */
abstract class SamasaAlukSutra(number: String, text: String, hindi: String, private val case: Vibhakti, vibhasha: Boolean = false, priority: Int = 40,
    types: Set<SamasaType> = setOf(SamasaType.TATPURUSA, SamasaType.UPAPADA_TATPURUSA)) : SamasaVidhiSutra(number, text, hindi, types, vibhasha, priority) {
    protected abstract fun keeps(first: SamasaPada, second: SamasaPada, context: SamasaRuleContext): Boolean

    override fun applies(context: SamasaRuleContext) = context.purvaPada.vibhakti == case && keeps(context.purvaPada, context.padas[1], context)

    override fun apply(context: SamasaRuleContext): SamasaRuleResult = formed(context, keptCase = case)
}

/** An adhikāra of the compound sections: it names what the sūtras up to [limit] teach and changes nothing itself. */
abstract class SamasaAdhikaraSutra(number: String, text: String, hindi: String, limit: Int, private val types: Set<SamasaType>) : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = number, text = text, hindiExplanation = hindi, type = SutraType.ADHIKARA, chapter = number.substringBefore('.').toInt(), pada = number.split('.')[1].toInt(), optional = false,
    kramaValue = kramaOf(number), role = SutraRole.Adhikara(limit), action = SutraAction.ADHIKARA, scope = SutraScope.DERIVATION, samasaType = types.singleOrNull(),
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) = context.samasaType in types && context.padas.size >= 2

    override fun apply(context: SamasaRuleContext): SamasaRuleResult = SamasaRuleResult.NotApplicable
}

/** हलदन्त: a stem in a consonant or in अ (6.3.9). */
internal fun SamasaPada.isHaladanta() = varnas.lastOrNull().let { it is Vyanjana || it == Svara.A }
