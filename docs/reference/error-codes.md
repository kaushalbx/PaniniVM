# PVM error codes

Every coded error and warning a PVM program can meet, what it means, and the section of the
[language reference](language/README.md) that explains the form involved (§7 is on the page for §7; see its
index). A message gives the code, a Sanskrit message and an English gloss; the CLI adds a line naming the code and
its section, and `cli --explain CODE` prints the code's row from this file. `DocumentationTest` checks that every code
in the sources is listed here.

Codes marked *warning* never stop a program. Codes marked *guard* protect an
internal invariant: well-formed source cannot reach them, and meeting one is a
bug to report.

## Source and sentence form

| Code | Meaning | Guide |
|---|---|---|
| `SYNTAX_ERROR` | The text is not segmented PVM: a word, ending or connective is where the grammar does not allow it. | §2 |
| `INVALID_SOURCE` | The editor's validator could not read the source; the message carries the parser's own error. | §2 |
| `VERBLESS_SENTENCE` | A sentence has no verb. Every sentence writes one; a nominal statement writes its copula `असँ + लट् + तिप्`. | §2, §9 |
| `GRAMMAR_CONSTRAINT` | A construction's own requirement (a case, number or referent) is not met; the message names it. | — |
| `STATEMENT_ONLY` | A sentence only states something; test it with `यदि`. | §9 |
| `FUTURE_STATEMENT` | A sentence in लुट्, लृट् or लृङ् states what will be and runs nothing. | §6.3 |
| `SANADI_VIKARANA` | A gaṇa vikaraṇa stands after a sanādi affix. | §16 |
| `UNUSED_LOCATIVE` | Printing was given a place it cannot use. | §16 |
| `TADA_WITHOUT_YADI` | A `तदा` follows no `यदि`. | §9.2 |
| `REPEATED_CONDITION` | *Warning.* An `अन्यथा यदि` repeats a test already made above it. | §15 |
| `UNREACHABLE_STATEMENT` | *Warning.* A sentence can never run. | §15 |
| `PARTICLE_WITHOUT_OPERATION` | `इव` reads as no operation. | §19.4 |
| `RETIRED_INDEXED_PRATI`, `RETIRED_LOOP_EXIT`, other `RETIRED_…` | A form no longer accepted; the correction writes its replacement. | §16.2 |
| `UNKNOWN_SUP_ENDING`, `AMBIGUOUS_SUP_SLOT` | *Guard.* The parser admits only known sup endings, each with one case per slot. | — |

## Numerals and names

| Code | Meaning | Guide |
|---|---|---|
| `NUMERAL_NUMBER_AGREEMENT` | A cardinal's ending is not in its own number (`दशन् + अम्`); the message gives the right ending. | §4.1 |
| `SEGMENTED_NUMERAL` | A finished numeral stands before `+` (`पञ्च + शस्`); write its upadeśa (`पञ्चन् + शस्`). | §4.1, §15 |
| `RESERVED_NUMERAL_NAME` | A cardinal was used as a name. | §7 |
| `RESERVED_PRATYAHARA_NAME` | A pratyāhāra was used as a name. | §7.12.2 |
| `READ_BEFORE_SET` | *Warning.* A name is read before the sentence that sets it; until then the word stands for itself (1.1.68). | §15 |
| `LINGA_DEFAULT` | *Warning* of `--render-readable`: a noun's gender has no source, so it is declined as masculine. | §14 |

## Kāraka analysis and operations

