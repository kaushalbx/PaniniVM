package dev.panini.ashtadhyayi.vartika

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.DerivationalMeaning
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.runtime.SutraSource

private fun DerivationState.kvipRoot(): DerivationTerm? =
    if (samjnas.none { it.samjna == Samjna.KVIP } || terms.none { it.upadesha == "क्विप्" }) null
    else terms.firstOrNull { it.kind == TermKind.DHATU }

private fun DerivationTerm.rootUpadesha() = sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha }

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

/**
 * Vārttikas on 3.2.178, for the agent's habit: द्युतिगमिजुहोतीनां द्वे च (दिद्युत्, जगत्), जुहोतेर्दीर्घश्च (जुहूः), दृणातेर्ह्रस्वश्च द्वे च (ददृत्),
 * ध्यायतेः सम्प्रसारणं च (धीः). The habit must be stated: without it 3.2.76 gives द्युत् and अङ्गगत्.
 */
object DyutigamijuhotinamDveVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:3.2.178:dve", text = "द्युतिगमिजुहोतीनां द्वे च",
    hindiExplanation = "ताच्छील्य में क्विप् परे द्युत्, गम्, हु, दॄ को द्वित्व और ध्यै को सम्प्रसारण होता है: दिद्युत्, जगत्, जुहूः, ददृत्, धीः।",
    type = SutraType.NITYA, chapter = 3, pada = 2, optional = false, kramaValue = 320178,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override val source = SutraSource.Vartika("3.2.178", text, "https://ashtadhyayi.com/sutraani/3/2/178")
    private val stems = mapOf("द्युतँ" to "दिद्युत्", "गमॢँ" to "जगम्", "हु" to "जुहू", "दॄ" to "ददृ", "ध्यै" to "धी")

    override fun matches(context: DerivationState): Boolean =
        sutra !in context.appliedSutras && context.effectiveContext.requestedMeaning == DerivationalMeaning.TACCHILYA &&
            context.kvipRoot()?.rootUpadesha() in stems

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.kvipRoot())
        val stem = stems.getValue(requireNotNull(root.rootUpadesha()))
        return DerivationChange(context.replaceTermVarnaRange(root.id, 0, root.varnas.size, stem.toVarnas(), emptyMap(), sutra),
            "The vārttika on 3.2.178 gives $stem for ${root.surface} before क्विप् in the sense of a habit.")
    }
}
