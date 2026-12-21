package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.43 ऋतश्च संयोगादेः: ध्वृषीष्ट, ध्वरिषीष्ट; अस्मृषाताम्, अस्मरिषाताम्; but कृषीष्ट (Kāśikā).
 */
object RtashCaSamyogadehSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.43",
    text = "ऋतश्च संयोगादेः",
    hindiExplanation = "संयोगादि ऋकारान्त धातु के बाद आत्मनेपद के लिङ् और सिच् को विकल्प से इट् आगम होता है: स्मृषीष्ट, स्मरिषीष्ट।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720043,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.IT_PROCESSING,
), DerivationSutra {
    private fun index(context: DerivationState): Int? = context.atmanepadaLingSic()?.takeIf { at ->
        val root = context.terms[at - 1].varnas
        sutra !in context.terms[at].establishedBySutras && root.last() == Svara.R && root.size > 2 && root[0] is Vyanjana && root[1] is Vyanjana
    }

    override val hasAlternatives = true

    override fun matches(context: DerivationState) = index(context) != null

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> = state.withAndWithoutIt(requireNotNull(index(state)), sutra, itFirst = false)
}
