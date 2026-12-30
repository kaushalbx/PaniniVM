package dev.panini.shiksha

/**
 * Central Pāṇinian Saṁjñās (Grammatical Labels).
 */
sealed interface Samjna {

    /** Morphological & Structural Units (अङ्ग/पद भेद - Aṣṭādhyāyī 1.3.1, 1.4.13, 1.4.14) */
    enum class Unit : Samjna {
        DHATU, PRATYAYA, ANGA, PADA, PRATIPADIKA, SAMASA, AVAYAVA, UPASARJANA
    }

    /** Affix & Suffix Classifications (प्रत्यय भेद - Aṣṭādhyāyī 3.1.93, 3.3.1, 4.1.76) */
    enum class Affix : Samjna {
        KRT, KRTYA, UPAPADA, UNADI, TADDHITA, SARVADHATUKA, ARDHADHATUKA,
        GHAN, NVUL, TRC, KTA, SHATRU, SHANAC, GHINUN, KRTVASUC, SUC, DHA, SHAS, CVI, SATI, CARAT,
        AN, IN, CHHA, MATUP, MAYAT, TAL, KTVA, LYAP, LYUT, TUMUN, TAVYA,
        ANIYAR, NYAT, YAT, KTAVATU, NISHTHA, NIC, SAN, YAN, KYAC,
        YAN_LUK, CAN, TAP, NIP, NIS, NIN, TI_PRATYAYA, TVA, TARAP,
        TAMAP, KVASU, KANAC, YANG, SANADYANTA_DHATU, AN_PRATYAYA,
        IN_PRATYAYA, YAN_PRATYAYA, APATYA, ASUN, USI, ISI, KA, NAMUL, IK_PRATYAYA, AP, KTIN, KVIP, KHAL, NANG_PRATYAYA, NAN_PRATYAYA, DAP, CAP, UNG, TADRAJA
    }

    /** Phonological & Vowel Grade Classifications (स्वर/गुण/वृद्धि - Aṣṭādhyāyī 1.1.1, 1.1.2, 1.1.7) */
    enum class Phono : Samjna {
        VRDDHI, GUNA, IK, AC, HAL, SAMYOGA, ANUNASIKA, SAVARNA, IT, CONSONANT_STEM, UPADHA,

        /** 1.2.27 ऊकालोऽज्झ्रस्वदीर्घप्लुतः: the pada's final vowel is pluta (three mātrās). Pluti rests on meaning
         *  (8.2.82 ff.), so the caller supplies it; it is written ३ after the vowel. */
        PLUTA
    }

    /** Nominal & Gender Stem Attributes (अङ्ग विशेषण - Aṣṭādhyāyī 1.4.3, 1.4.7, 1.4.18) */
    enum class Stem : Samjna {
        NADI, GHI, BHA, GHU, PRAGRHYA, SARVANAMA, APRUKTA, SAMBUDDHI, SARVANAMASTHANA, SANKHYA, PURANA, ABHYASA, SHAT,
        /** The second of a word said twice (8.1.2). */
        AMREDITA
    }

    /** Indeclinables & Particles (अव्यय/निपात/गति - Aṣṭādhyāyī 1.1.37, 1.4.56, 1.4.59) */
    enum class Avyaya : Samjna {
        AVYAYA, NIPATA, GATI, UPASARGA,
        /** 1.4.83: a particle that goes with a noun and not with the verb. */
        KARMAPRAVACANIYA
    }

    /** Kāraka Roles (कारक संज्ञा - Aṣṭādhyāyī 1.4.23 - 1.4.55) */
    enum class Karaka : Samjna {
        KARTA, KARMA, KARANA, SAMPRADANA, APADANA, ADHIKARANA
    }

    /** VM-specific classifications and auxiliary categories used in execution */
    enum class Execution : Samjna {
        SHABDA, SANGRAHA, GANA, SATYA, NAMAPADA, REFERENCE, KRIDANTA, STRI_PRATYAYA,

        /**
         * अव्यक्तानुकरण (6.1.98): the pada imitates an inarticulate sound (पटत्). Like the nipāta saṃjñā it rests
         * on meaning, so the caller supplies it; it is never read from spelling.
         */
        AVYAKTANUKARANA
    }

    /** Technical operations defined by interpretive saṃjñā sūtras. */
    enum class Operation : Samjna {
        LOPA, LUK, SHLU, LUP
    }

