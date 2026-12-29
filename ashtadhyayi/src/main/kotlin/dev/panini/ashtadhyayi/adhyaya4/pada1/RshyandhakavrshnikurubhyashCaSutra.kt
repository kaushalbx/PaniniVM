package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.114 ऋष्यन्धकवृष्णिकुरुभ्यश्च: वासिष्ठ, वैश्वामित्र, वासुदेव, नाकुल. That a name is a ṛṣi's or of one of these three families is stated, except for the names the Kāśikā gives. अत्रि takes ढक् by the later 4.1.122. */
object RshyandhakavrshnikurubhyashCaSutra : TaddhitaAffixSutra(
    "4.1.114", "ऋष्यन्धकवृष्णिकुरुभ्यश्च",
    "ऋषि, अन्धक, वृष्णि और कुरु वंश के नामों से अपत्य अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("अण्"), blocks = setOf("4.1.95"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.RSHI) || stem.isIn("वसिष्ठ", "विश्वामित्र", "श्वफल्क", "रन्धस", "वसुदेव", "अनिरुद्ध", "नकुल", "सहदेव")
}
