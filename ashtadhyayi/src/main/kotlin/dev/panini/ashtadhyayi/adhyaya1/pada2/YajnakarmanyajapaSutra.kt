package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.34 यज्ञकर्मण्यजपन्यूङ्खसामसु: so are the mantras in the rite, but not a mutter, the न्यूङ्ख or a chant: अग्निर्मूर्धा दिवः ककुत्. */
object YajnakarmanyajapaSutra : PrashnaSutra<PathaVakya, PathaVakya>("1.2.34", "यज्ञकर्मण्यजपन्यूङ्खसामसु",
    "यज्ञकर्म में मन्त्र एकश्रुति होते हैं, जप, न्यूङ्ख और साम को छोड़कर।", SutraType.NITYA, SutraAction.ADESHA, SutraRole.Vidhi) {
    override fun matches(context: PathaVakya) = context.says(PathaSense.YAJNAKARMAN) && !context.says(PathaSense.JAPA) && !context.says(PathaSense.NYUNKHA) && !context.says(PathaSense.SAMAN)

    override fun apply(context: PathaVakya) = context.ekashruti()
}
