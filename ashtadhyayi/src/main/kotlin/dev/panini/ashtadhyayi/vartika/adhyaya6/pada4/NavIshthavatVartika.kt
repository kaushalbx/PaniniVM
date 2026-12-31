package dev.panini.ashtadhyayi.vartika.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.inMasculine
import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/**
 * Vārttika on 6.4.155: before the णिच् or णिङ् of a noun the stem is as before इष्ठन्. The sūtras that shape the stem there ask [junction]: ऋ is र (प्रथयति, 6.4.161), the टि goes
 * (पटयति, 6.4.155), स्थूल loses its ल (स्थवयति, 6.4.156), युवन् may be कन् (कनयति, 5.3.64). The rule itself gives a feminine its masculine stem (एतयति, 6.3.35) and takes away
 * विन् and मतुप् (स्रजयति, वसयति, 5.3.65).
 */
object NavIshthavatVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:6.4.155:nav-ishthavat", text = "णाविष्ठवत् प्रातिपदिकस्य कार्यं भवतीति वक्तव्यम्",
    hindiExplanation = "नाम से णिच् या णिङ् परे होने पर वही कार्य होते हैं जो इष्ठन् परे होते हैं: पटयति, प्रथयति, स्थवयति, एतयति।",
    type = SutraType.ATIDESHA, chapter = 6, pada = 4, optional = false, kramaValue = 640155,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA, blocks = setOf("6.4.155"),
), DerivationSutra {
    override val source = SutraSource.Vartika("6.4.155", text, "https://ashtadhyayi.com/sutraani/6/4/155")

    /** The stem and its णि, as it were the stem and इष्ठन्. */
    internal fun junction(state: DerivationState): TaddhitaJunction? = if (!VartikaSetting.on) null else state.nounBeforeNi()?.let { TaddhitaJunction(it, state.terms.last()) }

    private val vin = "विन्".toVarnas()
    private val mat = "मत्".toVarnas()
    private val vat = "वत्".toVarnas()

    /** स्रग्विन् is स्रज् again, since its ग् stood only before विन्. */
    private fun shaped(stem: DerivationTerm): List<Varna> {
        val sounds = stem.varnas
        val end = listOf(vin, mat, vat).firstOrNull { sounds.size > it.size + 1 && sounds.takeLast(it.size) == it }
        val bare = end?.let { sounds.dropLast(it.size) } ?: return if (stem.surface in feminines) inMasculine(sounds) else sounds
        return if (end == vin && bare.last() == Vyanjana.GA) bare.dropLast(1) + Vyanjana.JA else bare
    }
    private val feminines = setOf("एनी", "श्येनी", "हरिणी", "रोहिणी", "लोहिनी")

    /** The प्र of प्रिय (6.4.157) ends in its vowel, so it is प्रा (7.2.115) and takes प् (7.3.36): प्रापयति. */
    private fun shaped(state: DerivationState, stem: DerivationTerm) =
        if ("6.4.157" in state.appliedSutras && stem.varnas.last() == Svara.A && stem.varnas.count { it is Svara } == 1) stem.varnas.dropLast(1) + Svara.AA + Vyanjana.PA else shaped(stem)

    private fun stem(state: DerivationState) = junction(state)?.stem?.takeIf { "6.4.155" !in state.appliedSutras && sutra !in state.appliedSutras && shaped(state, it) != it.varnas }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState) = requireNotNull(stem(context)).let {
        DerivationChange(context.replaceTermVarnaRange(it.id, 0, it.varnas.size, shaped(context, it), emptyMap(), sutra), "$text: ${it.surface} is ${shaped(context, it).toDevanagari()} before णि.") }
}
