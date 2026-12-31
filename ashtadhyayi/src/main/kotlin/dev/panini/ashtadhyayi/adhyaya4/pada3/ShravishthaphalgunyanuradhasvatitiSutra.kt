package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 4.3.34 श्रविष्ठाफल्गुन्यनुराधास्वातितिष्यपुनर्वसुहस्तविशाखाषाढाबहुलाल्लुक्: श्रविष्ठ, फल्गुन, अनुराध, स्वाति, पुनर्वसु, विशाख.
 *
 * Vārttika: `ShravishthaShadhabhyamChanVartika`.
 */
object ShravishthaphalgunyanuradhasvatitiSutra : TaddhitaLukSutra(
    "4.3.34", "श्रविष्ठाफल्गुन्यनुराधास्वातितिष्यपुनर्वसुहस्तविशाखाषाढाबहुलाल्लुक्",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् होता है।",
    setOf(DerivationalMeaning.JATA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.isIn("श्रविष्ठा", "फल्गुनी", "अनुराधा", "स्वाति", "तिष्य", "पुनर्वसु", "हस्त", "विशाखा", "अषाढा", "बहुला")
}
