package dev.panini.execution

/**
 * The older way to keep a result (§16.1): `… ततः फल + अम् X + ङि स्था + णिच् …`. After a prior action, `ततः X + ङि स्था + णिच्`
 * already places that action's result (§6.3), so `फल + अम्` adds nothing. The form still runs; the warning offers the shorter one.
 */
internal object OlderKeptResults {
    const val CODE = "OLDER_KEPT_RESULT"

    private val written = Regex("""ततः(\s+)फल \+ अम्(\s+)(\S+ \+ ङि)(\s+)स्था \+ णिच्""")

    fun analyze(source: String): List<PrakriyaDiagnostic> = written.findAll(source)
        .filterNot { match -> source.lastIndexOf('\n', match.range.first).let { start -> source.substring(start + 1, match.range.first).trimStart().startsWith("#") } }
        .map { match ->
            PrakriyaDiagnostic(
                offset = match.range.first,
                length = match.value.length,
                message = "'फल + अम्' is not needed after a prior action: write 'ततः ${match.groupValues[3]} स्था + णिच्' (§6.3).",
                severity = PrakriyaDiagnosticSeverity.WARNING,
                replacement = "ततः${match.groupValues[1]}${match.groupValues[3]}${match.groupValues[4]}स्था + णिच्",
                code = CODE,
                offendingText = match.value,
            )
        }.toList()
}

/**
 * The older way to order reusable actions (§16.1): `… पूर्व + ङस् पर + ङस् एका + सुँ कृ …`, "make the former and the latter one". Instrumental action
 * nouns with `ततः` say the same (§6.2). The form still runs; the warning names the newer one. The two actions are written out differently
 * there, so no automatic fix is offered.
 */
internal object OlderPurvaparaOrders {
    const val CODE = "OLDER_PURVAPARA_ORDER"

    private val written = Regex("""पूर्व \+ ङस्\s+पर \+ ङस्\s+एका \+ सुँ""")

    fun analyze(source: String): List<PrakriyaDiagnostic> = written.findAll(source)
        .filterNot { match -> source.lastIndexOf('\n', match.range.first).let { start -> source.substring(start + 1, match.range.first).trimStart().startsWith("#") } }
        .map { match ->
            PrakriyaDiagnostic(offset = match.range.first, length = match.value.length,
                message = "'पूर्वस्य परस्य एका' orders actions the older way: write the actions as instrumental action nouns joined by ततः (§6.2).",
                severity = PrakriyaDiagnosticSeverity.WARNING, code = CODE, offendingText = match.value)
        }.toList()
}