| Code | Meaning | Guide |
|---|---|---|
| `NO_MATCHING_OPERATION` | No operation of the root accepts these roles and values; the message lists what each candidate needed. | §3.2, §7.7 |
| `UNKNOWN_OPERATION` | The root has no operation that can run. | §5 |
| `DHATU_NOT_EXECUTABLE` | The root is in the Dhātupāṭha but has no operation bound to it. | §5 |
| `ROLE_ASSIGNMENT_LIMIT` | More than one complete role assignment fits, or the analysis budget ran out; choose an unambiguous ending or name. | §16 |
| `ROLE_LEFT_OPEN` | *Warning.* An instrumental in a passive sentence may be the doer or the means (नौभिः वस्त्राणि आनीयन्ताम्, 2.3.18). Say which with `करण` or `कर्तृ` after it, in the same case and number. | §6 |
| `AMBIGUOUS_ATTACHMENT` | An avyaya that governs one word in its case finds several in that case, or an accusative may go with either of two actions; the message gives each reading and a way to write it. | §3 |
| `RELATIVE_STATEMENT` | A यः … सः sentence states something in general and gives no command; to choose members of a list, name the list (सूच्याम् ये … तान् …). So does a reason with यतः. | §3 |
| `AMBIGUOUS_COMPARISON_STANDARD` | A comparison has more than one standard (ablative or instrumental). | §9 |
| `AMBIGUOUS_COPULAR_PREDICATE` | A copular sentence has more than one possible predicate. | §9 |
| `DERIVED_COMPARISON_PREDICATE` | A comparison word is further derived, so it is not the plain सम, न्यून or अधिक. | §9 |
| `MISSING_NIRDHARANA_GROUP` | A superlative names no group to choose from (2.3.41). | §9 |
| `NUMERAL_TOO_LARGE` | A numeral written as one word has more than a thousand digits. | §7.16 |
| `DIVISION_STATED_TWICE` | A sentence says twice how a list is divided (`धा` or `शस्`). | §7.18 |
| `COMPARATIVE_OF_TWO` | `तरप्` or `ईयसुन्` is said of more than two. | §19.12 |
| `COPULAR_SUBJECT_NUMBER_AGREEMENT` | A copular subject and its verb differ in number. | §9 |
| `COPULAR_PREDICATE_NUMBER_AGREEMENT` | A copular predicate and its verb differ in number. | §9 |
| `COPULAR_PREDICATE_GENDER_AGREEMENT` | A copular predicate and subject have incompatible genders. | §9 |
| `GENDER_MISMATCH` | A word's gender contradicts the word it agrees with. | §17 |
| `UNKNOWN_RANGE_BOUNDARY` | A range boundary is not a known number. | §8.1 |
| `INVALID_CONSTRUCTION` | A construction the grammar admits has no executable reading here; the message says which. | — |

## Prior actions, pipelines and results

| Code | Meaning | Guide |
|---|---|---|
| `PRIOR_ACTION_AGENT_IDENTITY` | A क्त्वा or ल्यप् action and the main action have different agents. | §6.3 |
| `PRIOR_ACTION_LYAP_REQUIRES_PREFIX` | ल्यप् is used without an upasarga. | §6.3 |
| `PRIOR_ACTION_ORDER` | A prior action stands after the main action. | §6.3 |
| `PRIOR_ACTION_PASSIVE_PREPOSED_INSTRUMENTAL` | An instrumental before a prior action has no established agent reading. | §6.3 |
| `AMBIGUOUS_PIPELINE_STAGE` | A `ततः` stage could take the previous result in more than one role. | §6.2 |
| `PIPELINE_TYPE_MISMATCH`, `PIPELINE_ARGUMENT_TYPE_MISMATCH` | *Warning.* A `ततः` stage cannot take the result before it, in any branch. | §6.2, §15 |
| `INVALID_PIPELINE_TYPE_EVIDENCE` | *Guard.* A stage's type evidence is inconsistent. | — |
| `RESULT_ORDERING_AGREEMENT` | An ordering word and `फल` differ in case or number. | §6.4 |
| `RESULT_TYPE_MISMATCH` | *Warning.* A procedure returns a literal of another type than it declares. | §15 |
| `OLDER_KEPT_RESULT` | *Warning.* `ततः फल + अम् X + ङि स्था + णिच्` keeps a result the older way; the editor offers `ततः X + ङि स्था + णिच्`. | §16.1 |
| `AFFIX_NOT_TAUGHT` | *Warning.* No sūtra gives this affix to this stem or root (`राम + यञ्`), so the word cannot be formed; it is shown as written. | §4.4 |
| `OLDER_FOLD_START` | *Warning.* A fold's first value in the dative; the fix says it with the ablative and `आङ् + रभँ + ल्यप्`. | §16.1 |
| `OLDER_LAST_MEMBER` | *Warning.* The last member read from an accusative collection; the fix writes it in the genitive. | §16.1 |
| `OLDER_SLICE` | *Warning.* A slice with `भज्`, an instrumental start and a dative end. | §16.1 |
| `OLDER_ARGUMENT_LABEL` | *Warning.* A procedure argument labelled in the genitive; the fix writes the slot in the locative. | §16.1 |
| `OLDER_PURVAPARA_ORDER` | *Warning.* `पूर्व + ङस् पर + ङस् एका + सुँ कृ` orders actions the older way; write instrumental action nouns with `ततः`. | §16.1 |
| `WHILE_OUTSIDE_LOOP` | A present participle in the locative absolute (`अङ्के वर्धमाने`) outside a loop; it marks a loop step (§19.1.1). | §19.1.1 |
| `INTENT_COMMAND` | सन् in a command (लोट्, लिङ्): a wish cannot be commanded; write the action without सन्. | §19.7.1 |
| `INTENT_NOT_DONE` | *Warning.* A wish stated with सन् in लट् that no later sentence carries out. | §19.7.1 |
| `NOT_A_NUMBER` | A word read as a number with `सङ्ख्या + क्यङ्` is no number word. | §4.2 |
| `WHOLE_KIND` | साति after a stem other than `सङ्ख्या` or `शब्द`. | §4.2.1 |
| `NOT_AN_ENTRY` | A line read into a kośa with `कोश + क्यङ्` is not `key: value`, or its key stands twice. | §4.2 |
| `NOT_A_WORD` | A case form, syllable or mātrā is asked of a value that is no single word. | §4.3 |
| `REVERSED_RANGE` | A range starts above its end; write the smaller bound first. | §8.1 |
| `WHENEVER_PLACE` | `यदा यदा … तदा तदा` stands inside a procedure, branch or loop. | §9.2.1 |
| `RESULT_MAY_BE_MISSING` | *Warning.* A procedure that declares a result ends in a `यदि` without `अन्यथा`. | §15 |

