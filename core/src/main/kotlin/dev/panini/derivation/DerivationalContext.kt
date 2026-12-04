package dev.panini.derivation

import dev.panini.core.Kala
import dev.panini.core.Lakara
import dev.panini.core.Linga
import dev.panini.core.PadaType
import dev.panini.core.Prayoga
import dev.panini.core.Purusha
import dev.panini.core.SamasaType
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti

/** The requested taddhita/kṛt meaning; distinct from grammatical facts established by rules. */
enum class DerivationalMeaning {
    APATYA, GOTRA, ANANTARA_APATYA, TADRAJA, SAMUHA, VISHAYA_DESE, NIVASA,
    TATRA_BHAVA, JATA, VYAKHYANA, TATAH_AGATA, ABHIJANA, ADHYAYANA_VEDANA,
    KARTR_VEDANA, APADANA, BHAVA, BHAVISYAT, CARATI, JIVATI,
    /** 3.3.173 आशिषि लिङ्लोटौ: the benedictive sense of liṅ (āśīrliṅ). */
    ASHIS,
}

/** Non-semantic derivational circumstances that govern rule applicability. */
enum class DerivationalEnvironment {
    ARDHADHATUKA, PRAGDIVYATIYA, UDICYA, ASATTVA, KRIYAYOGA, SVANGA,
    KALAVRTTI, CHATURARTHIKA, UNADI_LICENSED, DHATU_LOPA,
    /** The left word of a pada boundary is a non-final compound member, not itself an uttarapada. */
    SAMASA_PURVAPADA,
    /** Vedic usage (छन्दसि): licenses rules restricted to the Veda. */
    CHANDAS,
}

enum class PhonologicalRequest { GUNA, VRDDHI }
/** A completed expression is not necessarily followed by a pause. */
enum class SpeechBoundary { CONTINUATION, AVASANA }
enum class LetAugment { AT, AAT }
enum class LetFormation { PRESENT_STEM, SIP_AORIST }
enum class LetEOption { E, AI }

/** Typed morphosyntactic axes replace independent boolean-like feature flags. */
data class Rupa(
    val linga: Linga? = null,
    val vibhakti: Vibhakti? = null,
    val vacana: Vacana? = null,
    val purusha: Purusha? = null,
    val prayoga: Prayoga? = null,
    val lakara: Lakara? = null,
    val pada: PadaType? = null,
    /** Sambodhana is not one of the seven sup-vibhakti axes. */
    val isVocative: Boolean = false,
)

data class DerivationalContext(
    /** User-requested derivational meaning; rules establish grammar separately in samjnas. */
    val requestedMeaning: DerivationalMeaning? = null,
    /** Sanādi identities explicitly requested by the derivation input. */
    val requestedSanadi: Set<String> = emptySet(),
    /** Meanings established during the derivation by an executable sūtra. */
    val derivedMeanings: Set<DerivationalMeaning> = emptySet(),
    val environments: Set<DerivationalEnvironment> = emptySet(),
    val kala: Kala? = null,
    val phonologicalRequest: PhonologicalRequest? = null,
    val letAugment: LetAugment = LetAugment.AAT,
    val letFormation: LetFormation = LetFormation.PRESENT_STEM,
    val letEOption: LetEOption = LetEOption.E,
    val rupa: Rupa = Rupa(),
    /** Compound class established by the samāsa derivation, when applicable. */
    val samasaType: SamasaType? = null,
    /** Standalone derivations retain their historical pause-ending convention;
     * external sandhi supplies its own explicit endpoint. */
    val finalBoundary: SpeechBoundary = SpeechBoundary.AVASANA,
) {
    fun has(environment: DerivationalEnvironment): Boolean = environment in environments
}

/** Āśīrliṅ: liṅ in the benedictive sense (3.3.173), whose tiṅ are ārdhadhātuka by 3.4.116. */
val DerivationalContext.isAshirling: Boolean
    get() = rupa.lakara == Lakara.LING && requestedMeaning == DerivationalMeaning.ASHIS
