package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.2.199 परादिश्छन्दसि बहुलम्: in the Veda the second member, chiefly सक्थ, may be accented on its first vowel: अ॒ञ्जि॒सक्थ॑म्, ऋ॒जु॒बाहुः॑, वा॒क्पतिः॑. */
object ParadishChandasiBahulamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.199", text = "परादिश्छन्दसि बहुलम्",
    hindiExplanation = "वेद में सक्थ आदि उत्तरपद बहुल करके आद्युदात्त होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 2, optional = true, kramaValue = 620199,
    role = SutraRole.Vidhi, action = SutraAction.VIDHI, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean = SamasaSense.CHANDASI in s.senses && s.second in setOf("सक्थ", "बाहु", "पति")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.samasa!!.uttaradi, sutra), "6.2.199 accents ${s.first} + ${s.second}.")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> = listOf(apply(state), DerivationChange(state, "6.2.199 is optional.", applied = false))
}