## Lists, kośas and collections

| Code | Meaning | Guide |
|---|---|---|
| `NOT_A_COLLECTION` | A list, group or kośa is needed and the value is none. | §7 |
| `EMPTY_LIST` | Taking a member of an empty list, or reducing one from `प्रथमम्`. | §7.15, §17.1 |
| `MEMBER_TYPE`, `MEMBER_TYPE_MISMATCH` | A member the list's type does not allow. | §6.1, §7.15 |
| `MIXED_MEMBERS` | Sorting members of different kinds. | §7.15 |
| `POSITION_OUT_OF_RANGE` | A position is not in the list. | §7.10 |
| `MEMBER_NOT_CHOSEN` | A key asked, in the singular, of a list of several kośas or records. | §7.10.3 |
| `ITEM_NOT_FOUND`, `KEY_NOT_FOUND` | The place of an item the list does not hold, or a kośa without that key. | §7.12, §7.15 |
| `WHOLE_SIZE` | A list declared with `तयप्` has another number of members. | §7.19 |
| `SELECTION_COUNT` | A singular or dual `यद्` found a different number of members. | §7.6.1 |
| `UNEQUAL_CORRESPONDENCE` | Lists visited together have different lengths. | §17 |
| `PLACEMENT_ORDER` | One verb places several objects, and an earlier pair has just changed a later object. | §7.16 |
| `LIST_DECLARATION_…` | A list declaration is malformed: members must be nominative before `इति` (`MEMBER_CASE`), joined only by `च` (`MEMBER_COORDINATION`, `UNSUPPORTED_MEMBER`); `नाम` needs one name (`MISSING_NAME`, `NAME_AGREEMENT`, `DUPLICATE_NAME`); one type word (`AMBIGUOUS_MEMBER_TYPE`, `DERIVED_MEMBER_TYPE`); an empty list needs its type (`EMPTY_MEMBER_TYPE`); the verb is `अस्ति` (`COPULA_AGREEMENT`); `सूची` is not derived (`DERIVED_HEAD`). | §6.1 |
| `COLLECTION_SOURCE_CASE` | The collection of an iteration is not genitive. | §17 |
| `CURRENT_MEMBER_CASE`, `DISTRIBUTIVE_AGREEMENT` | The member of an iteration has the wrong case, or its pronoun does not agree. | §17 |
| `COLLECTION_MEMBER_SELECTOR_CARDINALITY` | Taking out a member names no single member. | §7.11 |
| `COLLECTION_FINAL_SELECTOR_AGREEMENT`, `COLLECTION_FINAL_SELECTOR_CARDINALITY`, `COLLECTION_DERIVED_FINAL_SELECTOR` | Taking the last member needs one plain singular accusative `अन्तिम`. | §7.11 |
| `COLLECTION_ORDINAL_SELECTOR_AGREEMENT`, `COLLECTION_DERIVED_ORDINAL_SELECTOR` | Taking a member by position needs one plain singular accusative ordinal. | §7.11 |
| `COLLECTION_EXCHANGED_MEMBERS_AGREEMENT` | Exchanging members needs `सदस्य + औट्`. | §7.10.1 |
| `ORDINAL_OBJECT_…` | Retrieval by an ordinal needs one whole, one ordinal agreeing in gender, case and number with one plain accusative object, and one verb. | §7.10 |
| `RELATIVE_INSTRUMENTAL`, `RELATIVE_COMPOUND`, `RELATIVE_ANCHOR`, `RELATIVE_DIRECTION` | A `यद्` clause is malformed: its collection, pronoun or test is not where the construction puts it. | §7.6.1 |

