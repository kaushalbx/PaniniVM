<!-- Part of the PVM language reference; sections keep the numbers they have everywhere (§13–16). -->
# Projects, running, editors and errors

[Language reference](README.md) · [Error codes](../error-codes.md)

## 13. Multi-file projects

Evaluating an entry file registers the definitions of every `.pvm` file beneath
its directory first. Top-level sentences in those other files do not run.

```text
my-project/
├── upakarana.pvm    # public and अन्तरङ्ग definitions
└── mukhya.pvm       # entry point
```

Public definitions are shared; `अन्तरङ्गा` ones serve only calls from their own
file. A file is used without being named, when the entry file names one of its
procedures. To say where a procedure comes from, bring it from its file, the
file in the ablative (1.4.24 ध्रुवमपायेऽपादानम्) and the procedures in the
accusative:

```pvm
उपकरण + ङसिँ योजन + अम् आङ् + णीञ् + लोट् + सिप् ।
```

(`उपकरणात् योजनम् आनय`.) `उपकरण` names `उपकरण.pvm`, or in Latin letters
`upakarana.pvm` or `upakarana_lib.pvm`. The import runs nothing. It decides which
file's procedure a name calls when two files have one of that name (without
it the call is ambiguous), and a file or procedure that is not there is
`IMPORT_NOT_FOUND` before anything runs. The compiler checks a module's
imports the same way. An import in the entry file may also bring a value:

```pvm
उपकरण + ङसिँ सीमाङ्क + अम् आङ् + णीञ् + लोट् + सिप् ।
```

(`उपकरणात् सीमाङ्कम् आनय`.) The top-level sentence of that file that sets `सीमाङ्क` (with `भवतु`, `इति … नाम सूची`, or
`… + ङि स्थापय`) runs before the program's own first sentence, after those that set what it is worked out from; nothing else of
the file runs. A name the file sets more than once has no one value to bring, so it too is `IMPORT_NOT_FOUND`. An entry-file `अपवाद` can override a library default. Examples:
[multifile](../../../projects/multifile/), [private scope](../../../projects/private_scope/),
[adhikāra domain](../../../projects/adhikara_domain/),
[taddhita inheritance](../../../projects/taddhita_inheritance/), and the largest,
an [account book](../../../projects/aya-vyaya/) in three files.

**The standard library.** An import whose file the project does not have is looked for among the files that ship
with PVM, so a program run on its own can use them too. A project file of the same name comes first.

| File | Procedures |
|---|---|
| `गणित` (`ganita.pvm`) | `द्विगुण` (a number taken twice), `मध्यमान` (the mean of two), `अन्तर` (the first less the second), `वर्गयोग` (the sum of their squares) |
| `सूची` (`suci.pvm`) | `समसदस्य` (the even members), `द्विगुणित` (every member taken twice), `विविक्त` (each member once) |

```pvm
गणित + ङसिँ मध्यमान + अम् आङ् + णीञ् + लोट् + सिप् ।
चतुर् + शस् अष्टन् + शस् च मध्यमान + टा डुकृञ् + उ + लोट् + सिप् ।
```

(The mean of four and eight, षट्.) The files are ordinary PVM, under
`execution/src/main/resources/pvm-stdlib/`; the compiler compiles them into a module that imports them.

## 14. Running programs

```sh
./gradlew :cli:installDist
./cli/build/install/cli/bin/cli --eval path/to/mukhya.pvm
./cli/build/install/cli/bin/cli --compile path/to/mukhya.pvm ProgramName
./cli/build/install/cli/bin/cli --render-readable path/to/mukhya.pvm
```

On Windows:

```powershell
.\gradlew.bat :cli:installDist
.\cli\build\install\cli\bin\cli.bat --eval projects\number-guessing-game\number_guessing_game.pvm
```

Rerun `:cli:installDist` after source changes; `:cli:run` uses the current build
but does not refresh the installed launcher.
`installDist` also trains the launcher's ahead-of-time cache (`lib/pvm.aot`) on one example program, so later runs
start with the classes and methods that run needed, about a fifth faster. `--test file.pvm|directory` runs the
`भवेत्` checks of programs (§9.5).

