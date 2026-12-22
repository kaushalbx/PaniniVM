package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.85 न भूसुधियोः: a stem of भू and सुधी take no यण् of 6.4.82–6.4.83 before a vowel-initial सुप्; 6.4.77 gives उवङ्, इयङ्: प्रतिभुवौ, सुधियौ (Kāśikā).
 * It acts by keeping 6.4.82 and 6.4.83 away.
 */
object NaBhuSudhiyohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.85",
    text = "न भूसुधियोः",
    hindiExplanation = "भू (धातु से बना शब्द) और सुधी को अजादि सुप् परे रहते यण् नहीं होता: स्वभुवौ, सुधियौ।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640085,
    role = SutraRole.Nishedha,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    /** 6.4.82 and 6.4.83 may not give [stem] यण्. */
    internal fun forbids(stem: DerivationTerm): Boolean = stem.sourceDhatuId == "01.0001" || stem.upadesha == "सुधी" || stem.surface == "सुधी"

    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.4.85 keeps यण् away from भू and सुधी.")
}
