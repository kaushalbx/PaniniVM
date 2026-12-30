package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.7 मृडमृदगुधकुषक्लिशवदवसः क्त्वा: मृडित्वा, मृदित्वा, गुधित्वा, कुषित्वा, क्लिशित्वा, उदित्वा, उषित्वा. */
object MrdamrdagudhaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.7", text = "मृडमृदगुधकुषक्लिशवदवसः क्त्वा",
    hindiExplanation = "मृड्, मृद्, गुध्, कुष्, क्लिश्, वद्, वस् से पर क्त्वा कित् रहता है।",
    type = SutraType.APAVADA, chapter = 1, pada = 2, optional = false, kramaValue = 120007,
    role = SutraRole.Vidhi, action = SutraAction.ATIDESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private val roots = setOf("मृड्", "मृद्", "गुध्", "कुष्", "क्लिश्", "वद्", "वस्")

    fun names(root: DerivationTerm) = root.varnas.toDevanagari() in roots || root.taughtVarnas().toDevanagari() in roots

    /** the rules that ask for a kit affix asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.7 acts through the rules that ask for a kit affix.")
}