**Tracing.** `--trace file.pvm` runs the program and shows each step as it happens: the operation the sentence
chose, its value, and the engine's account of it, including the kāraka sūtras that assigned each role (1.4.49 कर्तुरीप्सिततमं
कर्म, 2.3.2 कर्मणि द्वितीया, …). Use it to see why a sentence did what it did.

**Errors point to their explanation.** An error in the file that was run begins with its line there (`Line 12 Error: …`), and one in another file of the project names that file. A coded error is followed by a line naming it and its section, such as
`(SHOULD_HOLD: cli --explain SHOULD_HOLD; §9.5 in docs/reference/language/08-input-conditions-loops.md)`. `cli --explain
CODE` prints the code's entry from the [error reference](../error-codes.md). Where the fix is mechanical, the message itself
gives the form to write (`Write दशन् + शस्.`).

Running or compiling a program prints its coded warnings, such as
`UNREACHABLE_STATEMENT` (§15), on the error stream with file, line and column. A
warning never stops a program or changes its output.

`--render-readable` writes the `.txt` beside each source and warns about any noun
whose gender has no source: no lexicon entry, no Liṅgānuśāsana sūtra (reached
through a stated or derived formation, such as योग from युज् + घञ् by 3.3.18), no
gaṇa whose sūtra states a gender (कोश in अर्धर्चादि, 2.4.31), and no Uṇādi
citation. Such a noun is declined as masculine by default, so its rendering may
be wrong; the warning names the lexicon entry that is missing. An undeclared
ā-final stem is left as written instead. An adjective used as a name (a क्त
participle such as दत्त, or a मतुप् derivative) takes the gender of what it
qualifies, which the program does not state, so it is reported too. Write a compound
name with a hyphen (`भुज-वर्ग`) to take its final member's gender (2.4.26).

**Only the sūtras.** `--sutras-only`, anywhere on the command line, leaves out every vārttika, so only what Pāṇini's own sūtras give is derived: `हिम + यप् + सुँ`, a vārttika on 5.2.120, is then left as written.
Where there is no command line, start Java with `-Dpanini.vartikas=off` or set `PANINI_VARTIKAS=off`.

**Accent of a word.** `--accent घृत` marks the accent of a stem by the Phiṭsūtras and names the rule. A gender (`NAPUMSAKA`), a meaning a rule asks for (`MRGA`, `SVANGA`) and `--veda` may follow.

**Accents of a sentence.** `--accents "देवदत्त + सुँ पच् + लट् + तिप् ।"`, or `--accents file.pvm`, prints each sentence with its accents and under it each word with the rules that give its own: दे॒व॒द॒त्तः प॒च॒ति॒, since a verb after another
word loses its accent (8.1.28). The words stand as before sandhi. After the sentence may follow, by their names, what is meant (the senses of 8.1), the occasion of a prolated vowel (`PRASHNANTA`, a question) and the kind of the compounds
(`TATPURUSA`); a name that is not known is answered with the list of them. A word whose accent cannot be told, such as a compound of a kind not stated, is printed without marks and the reason is given. A name in -दत्त is taken as a wish and accented at its end (6.2.148).

Sūtra-grantha output has its own workflow:

```sh
./cli/build/install/cli/bin/cli --emit-grantha path/to/mukhya.pvm path/to/mukhya.sutra
./cli/build/install/cli/bin/cli --check-grantha path/to/mukhya.sutra
./cli/build/install/cli/bin/cli --grantha path/to/mukhya.sutra
```

`--emit-grantha` compiles every line without running it. A later line's
reference to an earlier result keeps that operation's symbolic type rather than
a placeholder value.

**One sentence at a time.** `cli` with no arguments, or `cli --repl`, reads one entry at a time. A sentence ends with
`।`; a procedure, or a block opened with `अथ`, waits for its `॥` or `इति`. Each entry runs after those accepted before
it, so names and procedures stay. What an entry prints is shown, and if it prints nothing its result follows `=`. An entry
that fails is reported and forgotten. `:show` lists what is kept, `:reset` forgets it, and `:quit` ends; `:dhatu`,
`:num`, `:encode`, `:compile` and `:help` work as before. A program that reads input or writes a file does so again at each entry,
because the earlier entries run again, so keep such programs in a file.

