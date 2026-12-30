package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.2.80 उपमानं शब्दार्थप्रकृतावेव: a first member that names a likeness is accented on its first vowel before णिनि only of a root that by itself means a sound: उष्ट्र॑क्रोशी, ध्वाङ्क्ष॑रावी; but वृकव॒ञ्ची. */
object UpamanamShabdarthaprakrtavevaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.80", text = "उपमानं शब्दार्थप्रकृतावेव",
    hindiExplanation = "उपमानवाची पूर्वपद शब्दार्थक धातु वाले णिनि से पहले ही आद्युदात्त होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 2, optional = false, kramaValue = 620080,
    role = SutraRole.Vidhi, action = SutraAction.VIDHI, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean = s.tatpurusha && SamasaSense.NINI in s.senses && SamasaSense.UPAMANA in s.senses && SamasaSense.SHABDARTHA in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(0, sutra), "6.2.80 accents ${s.first} + ${s.second}.")
    }
}
