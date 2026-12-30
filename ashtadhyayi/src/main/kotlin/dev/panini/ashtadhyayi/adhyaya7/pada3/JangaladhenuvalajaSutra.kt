package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.shiksha.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.25 जङ्गलधेनुवलजान्तस्य विभाषितमुत्तरम्: कौरुजङ्गलम्, कौरुजाङ्गलम्; वैश्वधेनवम्, वैश्वधैनवम्; सौवर्णवलजः, सौवर्णवालजः. */
object JangaladhenuvalajaSutra : UttarapadaVrddhiSutra(
    "7.3.25", "जङ्गलधेनुवलजान्तस्य विभाषितमुत्तरम्",
    "जङ्गल, धेनु, वलज अन्त वाले में पूर्वपद को नित्य और उत्तरपद को विकल्प से वृद्धि होती है।",
) {
    override fun place(stem: List<Varna>, state: DerivationState): MemberVrddhi? = later(stem, listOf("जङ्गल", "धेनु", "वलज"))?.let { MemberVrddhi(it, true to false, true to true) }
}