**Formatting.** `cli --format file.pvm|directory` puts spacing in its canonical form (§2.1): one space on each side of
`+`, one between words, one before `।` and `॥`, none at a line's end, and at most one blank line in a row. Comments,
line breaks and indentation stay as written. A file is rewritten only if it reads as the same statements afterwards.
`--check` writes nothing, lists the files it would change, and exits with 1 if there are any, for use in CI.

## 15. IDEA plugin

The plugin provides highlighting, run actions and live diagnostics, including:

- duplicate parameter or result declarations;
- unknown, missing or duplicate named arguments;
- arity and type mismatches;
- incompatible pipeline stages;
- missing result schemas;
- an action that can never run (warning `UNREACHABLE_STATEMENT`): one that follows a
  procedure result, `तिष्ठ` in a loop or a top-level `विरम`, or a condition both of
  whose branches leave. It is not reported where leaving depends on the caller or
  on a loop running;
- the older way to keep a result, `ततः फल + अम् X + ङि स्था + णिच्` (warning `OLDER_KEPT_RESULT`, with the shorter form as
  its fix), and the older `पूर्वस्य परस्य एका कुरु` (warning `OLDER_PURVAPARA_ORDER`);
- a procedure that declares a result but ends in a `यदि` without `अन्यथा` (warning
  `RESULT_MAY_BE_MISSING`);
- an `अन्यथा यदि` that repeats a test already made above it (warning
  `REPEATED_CONDITION`);
- a name read before the sentence that sets it (warning `READ_BEFORE_SET`); until
  then the word stands for itself (1.1.68 स्वं रूपं शब्दस्य);
- a `ततः` action that cannot take a result before it, in any branch (warning
  `PIPELINE_TYPE_MISMATCH`);
- a procedure that returns a literal of another type than it declares (warning
  `RESULT_TYPE_MISMATCH`).

After prefixes and `+` (`अनु + `), completion offers first the roots taught with
exactly those prefixes, each with the form it is written in (`अनु + क्रमुँ + णिच्`).

It also offers quick fixes:

- a finished numeral before `+` becomes its stem (`पञ्च + शस्` → `पञ्चन् + शस्`);
- a `क्रिया + ल्युट् + ङस् फल + अम्` lookup right after `ततः` becomes direct
  assignment (§6.2).

Each message carries its code. The link under it, or the action *Explain …*, opens what the code means and names the section
that explains it. A warning that is meant to stay is settled by a comment above its sentence, `# noinspection CODE`, which the
action *Suppress …* writes. A call of a procedure that is nowhere declared can be given a declaration to fill in.

**Running.** The mark at the top of a program runs it inside the IDE, in a process of its own, or compiled to bytecode.
*Stop* also ends a program that would never end by itself. `Line 12` in an error is a link to that line.

**Testing.** A mark stands beside each `भवेत्` check (§9.5) and shows how it went last time. A file's checks, or those of every
program in a folder, are shown one by one in the test panel, as `cli --test` lists them. A check that the program did not
reach is shown as ignored. After a run the editors show beside each sentence whether the tests ran it, green or red, and the
panel says how many did and which lines were not reached. The marks of a file go when it is edited; *Hide Test Coverage*
takes them all away.

**Debugging.** A breakpoint holds the program before the sentence on its line. From there it can step over a call, into it or
out of it, or run to the caret. The names in reach are shown with their values, lists and kośas opened, for each call that is under
way, and beside the code. Pointing at a name shows its value. Debugging always uses the interpreter.

- **A breakpoint's condition** is written as after `यदि`: `अङ्क + सुँ दशन् + भ्यस् अधिक + सुँ असँ + लट् + तिप्`. One that cannot be
  judged holds the program and says why.
- **Conditions.** At the sentence after a `यदि` or `यावत्` the debugger shows whether the condition held. A `यावत्` line is
  reached again at every turn.
