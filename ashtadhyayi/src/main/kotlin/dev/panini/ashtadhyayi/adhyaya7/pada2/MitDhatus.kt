package dev.panini.ashtadhyayi.adhyaya7.pada2

/**
 * मित् roots of the Dhātupāṭha gaṇasūtras: जनीजॄष्क्नसुरञ्जोऽमन्ताश्च, with न कम्यमिचमाम्, and core घटादि roots.
 * The घटादि list here is a partial slice, not the whole group.
 */
internal object MitDhatus {
    private val excludedAmanta = setOf("कम्", "अम्", "चम्")
    // The घटादि roots are named by their entries below; by spelling they would take in other roots too (णटँ नृत्तौ: नाटयति).
    private val listed = setOf("जन्", "जॄ", "क्नस्", "रञ्ज्")

    fun isMit(root: String): Boolean = root in listed || (root.endsWith("म्") && root !in excludedAmanta)

    /** The मित् roots by their Dhātupāṭha entry: घटादि, and from the चुरादि ज्ञप मिच्च to चिञ् चयने: ज्ञपयति, यमयति. */
    private val ids = (867..932).map { "01.0$it" }.filterNot { it == "01.0877" || it == "01.0912" }.toSet() + setOf("01.0951", "01.0955") + (118..124).map { "10.0$it" } +
        // दलिवलिस्खलिरणिध्वनित्रपिक्षपयश्च: दलयति, वलयति, स्खलयति, रणयति, त्रपयति, क्षपयति.
        setOf("01.0629", "01.0564", "01.0625", "01.0513", "01.0434", "01.1061") + "04.0025" // जॄष्: जरयति; क्रथ् keeps its आ by the क्राथ of 2.3.56 (Kāśikā)

    /**
     * ज्वलह्वलह्मलनमामनुपसर्गाद्वा and ग्लास्नावनुवमां च: without an upasarga these are मित् or not (ज्वलयति, ज्वालयति;
     * ग्लपयति, ग्लापयति). The verb tables take no upasarga, so both forms are given.
     */
    // ज्वल दीप्तौ is listed twice; the घटादि entry only repeats the later one to make it मित्.
    val optionalIds = setOf("01.0916", "01.0917", "01.0918", "01.1136", "01.1051", "02.0047", "01.0951", "01.0984", "01.0965", "01.0915", "08.0008")

    /** Of the चुरादि roots only ज्ञप् to चिञ् are मित् (ज्ञपादयो मितः, नान्ये मितोऽहेतौ): नाटयति, घाटयति, प्राथयति. */
    /** A मित् root by its entry: always, or optionally (see [optionalIds]). */
    fun isListedMit(term: dev.panini.derivation.DerivationTerm): Boolean = term.sourceDhatuId in ids || term.sourceDhatuId in optionalIds

    fun isMit(term: dev.panini.derivation.DerivationTerm): Boolean = term.sourceDhatuId !in optionalIds && (term.sourceDhatuId in ids ||
        // The entry decides, since a सन् stem is conjugated as भ्वादि: शिशामयिषते.
        term.gana != dev.panini.core.DhatuGana.CURADI && term.sourceDhatuId?.startsWith("10.") != true && isMit(term.surface))

    /** With an upasarga the optional roots are मित् outright (अनुपसर्गाद्वा): प्रणमय्य, प्रज्वलयति. */
    fun hasUpasarga(context: dev.panini.derivation.DerivationState): Boolean =
        context.samjnas.any { it.samjna.toString() in setOf("GATI", "UPASARGA") }

    /** मित् here: always, or (for [optionalIds]) when an upasarga stands before the root. */
    fun isMitIn(context: dev.panini.derivation.DerivationState, term: dev.panini.derivation.DerivationTerm): Boolean =
        isMit(term) || term.sourceDhatuId in optionalIds && hasUpasarga(context)
}
