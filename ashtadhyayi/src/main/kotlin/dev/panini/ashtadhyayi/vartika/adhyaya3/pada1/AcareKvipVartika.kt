package dev.panini.ashtadhyayi.vartika.adhyaya3.pada1

import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.core.PadaType
import dev.panini.derivation.*
import dev.panini.shiksha.Samjna
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/**
 * Vārttika on 3.1.11: अवगल्भते, क्लीबते, होडते, and in the view of some after any noun: अश्वति, गर्दभति. The speaker asks for क्विप्; nothing of it is
 * heard (1.3.3, 1.3.8, 6.1.67), so the noun itself is the root (3.1.32).
 */
object AcareKvipVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:3.1.11:acare-kvip", text = "आचारेऽवगल्भक्लीबहोडेभ्यः क्विब् वा वक्तव्यः",
    hindiExplanation = "अवगल्भ, क्लीब, होड से और कुछ के मत में सब प्रातिपदिकों से आचार अर्थ में क्विप् विकल्प से होता है।",
    type = SutraType.VIBHASHA, chapter = 3, pada = 1, optional = false, kramaValue = 310011,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, blocks = setOf("3.1.10", "3.1.11"),
), DerivationSutra {
    override val source = SutraSource.Vartika("3.1.11", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/3/3.1.11.htm")

    /** The three are taught with an अनुदात्त it, so they are ātmanepadin (1.3.12); the rest are not (1.3.78). */
    fun pada(stem: String) = if (stem in setOf("अवगल्भ", "क्लीब", "होड")) PadaType.ATMANEPADA else PadaType.PARASMAIPADA

    fun asked(state: DerivationState) = VartikaSetting.on && ("क्विप्" in state.context.requestedSanadi && state.context.requestedMeaning == DerivationalMeaning.ACARA)

    private fun stem(state: DerivationState) = state.terms.singleOrNull()?.takeIf { it.kind == TermKind.PRATIPADIKA && asked(state) && state.samjnas.none { given -> given.targetId == it.id && given.samjna == Samjna.DHATU } }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState) = requireNotNull(stem(context)).let { stem ->
        DerivationChange(context.withSamjnas(setOf(SamjnaAssignment(stem.id, Samjna.DHATU))), "The vārttika on 3.1.11 adds क्विप् to ${stem.surface}, and nothing of it is heard.") }
}
