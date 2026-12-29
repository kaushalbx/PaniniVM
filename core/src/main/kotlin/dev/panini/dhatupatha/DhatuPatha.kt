package dev.panini.dhatupatha

import dev.panini.execution.DhatuOperation

/** Read-only lookup over the Dhātupāṭha sections currently represented. */
object DhatuPatha {
    var provider: () -> List<Dhatu> = { emptyList() }

    val all: List<Dhatu> get() {
        val list = provider()
        if (list.isNotEmpty()) return list
        runCatching {
            Class.forName("dev.panini.dhatupatha.DhatuPathaRegistration")
        }
        return provider()
    }

    /** The roots by id, built once for each list the provider gives; an id listed twice finds nothing, as before. */
    @Volatile private var idIndex: Pair<List<Dhatu>, Map<String, Dhatu?>>? = null

    fun find(id: String): Dhatu? {
        val list = all
        val index = idIndex?.takeIf { it.first === list }?.second
            ?: list.groupBy { it.id }.mapValues { (_, roots) -> roots.singleOrNull() }.also { idIndex = list to it }
        return index[id]
    }

    @Volatile private var formIndex: Pair<List<Dhatu>, Map<String, Dhatu>>? = null

    /** The first root listed whose upadeśa or derivational form is [form]. */
    fun firstWithForm(form: String): Dhatu? {
        val list = all
        val index = formIndex?.takeIf { it.first === list }?.second ?: HashMap<String, Dhatu>().also { map ->
            list.forEach { root -> map.putIfAbsent(root.upadesha, root); map.putIfAbsent(root.derivationalSurface, root) }
            formIndex = list to map
        }
        return index[form]
    }

    @Volatile private var writtenIndex: Pair<List<Dhatu>, Map<String, List<Dhatu>>>? = null

    /** Every root listed whose upadeśa, source surface or derivational surface is [form], in the order of the list. */
    fun writtenAs(form: String): List<Dhatu> {
        val list = all
        val index = writtenIndex?.takeIf { it.first === list }?.second ?: HashMap<String, MutableList<Dhatu>>().also { map ->
            list.forEach { root -> setOf(root.upadesha, root.sourceSurface, root.derivationalSurface).forEach { map.getOrPut(it) { mutableListOf() } += root } }
            writtenIndex = list to map
        }
        return index[form].orEmpty()
    }

    /**
     * Entries the Dhātupāṭha numbering lists inside ghaṭādi that are gaṇasūtras, not roots: 01.0929 शमो दर्शने and
     * 01.0930 यमोऽपरिवेषणे make शम् and यम् mit in those meanings. A lookup by form never takes them for the root
     * itself when the root (शमुँ, यमँ उपरमे) is listed.
     */
    val ganasutraEntryIds: Set<String> = setOf("01.0929", "01.0930")

    /** आङः शासु इच्छायाम्: this शास् is used only with आ (आशास्ते), so शास् alone is 02.0070, to rule (शास्ति, शिष्यते). */
    private const val AFTER_AN_ONLY = "02.0012"

    /** Candidates for a root named by form, with the gaṇasūtra entries and the root that needs आङ् last. */
    fun preferRoots(candidates: List<Dhatu>): List<Dhatu> = candidates.sortedBy { it.id in ganasutraEntryIds || it.id == AFTER_AN_ONLY }

    fun findOneByUpadesha(upadesha: String): Dhatu? = all.single { it.upadesha == upadesha }

    fun resolveOperation(dhatuUpadesha: String, operationName: String): DhatuOperation {
        val dhatu = all.firstOrNull { 
            (it.upadesha == dhatuUpadesha || it.id == dhatuUpadesha) &&
            it.operations.any { op -> op.name == operationName }
        } ?: all.firstOrNull { 
            it.upadesha == dhatuUpadesha || it.id == dhatuUpadesha
        } ?: error("Dhātu not found in registry: $dhatuUpadesha")
        return dhatu.operations.firstOrNull { it.name == operationName }
            ?: error("Operation '$operationName' not found for dhātu $dhatuUpadesha")
    }
}