    /** Lexical Target Names (रूढि संज्ञा - e.g., "कर्ण", "वायु") */
    data class Rudhi(val word: String) : Samjna

    companion object {
        val DHATU: Samjna = Unit.DHATU
        val PRATYAYA: Samjna = Unit.PRATYAYA
        val ANGA: Samjna = Unit.ANGA
        val PADA: Samjna = Unit.PADA
        val PRATIPADIKA: Samjna = Unit.PRATIPADIKA
        val SAMASA: Samjna = Unit.SAMASA
        val AVAYAVA: Samjna = Unit.AVAYAVA
        val UPASARJANA: Samjna = Unit.UPASARJANA

        val KRT: Samjna = Affix.KRT
        val KRTYA: Samjna = Affix.KRTYA
        val UPAPADA: Samjna = Affix.UPAPADA
        val KARMAPRAVACANIYA: Samjna = Avyaya.KARMAPRAVACANIYA
        val UNADI: Samjna = Affix.UNADI
        val TADDHITA: Samjna = Affix.TADDHITA
        val SARVADHATUKA: Samjna = Affix.SARVADHATUKA
        val ARDHADHATUKA: Samjna = Affix.ARDHADHATUKA
        val GHAN: Samjna = Affix.GHAN
        val AP: Samjna = Affix.AP
        val KTIN: Samjna = Affix.KTIN
        val KVIP: Samjna = Affix.KVIP
        val KA: Samjna = Affix.KA
        val NAMUL: Samjna = Affix.NAMUL
        val KHAL: Samjna = Affix.KHAL
        val NANG_PRATYAYA: Samjna = Affix.NANG_PRATYAYA
        val NAN_PRATYAYA: Samjna = Affix.NAN_PRATYAYA
        val IK_PRATYAYA: Samjna = Affix.IK_PRATYAYA
        val NVUL: Samjna = Affix.NVUL
        val TRC: Samjna = Affix.TRC
        val KTA: Samjna = Affix.KTA
        val SHATRU: Samjna = Affix.SHATRU
        val SATR: Samjna = Affix.SHATRU
        val SHANAC: Samjna = Affix.SHANAC
        val SANAC: Samjna = Affix.SHANAC
        val GHINUN: Samjna = Affix.GHINUN
        val KRTVASUC: Samjna = Affix.KRTVASUC
        val SUC: Samjna = Affix.SUC
        val DHA: Samjna = Affix.DHA
        val SHAS: Samjna = Affix.SHAS
        val CVI: Samjna = Affix.CVI
        val SATI: Samjna = Affix.SATI
        val CARAT: Samjna = Affix.CARAT
        val AN: Samjna = Affix.AN
        val IN: Samjna = Affix.IN
        val CHHA: Samjna = Affix.CHHA
        val MATUP: Samjna = Affix.MATUP
        val MAYAT: Samjna = Affix.MAYAT
        val TAL: Samjna = Affix.TAL
        val KTVA: Samjna = Affix.KTVA
        val LYAP: Samjna = Affix.LYAP
        val LYUT: Samjna = Affix.LYUT
        val TUMUN: Samjna = Affix.TUMUN
        val TAVYA: Samjna = Affix.TAVYA
        val ANIYAR: Samjna = Affix.ANIYAR
        val NYAT: Samjna = Affix.NYAT
        val YAT: Samjna = Affix.YAT
        val KTAVATU: Samjna = Affix.KTAVATU
        val NISHTHA: Samjna = Affix.NISHTHA
        val NIC: Samjna = Affix.NIC
        val SAN: Samjna = Affix.SAN
        val YAN: Samjna = Affix.YAN
        val KYAC: Samjna = Affix.KYAC
        val YAN_LUK: Samjna = Affix.YAN_LUK
        val CAN: Samjna = Affix.CAN
        val TAP: Samjna = Affix.TAP
        val NIP: Samjna = Affix.NIP
        val NIS: Samjna = Affix.NIS
        val NIN: Samjna = Affix.NIN
        val TI_PRATYAYA: Samjna = Affix.TI_PRATYAYA
        val DAP: Samjna = Affix.DAP
        val CAP: Samjna = Affix.CAP
        val UNG: Samjna = Affix.UNG
        val TADRAJA: Samjna = Affix.TADRAJA
        val TVA: Samjna = Affix.TVA
        val TARAP: Samjna = Affix.TARAP
        val TAMAP: Samjna = Affix.TAMAP
        val KVASU: Samjna = Affix.KVASU
        val KANAC: Samjna = Affix.KANAC
        val YANG: Samjna = Affix.YANG
        val SANADYANTA_DHATU: Samjna = Affix.SANADYANTA_DHATU
        val AN_PRATYAYA: Samjna = Affix.AN_PRATYAYA
        val IN_PRATYAYA: Samjna = Affix.IN_PRATYAYA
        val YAN_PRATYAYA: Samjna = Affix.YAN_PRATYAYA
        val APATYA: Samjna = Affix.APATYA
        val ASUN: Samjna = Affix.ASUN
        val USI: Samjna = Affix.USI
        /** The uṇādi इसि of सर्पिस्, हविस्. */
        val ISI: Samjna = Affix.ISI

        val VRDDHI: Samjna = Phono.VRDDHI
        val GUNA: Samjna = Phono.GUNA
        val IK: Samjna = Phono.IK
        val AC: Samjna = Phono.AC
        val HAL: Samjna = Phono.HAL
        val SAMYOGA: Samjna = Phono.SAMYOGA
        val ANUNASIKA: Samjna = Phono.ANUNASIKA
        val SAVARNA: Samjna = Phono.SAVARNA
        val IT: Samjna = Phono.IT
        val CONSONANT_STEM: Samjna = Phono.CONSONANT_STEM
        val UPADHA: Samjna = Phono.UPADHA

        val NADI: Samjna = Stem.NADI
        val GHI: Samjna = Stem.GHI
        val BHA: Samjna = Stem.BHA
        val GHU: Samjna = Stem.GHU
        val PRAGRHYA: Samjna = Stem.PRAGRHYA
        val SARVANAMA: Samjna = Stem.SARVANAMA
        val APRUKTA: Samjna = Stem.APRUKTA
        val SAMBUDDHI: Samjna = Stem.SAMBUDDHI
        val SARVANAMASTHANA: Samjna = Stem.SARVANAMASTHANA
        val SANKHYA: Samjna = Stem.SANKHYA
        val PURANA: Samjna = Stem.PURANA
        val ABHYASA: Samjna = Stem.ABHYASA
        val AMREDITA: Samjna = Stem.AMREDITA
        val SHAT: Samjna = Stem.SHAT

        val AVYAYA: Samjna = Avyaya.AVYAYA
        val NIPATA: Samjna = Avyaya.NIPATA
        val GATI: Samjna = Avyaya.GATI
        val UPASARGA: Samjna = Avyaya.UPASARGA

        val KARTA: Samjna = Karaka.KARTA
        val KARMA: Samjna = Karaka.KARMA
        val KARANA: Samjna = Karaka.KARANA
        val SAMPRADANA: Samjna = Karaka.SAMPRADANA
        val APADANA: Samjna = Karaka.APADANA
        val ADHIKARANA: Samjna = Karaka.ADHIKARANA

        val SHABDA: Samjna = Execution.SHABDA
        val SANGRAHA: Samjna = Execution.SANGRAHA
        val GANA: Samjna = Execution.GANA
        val SATYA: Samjna = Execution.SATYA
        val NAMAPADA: Samjna = Execution.NAMAPADA
        val REFERENCE: Samjna = Execution.REFERENCE
        val KRIDANTA: Samjna = Execution.KRIDANTA
        val STRI_PRATYAYA: Samjna = Execution.STRI_PRATYAYA
        val AVYAKTANUKARANA: Samjna = Execution.AVYAKTANUKARANA
        val LOPA: Samjna = Operation.LOPA
        val LUK: Samjna = Operation.LUK
        val SHLU: Samjna = Operation.SHLU
        val LUP: Samjna = Operation.LUP

        private val allValues: Map<String, Samjna> by lazy {
            val map = mutableMapOf<String, Samjna>()
            Unit.entries.forEach { map[it.name] = it }
            Affix.entries.forEach { map[it.name] = it }
            Phono.entries.forEach { map[it.name] = it }
            Stem.entries.forEach { map[it.name] = it }
            Avyaya.entries.forEach { map[it.name] = it }
            Karaka.entries.forEach { map[it.name] = it }
            Execution.entries.forEach { map[it.name] = it }
            Operation.entries.forEach { map[it.name] = it }
            map
        }

        fun valueOf(name: String): Samjna {
            return allValues[name] ?: throw IllegalArgumentException("No Samjna constant found with name $name")
        }
    }
}
