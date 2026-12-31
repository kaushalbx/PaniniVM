package dev.panini.ganapatha

/**
 * The roots of 3.1.27 कण्ड्वादिभ्यो यक्. They stand in the Gaṇapāṭha and not in the Dhātupāṭha, and each takes यक् in its own sense before it is
 * conjugated: कण्डूयति, असूयति, महीयते. The senses are those of the tradition of the gaṇa (Siddhāntakaumudī, कण्ड्वादयः).
 */
object KandvadiRoots {
    const val YAK: String = "यक्"
    private const val GANA = 35

    /** ञ् at the end gives both padas (1.3.72), ङ् the ātmanepada (1.3.12). */
    class Root(val upadesha: String, val artha: String, val english: String, val takesObject: Boolean) {
        val takesBothPadas: Boolean get() = upadesha.endsWith("ञ्")
        val isAtmanepadin: Boolean get() = upadesha.endsWith("ङ्")
    }

    private val senses: Map<String, Root> = listOf(
        Root("कण्डूञ्", "गात्रविघर्षणे", "to scratch", true), Root("मन्तु", "अपराधे रोषे च", "to offend, to be angry", false),
        Root("हृणीङ्", "रोषणे लज्जायां च", "to be angry, to be ashamed", false), Root("वल्गु", "पूजामाधुर्ययोः", "to honour, to be lovely", true),
        Root("असु", "असूयायाम्", "to find fault with", true), Root("महीङ्", "पूजायाम्", "to be honoured", false),
        Root("लोट्", "धौर्त्ये", "to cheat", false), Root("लेट्", "धौर्त्ये", "to cheat", false),
        Root("इरस्", "ईर्ष्यायाम्", "to envy", true), Root("इरज्", "ईर्ष्यायाम्", "to envy", true), Root("इरञ्", "ईर्ष्यायाम्", "to envy", true),
        Root("उषस्", "प्रभातीभावे", "to dawn", false), Root("मेधा", "आशुग्रहणे", "to grasp quickly", true), Root("कुषुभ", "क्षेपे", "to throw", true),
        Root("मगध", "परिवेष्टने", "to surround", true), Root("तन्तस्", "दुःखे", "to be in pain", false), Root("पम्पस्", "दुःखे", "to be in pain", false),
        Root("सुख", "तत्क्रियायाम्", "to be happy", false), Root("दुःख", "तत्क्रियायाम्", "to be in pain", false), Root("सपर", "पूजायाम्", "to worship", true),
        Root("अरर", "आराकर्मणि", "to work with an awl", true), Root("भिषज्", "चिकित्सायाम्", "to heal", true), Root("भिष्णुज्", "उपसेवायाम्", "to attend on", true),
        Root("इषुध", "शरधारणे", "to hold arrows", false), Root("चरण", "गतौ", "to go", true), Root("वरण", "गतौ", "to go", true),
        Root("चुरण", "चौर्ये", "to steal", true), Root("भुरण", "धारणपोषणयोः", "to support", true), Root("गद्गद", "वाक्स्खलने", "to stammer", false),
        Root("एला", "विलासे", "to play", false), Root("केला", "विलासे", "to play", false), Root("खेला", "विलासे", "to play", false),
        Root("लेखा", "स्खलने", "to stumble", false), Root("लिट्", "अल्पकुत्सनयोः", "to be small, to blame", false), Root("रेखा", "श्लाघासादनयोः", "to praise, to reach", true),
        Root("द्रवस्", "परितापपरिचरणयोः", "to suffer, to attend on", false), Root("तिरस्", "अन्तर्धौ", "to vanish", false), Root("अगद", "नीरोगत्वे", "to be healthy", false),
        Root("उरस्", "बलार्थे", "to be strong", false), Root("तरण", "गतौ", "to go", true), Root("पयस्", "प्रसृतौ", "to flow", false),
        Root("संभूयस्", "प्रभूतभावे", "to be plentiful", false),
    ).associateBy { it.upadesha }

    /** The root written [text], as the gaṇa has it (कण्डूञ्) or without its marker (कण्डू); null when the gaṇa has no such root. */
    fun find(text: String): Root? = listOf(text, text + "ञ्", text + "ङ्").firstNotNullOfOrNull { form ->
        form.takeIf { GanaPatha.contains(GANA, it) }?.let { senses[it] ?: Root(it, "", "", true) } }

    /** Whether यक् after [text] is that of 3.1.27 and not that of the passive (3.1.67). */
    fun isRoot(text: String): Boolean = GanaPatha.contains(GANA, text)
}
