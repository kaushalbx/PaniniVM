package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalMeaning
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.runtime.SutraSource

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
