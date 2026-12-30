package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.4.50 त्रिप्रभृतिषु शाकटायनस्य: in the view of Śākaṭāyana nothing is doubled in a cluster of three or more: इन्द्रः, राष्ट्रम्. */
object TriprabhrtishuShakatayanasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.50", text = "त्रिप्रभृतिषु शाकटायनस्य",
    hindiExplanation = "शाकटायन के मत में तीन या अधिक संयुक्त वर्णों में द्वित्व नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 8, pada = 4, optional = false, kramaValue = 840050,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun bars(context: DerivationState, sounds: List<Varna>, at: Int): Boolean {
        if (!context.says(DerivationalEnvironment.SHAKATAYANA_MATA)) return false
        var from = at; while (from > 0 && sounds[from - 1] is Vyanjana) from--
        var to = at; while (to < sounds.lastIndex && sounds[to + 1] is Vyanjana) to++
        return to - from >= 2
    }

    /** 8.4.46, 8.4.47 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "8.4.50 acts through 8.4.46, 8.4.47.")
}
