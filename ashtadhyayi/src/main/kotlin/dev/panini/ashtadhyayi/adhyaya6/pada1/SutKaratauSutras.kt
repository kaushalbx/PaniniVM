package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.*
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** The sūtras that add सुट् before कृ; 8.3.5 and 8.3.70 read this list. */
val sutAgamaSutras = setOf("6.1.137", "6.1.138", "6.1.139")

/**
 * An upasarga in [upasargas] directly before a form of कृ (डुकृञ्) beginning with क्, in the sense [environment], with
 * no सुट् yet. 6.1.135 सुट् कात्पूर्वः: the augment stands before the क्. 6.1.136 (with अट् or the abhyāsa between)
 * is not reached: the form joined is the finished verb, and the augment goes before its first क्.
 */
private fun sutSite(state: DerivationState, upasargas: Set<String>, environment: DerivationalEnvironment): DerivationTerm? {
    if (environment !in state.context.environments || state.appliedSutras.any { it in sutAgamaSutras }) return null
    for (index in 0 until state.terms.lastIndex) {
        val prefix = state.terms[index]
        val verb = state.terms[index + 1]
        if (state.samjnas.none { it.targetId == prefix.id && it.samjna == Samjna.UPASARGA } || prefix.upadesha !in upasargas) continue
        if (verb.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } != "डुकृञ्") continue
        if (verb.varnas.firstOrNull() == Vyanjana.KA) return verb
    }
    return null
}

private fun addSut(state: DerivationState, verb: DerivationTerm, sutra: String) =
    DerivationChange(state.insertTermVarnas(verb.id, 0, listOf(Vyanjana.SA), sutra),
        "$sutra adds the augment सुट् before the क् of ${verb.surface} (6.1.135 सुट् कात्पूर्वः).")

/** 6.1.137 सम्पर्युपेभ्यः करोतौ भूषणे: after सम्, परि, उप, कृ meaning to adorn takes सुट्: संस्करोति, परिष्करोति, उपस्करोति. */
object SamparyupebhyahKarotauBhushaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.137", text = "सम्पर्युपेभ्यः करोतौ भूषणे",
    hindiExplanation = "सम्, परि, उप से परे भूषण अर्थ में कृ धातु को सुट् आगम होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610137,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private val upasargas = setOf("सम्", "परि", "उप")
    override fun matches(context: DerivationState) = sutSite(context, upasargas, DerivationalEnvironment.BHUSHANA) != null
    override fun apply(context: DerivationState) = addSut(context, requireNotNull(sutSite(context, upasargas, DerivationalEnvironment.BHUSHANA)), sutra)
}

/** 6.1.138 समवाये च: also when कृ means a gathering. */
object SamavayeCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.138", text = "समवाये च",
    hindiExplanation = "समवाय अर्थ में भी सम्, परि, उप से परे कृ धातु को सुट् आगम होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610138,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private val upasargas = setOf("सम्", "परि", "उप")
    override fun matches(context: DerivationState) = sutSite(context, upasargas, DerivationalEnvironment.SAMAVAYA) != null
    override fun apply(context: DerivationState) = addSut(context, requireNotNull(sutSite(context, upasargas, DerivationalEnvironment.SAMAVAYA)), sutra)
}

/**
 * 6.1.139 उपात्प्रतियत्नवैकृतवाक्याध्याहारेषु: after उप, कृ takes सुट् when it means imparting a quality (प्रतियत्न),
 * an alteration (वैकृत) or supplying what a sentence leaves out (वाक्याध्याहार): उपस्कृता कन्या, उपस्कृतं ब्रूते.
 */
object UpatPratiyatnaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.139", text = "उपात्प्रतियत्नवैकृतवाक्याध्याहारेषु",
    hindiExplanation = "प्रतियत्न, वैकृत और वाक्याध्याहार अर्थों में उप से परे कृ धातु को सुट् आगम होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610139,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private val upasargas = setOf("उप")
    private val sense = DerivationalEnvironment.PRATIYATNA_VAIKRTA_VAKYADHYAHARA
    override fun matches(context: DerivationState) = sutSite(context, upasargas, sense) != null
    override fun apply(context: DerivationState) = addSut(context, requireNotNull(sutSite(context, upasargas, sense)), sutra)
}
