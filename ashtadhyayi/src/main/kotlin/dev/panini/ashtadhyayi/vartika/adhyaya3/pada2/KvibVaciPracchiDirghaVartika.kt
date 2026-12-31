package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.runtime.SutraSource

internal fun DerivationState.kvipRoot(): DerivationTerm? =
    if (samjnas.none { it.samjna == Samjna.KVIP } || terms.none { it.upadesha == "क्विप्" }) null
    else terms.firstOrNull { it.kind == TermKind.DHATU }

internal fun DerivationTerm.rootUpadesha() = sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha }

/**
 * Vārttika on 3.2.178, क्विब्वचिप्रच्छ्यायतस्तुकटप्रुजुश्रीणां दीर्घोऽसंप्रसारणं च: before क्विप् these lengthen their vowel, and take no
 * samprasāraṇa: वाक्, शब्दप्राट्, आयतस्तूः, कटप्रूः, श्रीः (Kāśikā). स्तु and प्रु do so only with आयत and कट, which the speaker states;
 * otherwise 6.1.71 gives ग्रावस्तुत् (3.2.177).
 */
object KvibVaciPracchiDirghaVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:3.2.178:dirgha", text = "क्विब्वचिप्रच्छ्यायतस्तुकटप्रुजुश्रीणां दीर्घोऽसंप्रसारणं च",
    hindiExplanation = "क्विप् परे वच्, प्रच्छ्, आयतस्तु, कटप्रु, जु और श्रि को दीर्घ होता है, सम्प्रसारण नहीं: वाक्, शब्दप्राट्, श्रीः।",
    type = SutraType.NITYA, chapter = 3, pada = 2, optional = false, kramaValue = 320178,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override val source = SutraSource.Vartika("3.2.178", text, "https://ashtadhyayi.com/sutraani/3/2/178")
    private val long = mapOf(Svara.A to Svara.AA, Svara.I to Svara.II, Svara.U to Svara.UU)
    private val always = setOf("वचँ", "प्रछँ", "श्रिञ्")
    private val withUpapada = setOf("ष्टुञ्", "प्रुङ्")

    private fun root(state: DerivationState): DerivationTerm? = state.kvipRoot()?.takeIf {
        it.rootUpadesha() in always ||
            it.rootUpadesha() in withUpapada && DerivationalEnvironment.KVIP_DIRGHA_UPAPADA in state.effectiveContext.environments
    }

    override fun matches(context: DerivationState): Boolean =
        sutra !in context.appliedSutras && root(context)?.varnas?.any { it in long } == true

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        val at = root.varnas.indexOfLast { it in long }
        return DerivationChange(context.replaceTermVarna(root.id, at, listOf(long.getValue(root.varnas[at] as Svara)), sutra),
            "The vārttika on 3.2.178 lengthens the vowel of ${root.surface} before क्विप्.")
    }
}
