package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.97 अम्बाम्बगोभूमिसव्यापद्वित्रिकुशेकुशङ्क्वङ्गुमञ्जिपुञ्जिपरमेबर्हिर्दिव्यग्निभ्यः स्थः: the स् of स्थ (not स्था) after these words becomes ष्: अम्बष्ठः, गोष्ठः, सव्येष्ठा, परमेष्ठी, दिविष्ठः, अग्निष्ठः.
 */
internal object AmbambagobhumiSthahSutra : ShatvaSutra("8.3.97", "अम्बाम्बगोभूमिसव्यापद्वित्रिकुशेकुशङ्क्वङ्गुमञ्जिपुञ्जिपरमेबर्हिर्दिव्यग्निभ्यः स्थः",
    "अम्ब, आम्ब, गो, भूमि, सव्य, अप, द्वि, त्रि, कु, शेकु, शङ्कु, अङ्गु, मञ्जि, पुञ्जि, परमे, बर्हिस्, दिवि और अग्नि के बाद स्थ के सकार को षकार होता है, जैसे अम्बष्ठः, गोष्ठः, सव्येष्ठा, परमेष्ठी, दिविष्ठः।", 830097) {
    override fun site(state: DerivationState): SaSite? =
        state.padadiSa(named("अम्ब", "आम्ब", "गो", "भूमि", "सव्य", "सव्ये", "अप", "द्वि", "त्रि", "कु", "शेकु", "शङ्कु", "अङ्गु", "मञ्जि", "पुञ्जि", "परमे", "बर्हिस्", "बर्हिः", "बर्हिर्", "दिवि", "अग्नि"), { it.startsWith("स्थ") && !it.startsWith("स्था") }, compound = true, upasarga = false)
}