- **Another value.** *Set Value* takes a number, a word or a sentence that works one out. `फल`, a loop's member and a
  procedure's input keep what they were given.
- *Evaluate Expression* takes the same, and a condition. It works on a copy, so the program is not changed.

**Writing.** With *Type Devanāgarī with Roman Letters* (Ctrl+Alt+Shift+R, or Settings → Languages & Frameworks → PaniniVM) `rAma`
becomes `राम` as it is typed, in the Harvard-Kyoto scheme: `su~` gives `सुँ`, `|` gives `।` and `||` gives `॥`. Comments stay as typed. A selection can be converted, or copied
in IAST. Templates such as `if`, `while`, `each`, `proc` and `check` (or `यदि`, `यावत्`, `एकैकम्`, `प्रक्रिया`, `भवेत्`) write a whole sentence;
*New → PaniniVM Program* starts a file. *Reformat Code* writes what `cli --format` writes. *Go to Symbol* finds
a procedure by its name, also in plain Latin letters. An error code in the console, such as `PURPOSE_UNMET`, is a link to its explanation.

**Changing sentences.** With the caret on a word, Alt+Enter offers:

- *Change the form of this word*: every case and number of a noun, or person and lakāra of a verb, with its spoken form.
- *Make this sentence passive* or *active* (Passive sentences, §6.3). Where the passive would not tell an instrument
  from the agent it adds `करण` after the instrument, and the active drops it again. It is refused, with the reason, where a word would
  still become something else to the action.
- *Add what this verb takes*: the kārakas the verb can still have, each put in with its ending. A root without an operation is
  offered an agent, and an object where the Dhātupāṭha marks it सकर्मक. A causative is offered the one made to act, in the accusative or the
  instrumental as 1.4.52 and 1.4.53 say; with हृ and कृ, and दृश् in the ātmanepada, both are offered. A root with an upasarga is offered an object where a sūtra teaches it (1.4.38, 1.4.46–1.4.48:
  ग्राममधिशेते).
- *Say what this is for, and check it…*: puts a checked purpose (§19.19) before a command in लोट्.
- Where a `भवतु` stands between two names that are both set already, a weak warning offers the sentence with `स्थापय`, whose cases say which one changes (§7.0.1).
- *Import this procedure* (§13), where it is declared in another file.

**Refactoring.** *Extract Method* moves whole sentences into a procedure and leaves a call. Without inputs the procedure shares its
caller's values (§11.4). Values the sentences use can be made its inputs, each with its kind (`अङ्क सङ्ख्या, दत्त सूची`), so that it
can be called with others; then a name the sentences set may not be used after them. *Inline*
puts the sentences back in place of a call, or of every call when used on the declaration. An input becomes the name the call gives.
Where the call gives a number or another value, or the sentences change the input, the input is first given its value by a sentence of
its own, and so is an input the call leaves to its default. Where the procedure ends by saying its result (`फल + सुँ राशि + सुँ …`),
each `फल` that reads it after the call becomes `राशि`. It is refused where a name of the procedure would then meet another use of that name
in the program, where a later `फल` may not be this result or nothing reads it, and for a procedure that makes a `कोश` as its last value
or calls itself. Sentences that would mean something else
there, such as `विरम` or a `भवेत्` check, are refused. *Rename* also renames a value, throughout its file.

**Seeing the grammar.** The *PaniniVM* tool window follows the caret:

| Tab | Shows |
|---|---|
| Derivation | The word's derived form, the forms also allowed, and each sūtra that changed it, or every sūtra that applied |
| Kāraka | The sentence as an action with its कर्ता, कर्म and the rest; pointing at one gives its sūtras |
| Forms | A noun in all its cases, or a verb in the chosen lakāra |
| Reading | The whole program as it is spoken |
| Sūtras | A search by number, by word or by meaning |

The number of a sūtra in a comment or in a program's output, `6.1.77` or `६.१.७७`, is a link to it.

### 15.1 Other editors

