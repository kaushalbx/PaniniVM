package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.1.14 यथास्वे यथायथम्: each as it is, or as is its own: ज्ञाताः सर्वे पदार्था य॒था॒य॒थम् (Kāśikā). */
object YathasveYathayathamSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.1.14",
    text = "यथास्वे यथायथम्",
    hindiExplanation = "यथास्व अर्थ में यथायथम् निपातन है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 1,
    optional = false,
    kramaValue = 810014,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.undoubled()?.let { it.stem == "यथा" && it.sense == DvirvacanaSense.YATHASVA } == true

    override fun apply(context: DerivationState) = DerivationChange(context.withWord(context.terms.single().id, "यथायथम्", sutra), "8.1.14 gives यथायथम् ready-made.")
}
