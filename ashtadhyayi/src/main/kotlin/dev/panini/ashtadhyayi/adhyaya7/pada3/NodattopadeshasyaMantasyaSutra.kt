package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.34 नोदात्तोपदेशस्य मान्तस्यानाचमेः: before चिण् or a ñit or ṇit kṛt affix the अ of a root in म् that is udātta as taught takes no vṛddhi:
 * अशमि, शमकः, तमकः, दमः. Not in आचामकः; the vārttika adds कम् and वम् (कामः, वामः). An anudātta root is not meant: यामकः, रामकः.
 */
object NodattopadeshasyaMantasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.34",
    text = "नोदात्तोपदेशस्य मान्तस्यानाचमेः",
    hindiExplanation = "उपदेश में उदात्त मान्त धातु को चिण् तथा ञित्-णित् कृत् परे वृद्धि नहीं होती, आचम् को छोड़कर: अशमि, शमकः, शमः।",
    type = SutraType.NISHEDHA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730034,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    fun forbids(context: DerivationState, root: DerivationTerm, affix: DerivationTerm): Boolean {
        if (root.varnas.lastOrNull() != Vyanjana.MA || !beforeCinOrKrt(affix)) return false
        val entry = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it) }
        if (entry?.upadesha in setOf("कमुँ", "टुवमँ") || entry?.upadesha == "चमुँ" && context.terms.any { it.id == "upasarga_1" && it.upadesha in setOf("आङ्", "आ") }) return false
        return entry?.svara == Accent.UDATTA || entry == null && root.itStatus == ItStatus.SET
    }

    /** It acts through 7.2.116, which asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.34 forbids the vṛddhi.")
}

/** चिणि कृति च (7.3.33): चिण्, or a kṛt affix. */
internal fun beforeCinOrKrt(affix: DerivationTerm) = affix.upadesha == "चिण्" || affix.createdBySutra == "3.3.1" /* जनि, Uṇādi 4.129 */ || affix.matchesAnyAffix(KrtAffix.NVUL, KrtAffix.GHAN, KrtAffix.NYAT) || affix.id == "krt" && affix.upadesha in setOf("घिनुँण्", "ण")
