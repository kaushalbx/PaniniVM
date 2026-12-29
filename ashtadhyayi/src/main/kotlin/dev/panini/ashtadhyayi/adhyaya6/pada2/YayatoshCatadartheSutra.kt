package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.156 ययतोश्चातदर्थे: अ॒द॒न्त्यम्, अ॒पा॒श्या; but अपा॑द्यम् (Kāśikā).
 */
object YayatoshCatadartheSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.156",
    text = "ययतोश्चातदर्थे",
    hindiExplanation = "गुण के निषेध में नञ् से परे, तादर्थ्य से भिन्न अर्थ के य और यत् वाला तद्धितान्त अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620156,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.type == dev.panini.core.SamasaType.NAN_TATPURUSA && SamasaSense.GUNAPRATISHEDHA in s.senses && SamasaSense.YAYAT_ATADARTHA in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.156: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
