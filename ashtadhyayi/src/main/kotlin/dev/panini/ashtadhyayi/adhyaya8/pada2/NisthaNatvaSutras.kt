package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.core.KrtAffix
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.*

/** A niṣṭhā (क्त, क्तवतु) whose त stands directly after the root. An इट् in between sets it apart: चरितम्, मुदितम्. */
internal class NisthaSite(val root: DerivationTerm, val affix: DerivationTerm) {
    val id = root.sourceDhatuId.orEmpty()
    val upadesha = DhatuPatha.find(id)?.upadesha ?: root.upadesha
}

internal fun DerivationState.nisthaSite(): NisthaSite? {
    val index = terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
    val root = terms.getOrNull(index) ?: return null
    val affix = terms.drop(index + 1).firstOrNull { it.varnas.isNotEmpty() } ?: return null
    if (!affix.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU) || affix.varnas.first() != Vyanjana.TA) return null
    val site = NisthaSite(root, affix)
    // 8.2.57 न ध्याख्यापॄमूर्छिमदाम्: ध्यात, ख्यात, पूर्त, मूर्त, मत्त. The optional branch of 8.2.56 that keeps त is final.
    if (site.upadesha in setOf("ध्यै", "ख्या", "पॄ", "मुर्छाँ", "मदीँ") || "8.2.56" in affix.establishedBySutras) return null
    return site
}

private val nudadi = setOf("णुदँ", "उन्दीँ", "त्रैङ्", "घ्रा", "ह्री")

/** 8.2.56's roots; its विद is the रुधादि विद विचारणे (Kāśikā). */
private fun NisthaSite.isNudadi() = upadesha in nudadi || (upadesha == "विदँ" && id.startsWith("07."))

private fun DerivationState.nisthaNatva(site: NisthaSite, sutra: String): DerivationState {
    val state = replaceTermVarna(site.affix.id, 0, listOf(Vyanjana.NA), sutra)
    return if (site.root.varnas.last() != Vyanjana.DA) state
    else state.replaceTermVarna(site.root.id, site.root.varnas.lastIndex, listOf(Vyanjana.NA), sutra)
}

/** 8.2.42 रदाभ्यां निष्ठातो नः पूर्वस्य च दः: after र् or द् the niṣṭhā त becomes न, and so does that द्: शीर्ण, भिन्न. */
object RadabhyamNisthatoNahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.42", text = "रदाभ्यां निष्ठातो नः पूर्वस्य च दः",
    hindiExplanation = "र् और द् से परे निष्ठा के त को न होता है, और पूर्व द् को भी न् होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820042,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState) = context.nisthaSite()?.takeIf {
        !it.isNudadi() && it.root.varnas.lastOrNull() in setOf<Varna>(Vyanjana.RA, Vyanjana.DA) }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = DerivationChange(
        context.nisthaNatva(requireNotNull(site(context)), sutra), "8.2.42 replaces the niṣṭhā त after र्/द् with न.")
}

/** 8.2.43 संयोगादेरातो धातोर्यण्वतः: after an आ-final, cluster-initial root containing a यण्: ग्लान, म्लान, द्राण. */
object SamyogaderAtoDhatohSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.43", text = "संयोगादेरातो धातोर्यण्वतः",
    hindiExplanation = "संयोगादि, यण्-युक्त आकारान्त धातु से परे निष्ठा के त को न होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820043,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private val yan = setOf<Varna>(Vyanjana.YA, Vyanjana.VA, Vyanjana.RA, Vyanjana.LA)
    private fun site(context: DerivationState) = context.nisthaSite()?.takeIf {
        val v = it.root.varnas
        !it.isNudadi() && v.size >= 3 && v.last() == Svara.AA && v[0] is Vyanjana && v[1] is Vyanjana && v.any { s -> s in yan } }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = DerivationChange(
        context.nisthaNatva(requireNotNull(site(context)), sutra), "8.2.43 replaces the niṣṭhā त with न after a cluster-initial आ-final root.")
}

/** 8.2.44 ल्वादिभ्यः: after the kryādi roots लूञ् … व्री (9.16–9.40): लून, जीन. */
object LvadibhyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.44", text = "ल्वादिभ्यः",
    hindiExplanation = "लूञ् आदि क्र्यादि धातुओं से परे निष्ठा के त को न होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820044,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState) = context.nisthaSite()?.takeIf {
        it.id.startsWith("09.") && it.id.substringAfter('.').toInt() in 16..40 }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = DerivationChange(
        context.nisthaNatva(requireNotNull(site(context)), sutra), "8.2.44 replaces the niṣṭhā त with न after a ल्वादि root.")
}

/** 8.2.56 नुदविदोन्दत्राघ्राह्रीभ्योऽन्यतरस्याम्: नुन्न/नुत्त, समुन्न/समुत्त, त्राण/त्रात, घ्राण/घ्रात, ह्रीण/ह्रीत. */
object NudavidondaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.56", text = "नुदविदोन्दत्राघ्राह्रीभ्योऽन्यतरस्याम्",
    hindiExplanation = "नुद्, विद्, उन्द्, त्रा, घ्रा, ह्री से परे निष्ठा के त को विकल्प से न होता है।",
    type = SutraType.VIBHASHA, chapter = 8, pada = 2, optional = false, kramaValue = 820056,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    override val hasAlternatives = true
    private fun site(context: DerivationState) = context.nisthaSite()?.takeIf { it.isNudadi() }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val site = requireNotNull(site(state))
        return listOf(
            DerivationChange(state.nisthaNatva(site, sutra), "8.2.56 replaces the niṣṭhā त with न (one option)."),
            DerivationChange(state.retainTermVarna(site.affix.id, 0, Vyanjana.TA, sutra), "8.2.56 is optional: the niṣṭhā त stays."),
        )
    }
}

/**
 * 8.2.51 शुषः कः, 8.2.52 पचो वः, 8.2.53 क्षायो मः: after शुष्, पच् and क्षै the niṣṭhā त becomes क, व and म:
 * शुष्कः, पक्वः, क्षामः.
 */
abstract class NisthaSubstitute(
    number: String, text: String, hindiExplanation: String, kramaValue: Int,
    private val roots: Set<String>, private val substitute: Vyanjana,
) : Sutra<DerivationState, DerivationChange>(
    number = number, text = text, hindiExplanation = hindiExplanation,
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = kramaValue,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState) = context.nisthaSite()?.takeIf { it.upadesha in roots }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = DerivationChange(
        context.replaceTermVarna(requireNotNull(site(context)).affix.id, 0, listOf(substitute), sutra),
        "$sutra replaces the niṣṭhā त with ${substitute.devanagari}.")
}

object ShushahKahSutra : NisthaSubstitute("8.2.51", "शुषः कः", "शुष् से परे निष्ठा के त को क होता है।", 820051,
    setOf("शुषँ"), Vyanjana.KA)

object PacoVahSutra : NisthaSubstitute("8.2.52", "पचो वः", "पच् से परे निष्ठा के त को व होता है।", 820052,
    setOf("डुपचँष्"), Vyanjana.VA)

object KshayoMahSutra : NisthaSubstitute("8.2.53", "क्षायो मः", "क्षै से परे निष्ठा के त को म होता है।", 820053,
    setOf("क्षै"), Vyanjana.MA)
