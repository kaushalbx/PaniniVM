package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.118 आपोजुषाणोवृष्णोवर्षिष्ठेऽम्बेऽम्बालेऽम्बिकेपूर्वे: in a yajus these stay before अ: आपो अस्मान्, जुषाणो अप्तुः, वृष्णो अंशुभ्याम्, वर्षिष्ठे
 * अधिनाके; and अम्बे and अम्बाले where अम्बिके comes after them: अम्बे अम्बाले अम्बिके.
 */
object ApoJushanoSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.118",
    text = "आपोजुषाणोवृष्णोवर्षिष्ठेऽम्बेऽम्बालेऽम्बिकेपूर्वे",
    hindiExplanation = "यजुस् में आपो, जुषाणो, वृष्णो, वर्षिष्ठे तथा अम्बिके से पूर्व अम्बे, अम्बाले अ परे प्रकृति से रहते हैं।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610118,
    role = SutraRole.Vidhi,
    action = SutraAction.NIYAMA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = engSandhis,
), DerivationSutra {
    private val words = listOf("आपो", "जुषाणो", "वृष्णो", "वर्षिष्ठे").map { it.toVarnas() }
    private val mothers = listOf("अम्बे", "अम्बाले").map { it.toVarnas() }
    private val ambike = "अम्बिके".toVarnas()

    private fun target(state: DerivationState) = if (!state.isYajus()) null else state.engBeforeAt { left, _ ->
        left.varnas in words || left.varnas in mothers && state.terms.dropWhile { it.id != left.id }.drop(1).any { it.varnas == ambike } }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.keepBoundary(requireNotNull(target(context)), engSandhis, sutra),
        "6.1.118 keeps the final ए or ओ and the अ after it as they are (प्रकृत्या).")
}