## Procedures, records and domains

| Code | Meaning | Guide |
|---|---|---|
| `AMBIGUOUS_PROCEDURE`, `AMBIGUOUS_PROCEDURE_OVERLOAD` | Several procedures fit a call; in a project, an import chooses (§13). | §11.5, §13 |
| `PROCEDURE_ARITY_MISMATCH` | A call gives a different number of inputs than the procedure takes. | §11.2 |
| `UNKNOWN_SCHEMA` | An input is declared with a schema that no sentence gives fields to. | §11.2.2 |
| `PROCEDURE_ARGUMENT_TYPE_MISMATCH`, `PROCEDURE_PARTICIPANT_TYPE_MISMATCH` | An input is not of its declared type. | §11.2.1 |
| `INVALID_PROCEDURE_NUMBER`, `INVALID_PARAMETER_NUMBER` | A procedure name or parameter slot is not singular. | §11.3 |
| `INVALID_PROCEDURE_SIGNATURE`, `INVALID_ARGUMENT_MORPHOLOGY`, `UNSUPPORTED_ARGUMENT_MORPHOLOGY` | A parameter or argument has an ending a procedure cannot take. | §11.2 |
| `MISSING_NAMED_ARGUMENT`, `MISSING_NAMED_ARGUMENT_VALUE`, `UNKNOWN_NAMED_ARGUMENT`, `DUPLICATE_NAMED_ARGUMENT` | A named call leaves out a slot, gives a slot no value, names an unknown slot, or names one twice. | §11.3 |
| `MIXED_ARGUMENT_BINDING` | A call mixes named and positional inputs. | §11.3 |
| `MIXED_PARAMETER_DECLARATION` | A procedure mixes declared parameters with typed participant phrases. | §11.2.2 |
| `DUPLICATE_PARAMETER`, `DEFAULT_WITHOUT_PARAMETER` | A parameter is declared twice, or a default names no single parameter. | §11.2.2 |
| `DECLARED_RESULT_CASE`, `DECLARED_RESULT_VERB`, `DUPLICATE_RESULT` | A procedure's declared result is not one accusative singular with its verb. | §11.2.2 |
| `PROCEDURE_RESULT_AGREEMENT`, `PROCEDURE_RESULT_CARDINALITY` | A result statement needs one result word, one value and a third-person singular copula. | §11.1.1 |
| `PRAKRIYA_HEADER_CARDINALITY`, `PRAKRIYA_OPERATION_AGREEMENT`, `PRAKRIYA_DOMAIN_AGREEMENT`, `PRAKRIYA_RESULT_AGREEMENT`, `PRAKRIYA_DECLARATION_PREDICATE`, `PRAKRIYA_QUALIFIER_AGREEMENT`, `PRAKRIYA_UNSUPPORTED_QUALIFIER`, `PRAKRIYA_MISSING_MARKER` | A procedure header (`… नाम प्रक्रिया … अस्ति`) is malformed: its words do not agree, or a part is missing. | §11.1 |
| `CONFLICTING_PROHIBITIONS`, `UNSUPPORTED_PROCEDURE_PROHIBITION`, `PROCEDURE_PROHIBITION_TRIGGERED` | A procedure's type guards (`… न भवेत्`) conflict, are of an unsupported kind, or were broken by a call. | §11.2.1 |
| `SCRIPT_STOP_IN_PROCEDURE` | `विरम` stands in a procedure; return a result instead. | §11.1.1 |
| `PRECONDITION`, `POSTCONDITION` | A procedure's first or last `भवेत्` does not hold. | §19.2 |
| `ATTRIBUTE_ACCESS_FRAME`, `ATTRIBUTE_ACCESS_MORPHOLOGY`, `ATTRIBUTE_REFERENCE_FRAME`, `ATTRIBUTE_REFERENCE_DISCONNECTED` | Reading a record field needs one genitive chain, one accusative field and `गृहाण`, with nothing between. | §12.1 |
| `FIELD_ASSERTION_FRAME`, `FIELD_ASSERTION_COPULA_MORPHOLOGY` | A field assertion needs the plain copula `अस्ति` and nothing else. | §12.1 |
| `RESULT_SCHEMA_FRAME`, `RESULT_SCHEMA_COPULA_MORPHOLOGY`, `RESULT_SCHEMA_DERIVED_ROLE`, `RESULT_SCHEMA_DUPLICATE_FIELDS`, `RESULT_SCHEMA_FIELD_CARDINALITY`, `CONFLICTING_SCHEMA` | A record schema (`…स्य क्षेत्राणि सन्ति`) needs two or more distinct fields, the copula `सन्ति`, and one definition. | §12.2 |
| `CYCLIC_DOMAIN`, `CONFLICTING_PARENT_DOMAIN` | Domains inherit in a circle, or one domain has two parents. | §11.5 |
| `INVALID_BINDING` | A pronoun or local name refers to nothing it can bind. | §17.2 |

