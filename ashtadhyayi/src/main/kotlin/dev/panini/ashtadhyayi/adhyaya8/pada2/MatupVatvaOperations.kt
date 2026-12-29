package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.derivation.WholeAffixDesignationPolicy
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** The stem and the मतुप् after it, while the affix still reads मत्. */
internal class MatupSite(val stem: DerivationTerm, val matup: DerivationTerm)

private val matVarnas = listOf(Vyanjana.MA, Svara.A, Vyanjana.TA)

internal fun DerivationState.matupSite(): MatupSite? {
    val matup = terms.firstOrNull { it.upadesha in setOf("मतुँप्", "ड्मतुँप्") && it.varnas == matVarnas } ?: return null
    val stem = terms.lastOrNull { it.kind == TermKind.PRATIPADIKA } ?: return null
    return MatupSite(stem, matup)
}

/** The मतुप् becomes वत्; with [stemAs] the sūtra also states the stem, with [nut] it adds नुट् (न्) before वत्. */
internal fun DerivationState.vatva(site: MatupSite, sutra: String, stemAs: String? = null, nut: Boolean = false): DerivationState {
    var state = replaceWholeAffix(site.matup.id, if (nut) "न्वत्" else "वत्", sutra,
        WholeAffixDesignationPolicy.PreserveAndRemap(emptyList()))
    stemAs?.let { state = state.replaceWholeTermSurface(site.stem.id, it, sutra) }
    return state.copy(stage = maxOf(state.stage, DerivationStage.ANGAKARYA))
}

/**
 * A sūtra of 8.2.10–8.2.16 that makes मतुप् वत्. [senses]: the sense the speaker states, any one of them (none when
 * the sūtra names none). [stems]: the stems it states with the form they take (8.2.12–8.2.14), or empty when it
 * judges the stem by [fits]. [nut]: 8.2.16 adds नुट्.
 */
internal abstract class VatvaSutra(
    number: String, text: String, hindiExplanation: String, kramaValue: Int,
    private val senses: Set<DerivationalEnvironment> = emptySet(),
    private val stems: Map<String, String> = emptyMap(),
    private val nut: Boolean = false,
) : Sutra<DerivationState, DerivationChange>(
    number = number,
    text = text,
    hindiExplanation = hindiExplanation,
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = kramaValue,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    open fun fits(stem: DerivationTerm): Boolean = stem.upadesha in stems || stem.surface in stems

    private fun site(state: DerivationState): MatupSite? {
        if (senses.isNotEmpty() && senses.none { it in state.context.environments }) return null
        return state.matupSite()?.takeIf { fits(it.stem) }
    }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val site = requireNotNull(site(context))
        val stemAs = stems[site.stem.upadesha] ?: stems[site.stem.surface]
        val state = context.vatva(site, sutra, stemAs, nut)
        return DerivationChange(state, "$number: मतुप् becomes ${if (nut) "न्वत् (with नुट्)" else "वत्"}" +
            (stemAs?.let { ", and the stem stands as $it" } ?: "") + ".")
    }
}

internal fun DerivationTerm.endsWith(text: String) = text.toVarnas().let { varnas.takeLast(it.size) == it }

/**
 * यवादि (Kāśikā on 8.2.9), by the sūtra each word escapes: 8.2.9 for यव … द्राक्षा, 8.2.15 for ध्रजि, ध्वजि, सञ्जि,
 * 8.2.10 for हरित्, ककुत्, गरुत्, 8.2.11 for इक्षु, मधु, द्रुम, मण्ड, धूम. यवमत्, ध्रजिमती, गरुत्मत्, इक्षुमती.
 * The gaṇa is an ākṛtigaṇa; only the listed words are kept here.
 */
private val yavadi: Map<String, Set<String>> = mapOf(
    "8.2.9" to setOf("यव", "दल्मि", "ऊर्मि", "भूमि", "कृमि", "क्रुञ्चा", "वशा", "द्राक्षा"),
    "8.2.15" to setOf("ध्रजि", "ध्वजि", "सञ्जि"),
    "8.2.10" to setOf("हरित्", "ककुत्", "ककुद्", "गरुत्"),
    "8.2.11" to setOf("इक्षु", "मधु", "द्रुम", "मण्ड", "धूम"),
)

/** The stem is one of the यवादि that [sutra] does not reach. */
internal fun DerivationTerm.isYavadi(sutra: String) = yavadi[sutra].orEmpty().let { upadesha in it || surface in it }

/** The sūtras that make मतुप् वत्, the stated forms and the special cases before the general 8.2.9 and 8.2.10. */
val vatvaSutras: List<DerivationSutra> = listOf(
    AsandivadAdiSutra, UdanvanUdadhauCaSutra, RajanvanSaurajyeSutra, AnoNutSutra, ChandasIrahSutra, SamjnayamSutra,
    JhayahSutra, MatorVahSutra,
)