`cli --lsp` is a language server over standard input and output. An editor that speaks the Language Server Protocol
(VS Code, Neovim, Helix, Emacs, Zed) gets the plugin's checks as diagnostics, each with its code and guide section, and
completion of roots, upasargas and the file's procedures. After typed prefixes the roots taught with them come first,
as in the plugin. Over a noun it shows the text the word is read by, and the accent of
its stem with the rule that gives it: `घृ॒त (फिट् 1.21 घृतादीनां च)`, `गार्ग्य॑ (6.1.197 ञ्नित्यादिर्नित्यम्)`; the plugin's quick documentation shows
the same accent. Point the editor's generic LSP client at the installed launcher with the argument `--lsp` for
`*.pvm` files.

## 16. Common errors

This section lists the errors met most often. Every code, with its meaning and section, is in the
[error reference](../error-codes.md).

| Symptom | Fix |
|---|---|
| `no viable alternative at input '।यदि'` | Remove the danda before a `यदि` that continues the sentence. |
| A danda between pipeline stages | Keep `ततः` stages in one sentence; put the danda after the last. |
| A kriyā body runs as top-level code | End the body's last sentence with `॥`. |
| Wrong number or type of arguments | Compare the call with the `… नाम मान …` declarations; in a named call each locative slot is followed by its value. |
| A structured result is rejected | Declare the schema first (`…स्य क्षेत्राणि सन्ति`) and return exactly its fields. |
| An ambiguous role | More than one complete assignment fits, or the analysis budget ran out. Choose an unambiguous ending or name. |
| `UNUSED_LOCATIVE` | Printing was given a place it cannot use (`दत्ते रिक्ते … मुद्रय`); state a condition with `यदि`. |
| `STATEMENT_ONLY` | A sentence only states something (`अङ्कः षड्भिः समः अस्ति`); test it with `यदि`. |
| `TADA_WITHOUT_YADI` | A `तदा` follows no `यदि`. After a loop it is outside the loop. |
| `SANADI_VIKARANA` | A gaṇa vikaraṇa stands after a sanādi affix (`युज् + णिच् + श्ना`). Such a stem takes only शप्, or यक् in the passive (3.1.32); drop it. |
| `UNCHANGING_LOOP` | A warning: a `यावत् … तावत्` loop whose body names nothing its condition reads and has no bound or exit never stops by itself. Change a word the condition reads, or add a bound or `तिष्ठ`. |
| `FUTURE_STATEMENT` | A sentence in लुट् or लृट् states what will be and runs nothing (§6.3). Command with लोट् or लिङ्, recall with a past lakāra, or try with लृङ् (§19.5). |
| `RESERVED_NUMERAL_NAME` | A cardinal was used as a name; choose another (§7). |
| `धातोः पदविरोधः` | The ending contradicts the root's pada: an ātmanepada root such as `विदँ` (compare) takes `थास्`, not `सिप्`. An upasarga can fix the pada (1.3.17–1.3.85): `वि + रमुँ` takes `सिप्` by 1.3.83 (व्याङ्परिभ्यो रमः), and `नि + विशँ` takes ātmanepada by 1.3.17 (नेर्विशः). Where the sūtra turns on the verb having an object, the clause decides: `उप + रमुँ` with an object takes parasmaipada (1.3.84 उपाच्च) and either pada without one (1.3.85); `सम् + गमॢँ` is ātmanepada without an object (1.3.29); `आङ् + यमँ`, `उद्`/`वि + तपँ` and `उप + ष्ठा` are ātmanepada without one (1.3.25–1.3.28) and take either with one, since a limb as object or praise by mantra is a meaning. Where the sūtra depends on meaning alone (1.3.20 आङो दोऽनास्यविहरणे, 1.3.24), both padas are accepted. |
| `… needs approval for …` in a compiled program | The action's effects are not granted. A host that approves them widens `PaniniRuntime.grantedEffects`, as the interpreter's scope does. |
| `PROGRAM_NOT_FOUND`, `PROGRAM_UNREADABLE`, `PROJECT_TOO_LARGE` | The `.pvm` file or its folder cannot be read. An error in another file of the folder starts with that file's name. |
| `SHOULD_HOLD` | A `भवेत्` statement does not hold (§9.5). |
| `PRECONDITION`, `POSTCONDITION` | A procedure's first or last `भवेत्` does not hold: the call did not give what it needs, or the result is not what was promised (§19.2). |
| `DEFERRED_WITHOUT_PLACE`, `UNREAD_DEFERRED` | A kṛtya sentence names no locative place, or (a warning) nothing later reads its place, so it never runs (§19.3). |
| `PARTICLE_WITHOUT_OPERATION` | `इव` reads as no operation (§19.4). |
| `TRIAL_OUTPUT` | A लृङ् trial prints; print its फल afterwards (§19.5). |
| `UNSETTLED` | A यङ् call still changed its result after 1000 applications (§19.6). |
| `UNIT_MISMATCH` | Quantities of two measures are joined or taken apart (§19.11). |
| `UNIT_CONVERSION` | A quantity is led into a measure no declared ratio reaches, or the name has no measure (§19.11). |
| `COMPARATIVE_OF_TWO` | `तरप्` or `ईयसुन्` is said of more than two; use `तमप्` (§19.12). |
| `PROHIBITED` | A sentence made true what `मा` forbids (§19.14). |
| `IMPORT_NOT_FOUND` | An import names a file the project does not have, or a procedure that file does not declare; a program run on its own has nothing to import from (§13). |
| `… इत्यस्य एतादृशः प्रयोगः न उपदिष्टः` | The root has no operation with these prefixes or sanādi affixes; the message lists the forms it has (`अनु + क्रमुँ + णिच्`, …). |
| Output appears after an input prompt | Use the installed launcher; Gradle buffers stdin. |