## Running

| Code | Meaning | Guide |
|---|---|---|
| `SHOULD_HOLD` | A `भवेत्` test does not hold. | §9.5 |
| `DOES_NOT_SUCCEED` | The program states its own failure (`… न सिध्यति`), with its cause. | §19.8 |
| `PROHIBITED` | A sentence made true what `मा` forbids. | §19.14 |
| `NO_FORMER_VALUE` | `चरट्` or `कुतः` of a name that has not changed, or that nothing has set. | §19.16 |
| `PURPOSE_UNMET` | The action is done, and what its `तुमुँन्` clause aimed at (a comparison, a state, a size or a member) has not come about. | §19.19 |
| `ALREADY_SO` | च्वि of something that is so already. | §19.18 |
| `TRIAL_OUTPUT` | A लृङ् trial prints. | §19.5 |
| `UNSETTLED` | A `यङ्` call still changed after 1000 applications. | §19.6 |
| `REPEATED_PUNAH_MARKER`, `REPETITION_MARKER_CONFLICT` | `पुनः` is written twice on one action, or with a count; use `कृत्वसुच्` for a count. | §10.1 |
| `UNCHANGING_LOOP` | *Warning.* A loop's body changes nothing its condition reads. | §10.2 |
| `DEFERRED_WITHOUT_PLACE`, `UNREAD_DEFERRED` | A kṛtya sentence about work a program does names no place, or (*warning*) nothing reads it. | §19.3 |
| `UNIT_MISMATCH`, `UNIT_CONVERSION` | Quantities of two measures are joined, or no ratio reaches a measure. | §19.11 |
| `INVALID_INPUT`, `INPUT_ENDED`, `INPUT_CANCELLED` | Typed input is not of the asked kind, or input ended or was cancelled. | §8 |
| `DOCUMENT_NAME`, `DOCUMENT_NOT_FOUND`, `DOCUMENT_UNREADABLE`, `DOCUMENT_UNWRITABLE` | A document's name is not one word, or the file cannot be found, read or written. | §8.2 |

## Projects

| Code | Meaning | Guide |
|---|---|---|
| `PROGRAM_NOT_FOUND`, `PROGRAM_UNREADABLE` | The `.pvm` file cannot be found or read. | §14 |
| `PROJECT_TOO_LARGE` | The program's folder has too many entries to be a project; the program runs on its own. | §13 |
| `IMPORT_NOT_FOUND` | An import names a file, procedure or value that neither the project nor the standard library has, or a value its file sets more than once. | §13 |
