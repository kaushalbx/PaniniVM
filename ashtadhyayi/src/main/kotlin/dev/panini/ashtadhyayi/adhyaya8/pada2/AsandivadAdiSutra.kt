package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.2.12 आसन्दीवदष्ठीवच्चक्रीवत्कक्षीवद्रुमण्वच्चर्मण्वती: in names, आसन → आसन्दीवत्, अस्थि → अष्ठीवत्, चक्र → चक्रीवत्, कक्ष्या → कक्षीवत्, लवण → रुमण्वत्, चर्मन् → चर्मण्वत् (चर्मण्वती).
 */
internal object AsandivadAdiSutra : VatvaSutra("8.2.12", "आसन्दीवदष्ठीवच्चक्रीवत्कक्षीवद्रुमण्वच्चर्मण्वती",
    "नाम के रूप में आसन्दीवत्, अष्ठीवत्, चक्रीवत्, कक्षीवत्, रुमण्वत् और चर्मण्वती — ये रूप ऐसे ही सिद्ध होते हैं।", 820012,
    senses = setOf(DerivationalEnvironment.SAMJNA),
    stems = mapOf("आसन" to "आसन्दी", "अस्थि" to "अष्ठी", "चक्र" to "चक्री", "कक्ष्या" to "कक्षी", "लवण" to "रुमण्", "चर्मन्" to "चर्मण्"))
