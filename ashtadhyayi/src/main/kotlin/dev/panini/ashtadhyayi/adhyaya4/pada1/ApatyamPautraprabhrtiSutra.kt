package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.sutra.SutraType

/** 4.1.162 अपत्यं पौत्रप्रभृति गोत्रम्: गार्ग्य. */
object ApatyamPautraprabhrtiSutra : TaddhitaAtideshaSutra(
    "4.1.162", "अपत्यं पौत्रप्रभृति गोत्रम्",
    "सूत्र में कहे शब्दों में यह अर्थ गोत्र माना जाता है।",
    setOf(DerivationalMeaning.APATYA), DerivationalMeaning.GOTRA, blocks = setOf("4.1.92", "4.1.95", "4.1.96", "4.1.97", "4.1.98", "4.1.99", "4.1.100", "4.1.101", "4.1.102", "4.1.103", "4.1.104", "4.1.105", "4.1.106", "4.1.107", "4.1.108", "4.1.110", "4.1.111", "4.1.112", "4.1.113", "4.1.114", "4.1.115", "4.1.116", "4.1.117", "4.1.118", "4.1.119", "4.1.120", "4.1.121", "4.1.122", "4.1.123", "4.1.124", "4.1.125", "4.1.126", "4.1.127", "4.1.128", "4.1.129", "4.1.130", "4.1.131", "4.1.132", "4.1.133", "4.1.134", "4.1.135", "4.1.136", "4.1.137", "4.1.138", "4.1.139", "4.1.140", "4.1.141", "4.1.142", "4.1.143", "4.1.144", "4.1.145", "4.1.146", "4.1.147", "4.1.148", "4.1.149", "4.1.150", "4.1.151", "4.1.152", "4.1.153", "4.1.154", "4.1.155", "4.1.156", "4.1.157", "4.1.158", "4.1.159", "4.1.160", "4.1.161"), type = SutraType.SAMJNA,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = listOf(DerivationalEnvironment.PAUTRA_PRABHRTI, DerivationalEnvironment.VAMSHYA_JIVATI, DerivationalEnvironment.BHRATR_JYAYAS_JIVATI, DerivationalEnvironment.SAPINDA_STHAVIRA_JIVATI).any(state::says)
}