### 16.1 Compatibility forms

These older forms still run, each with a warning; new source should use the right-hand column. Where the newer form differs in one
ending, the editor offers it as the fix.

| Goal | Older form | Preferred form | Warning |
|---|---|---|---|
| Order reusable actions | `पूर्वस्य परस्य एका कुरु` | Instrumental action nouns with `ततः` (§6.2) | `OLDER_PURVAPARA_ORDER` |
| Keep a result | `… ततः फल + अम् X + ङि स्था + णिच् …` | Prior action, then `X + ङि स्था + णिच् …` (§6.3) | `OLDER_KEPT_RESULT` |
| Slice | `भज्` with instrumental start and dative end | Genitive whole, ablative start, `पर्यन्तम्` end (§7.9) | `OLDER_SLICE` |
| Last member | Accusative collection frame | Genitive whole with `अन्तिमम्` (§7.11) | `OLDER_LAST_MEMBER` |
| Start a fold | First value in the dative | `शून्य + ङसिँ आङ् + रभँ + ल्यप् सूची + अम् योग + टा …` (§7.6) | `OLDER_FOLD_START` |
| Name an argument | Ṣaṣṭhī label | Locative slot with accusative value (§11.3) | `OLDER_ARGUMENT_LABEL` |

### 16.2 Retired forms

These forms are no longer accepted. The first two are coded errors whose fix the editor offers; the others fail as the sentence they
now read as (an unknown verb, an equality, a sentence without a verb).

| Goal | Retired form | Write instead | Error |
|---|---|---|---|
| Exit the nearest loop | `वि + स्था + लोट् + सिप्` | `स्था + लोट् + सिप्` (§17) | `RETIRED_LOOP_EXIT` |
| Member with position | `सूची + ङस् सदस्य + अम् क्रम + अम् प्रति` | `सूची + ङस् एकैक + अम् सदस्य + अम् तद् + ङस् क्रम + अम् च ग्रह् + क्त्वा` (§17) | `RETIRED_INDEXED_PRATI` |
| Membership | Accusative collection, instrumental member | Locative collection, nominative member (§7.1) | — |
| Join collections | `सृज्` with a dative second collection | `सम् + युज्` with coordinated accusatives (§7.7) | — |
| Declare a procedure | Bare `… + ल्युट् + सुँ ।` | `नाम प्रक्रिया … अस्ति` (§11.1) | — |
