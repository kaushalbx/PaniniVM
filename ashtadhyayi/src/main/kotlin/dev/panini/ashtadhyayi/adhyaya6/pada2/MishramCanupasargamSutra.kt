package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.154 मिश्रं चानुपसर्गमसंधौ: गु॒ड॒मि॒श्राः; but गु॒डसं॑मिश्राः, and ब्रा॒ह्म॒णमि॑श्रो राजा of an alliance (Kāśikā). The sense is the speaker's to state.
 */
object MishramCanupasargamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.154",
    text = "मिश्रं चानुपसर्गमसंधौ",
    hindiExplanation = "तृतीयान्त के बाद, समझौते का अर्थ न हो तो, उपसर्गरहित मिश्र अन्त में उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620154,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.purvapada == "TRTIYA" && s.second == "मिश्र" && !(SamasaSense.SANDHI_SAMAYA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.154: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
