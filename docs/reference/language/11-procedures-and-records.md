<!-- Part of the PVM language reference; sections keep the numbers they have everywhere (§11–12). -->
# Procedures and structured values

[Language reference](README.md) · [Error codes](../error-codes.md)

## 11. Reusable kriyās

### 11.1 Definition and call

A `नाम प्रक्रिया … अस्ति` header opens a procedure; `॥` ends its body. Call it in
the instrumental with `कृ`:

```pvm
प्रयत्न + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
निवेश + अम् सङ्ख्या + टा ग्रहँ + श्ना + लोट् + सिप् ।
फल + अम् मुद्र् + णिच् + लोट् + सिप् ॥

प्रयत्न + टा डुकृञ् + उ + लोट् + सिप् ।
```

- **The name.** It is nominative singular (neuter `गण + सुँ`, not `गण + अम्`).
  `नाम` is the only way to declare a procedure; `इति` is rejected in a header.
- **Action-noun names.** These keep `ल्युट्` in both the header and the call:
  `गण + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप्` and
  `गण + ल्युट् + टा डुकृञ् + उ + लोट् + सिप्`. Ordinary nouns take no `ल्युट्`.
- **One procedure per call.** A call names one procedure (`टा`), with an optional
  genitive singular domain. Dual and plural procedure references are rejected.
- **Line breaks.** Statements may span lines, because sentences end at their
  delimiters.

**Declared result.** The header may state what the procedure produces:

```pvm
परीक्षण + सुँ नाम प्रक्रिया + सुँ सङ्ख्या + अम् जन् + णिच् + लट् + तिप् ।
एक + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ॥
```

("The procedure परीक्षण produces a number.")

- **The verb.** It is causative Divādi `जनीँ` (`जनयति`); `जन्` and `जनीँ` are both
  accepted. An explicit vikaraṇa must be `शप्`, not the base root's `श्यन्`
  ([3.1.68](https://ashtadhyayi.github.io/suutra/3.1/3.1.68/)).
- **The result type.** It is `सङ्ख्या`, `शब्द`, `सूची` or a declared schema. A
  result of another type fails the call.
- **A contract only.** The header neither runs nor returns anything. See
  [typed_procedure_header.pvm](../../../examples/control_flow/typed_procedure_header.pvm).

#### 11.1.1 Returning early

`फल + सुँ … असँ + लट् + तिप्` ("the result is …") ends the current call with that
value:

```pvm
गणन + सुँ नाम प्रक्रिया + सुँ सङ्ख्या + अम् जन् + णिच् + लट् + तिप् ।
फल + सुँ प्रथम + टाप् + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ॥
द्वि + औट् गणन + टा डुकृञ् + उ + लोट् + सिप् ।
फल + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

```text
द्वि
```

- **Scope.** A return leaves branches and loops, skips the rest of the body, and
  still meets the declared result type.
- **Not a return.** The future tense and an assignment to a name `परिणाम` are not
  returns, and outside a procedure the sentence is only a statement.
- **No output.** Returning prints nothing.
- **Shadowing.** A local parameter named फल hides the result role; a caller's
  parameter does not.
- **Without a return,** the body's last value is the result. See
  [procedure_return.pvm](../../../examples/control_flow/procedure_return.pvm).

### 11.2 Parameters

Parameters are slots owned by the call. Assigning to one does not touch a
caller's value of the same name, and named and positional references share the
slot. A call needs exactly the declared or inferred number of arguments, and a
list is one argument. Member selectors, history selectors, the locative position
of an indexed update, and procedure names create no slots.

#### 11.2.1 Typed participant phrases

Ordinals agreeing with type nouns infer the inputs:

```pvm
परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
प्रथम + टाप् + अम् सङ्ख्या + अम् मुद्र् + णिच् + लोट् + सिप् ।
फल + सुँ प्रथम + सुँ शब्द + सुँ असँ + लट् + तिप् ॥
राम + अम् द्वि + औट् च परीक्षण + टा डुकृञ् + उ + लोट् + सिप् ।
फल + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

```text
द्वि
राम
```

- **Counting.** Ordinals count within each type, so a word and a number may come
  in either order, while two numbers keep their order. Referring to the second
  number reserves two numeric slots.
- **Binding.** It follows the actual value types: numeric-looking text is text,
  and a list is one input.
- **Agreement.** Case, singular number and known gender must agree. Competing
  heads are rejected, not resolved by proximity.
- **Phrase boundaries.** Repeated `च` marks them, each phrase giving one operand:

```pvm
योग + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
प्रथम + टाप् + अम् सङ्ख्या + अम् च द्वितीय + टाप् + अम् सङ्ख्या + अम् च युज् + णिच् + लोट् + सिप् ॥
द्वि + औट् त्रि + शस् च योग + टा डुकृञ् + उ + लोट् + सिप् ।
फल + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

```text
पञ्च
```

- **Ordinal forms.** Productive ordinals keep their written derivation
  (`द्वि + तीय + टाप्`, `प्रथ् + अमच् + टाप्`); `टाप्` adds feminine morphology, not
  an input. A combination the derivation engine does not license is rejected.
- **No mixing.** Do not combine inferred and declared parameters in one procedure.

See `examples/control_flow/coordinated_typed_inputs.pvm` and
[typed_ordinal_participants.pvm](../../../examples/control_flow/typed_ordinal_participants.pvm).

#### 11.2.2 Declared parameters

Declarations open the body and are not executed:

```pvm
योजन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
वाम + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
दक्षिण + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
परिणाम + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
वाम + अम् दक्षिण + अम् च युज् + णिच् + लोट् + सिप् ॥
```

- **Types.** They are `सङ्ख्या`, `शब्द`, `सूची`, `पूरण` (an ordinal), `सीमा`
  (a range) and `कोश` (any kośa or record), or a schema's name (§12.2). An input
  with a schema takes only a record of that name with exactly its fields; a schema
  that is not declared is `UNKNOWN_SCHEMA`. A `पूरण` parameter takes `द्वितीयम्`
  but not `द्वे`.
  Every argument is checked before the body runs, by its value and not its
  spelling; a scalar never becomes a list.
- **Several results by name.** `परिणाम + सुँ कोश + सुँ असँ + लट् + तिप्` declares a kośa as the result, with no schema. The body
  ends by placing each result under its name, and the caller reads them from `फल`:

  ```pvm
  गणन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
  घटक + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
  परिणाम + सुँ कोश + सुँ असँ + लट् + तिप् ।
  कोश + ङस् लाभ + ङि घटक + अम् व्यय + ङि एक + अम् च स्था + णिच् + लोट् + सिप् ॥
  सप्तन् + शस् गणन + टा डुकृञ् + उ + लोट् + सिप् ततः फल + ङस् लाभ + अम् मुद्र् + णिच् + लोट् + सिप् ।
  ```

- **Uniqueness.** Parameter names must be unique, and there is at most one result.
- **Underived nouns.** `मान`, `परिणाम` and the type nouns mean this only when
  underived and singular, so `सङ्ख्या + त्व` declares nothing.
- **List parameters.** One can be the genitive whole of a member sum
  (`मान + ङस् सङ्ख्या + शस् युज् + णिच् + लोट् + सिप्`). `समवाय` is an ordinary
  name, not "all arguments".

**Defaults.** An input may say what it is when a call leaves it unsaid (2.3.37, the locative absolute):

```pvm
मूल्य + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
मूल्य + ङि अनुक्त + ङि मूल्य + सुँ दशन् + जस् असँ + लट् + तिप् ।
```

(`मूल्ये अनुक्ते मूल्यं दश अस्ति`.) A positional call may leave out inputs at the end of the list, a named call any.

**A procedure as an input.** A word denotes itself (1.1.68), so a `शब्द` input may hold a procedure's name, and `कृ` with
that input in the instrumental does it:

```pvm
प्रयोग + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
विधि + सुँ नाम मान + सुँ शब्द + सुँ असँ + लट् + तिप् ।
पञ्चन् + शस् विधि + टा डुकृञ् + उ + लोट् + सिप् ॥

विधि + ङि गणन + अम् प्रयोग + टा डुकृञ् + उ + लोट् + सिप् ।
```

A collection action takes it too: `सूची + अम् विधि + टा अनु + क्रमुँ + णिच् + …` orders by the procedure `विधि` names (§7.6).

### 11.3 Positional and named calls

Positional arguments bind in declaration order:

```pvm
द्वि + औट् त्रि + शस् च योजन + टा डुकृञ् + उ + लोट् + सिप् ।
```

`प्रथम`, `द्वितीय` and so on also select positions, unless a parameter with that
name is declared.

**Genitive objects.** The procedure may also be the thing done, with what it is
done to in the genitive (2.3.65 कर्तृकर्मणोः कृति):

```pvm
द्वि + ओस् त्रि + आम् च योजन + अम् डुकृञ् + उ + लोट् + सिप् ।
```

(`द्वयोः त्रयाणां च योजनं कुरु`.) These bind in declaration order, like positional
arguments. A genitive that names a declared domain (§11.5) is the domain, wherever
it stands, and not an object.

Named arguments put the slot in the locative, followed by its accusative value
("three in the right-hand slot"):

```pvm
दक्षिण + ङि त्रि + शस्
वाम + ङि द्वि + औट्
योजन + टा डुकृञ् + उ + लोट् + सिप् ।
```

Pairs may come in any order. A call is wholly positional or wholly named. With a
single slot and value, their order is free. Unknown, duplicate, missing, mixed
and mistyped arguments get source-located diagnostics with the same code in the
validator, interpreter and compiler.

### 11.4 Scope and nested calls

- **No parameters.** The procedure is a named part of its caller: what it sets
  belongs to the caller, so one called at top level can create program names.
- **With parameters.** A call gets its own environment. It sees everything its
  caller sees.
  - **Program state.** A value set at top level before the call changes for the
    caller too when the call assigns it, so procedures can act on shared state
    (`two_counter_machine.pvm`).
  - **Values first set inside the call** belong to it. They vanish on return, and
    nested or recursive calls cannot overwrite them. Pass them back as the result
    (`फल`).
- **Depth.** The language sets no bound, but the host stack does: an interpreted recursion may go about a thousand calls
  deep. One that never ends fails with `ACTION_FAILED` ("Procedure calls exhausted the host stack") in both backends, and
  `अन्यथा` can catch it. An embedder may set a lower cap with `ExecutionLimits(maxCallDepth = n)`.

Recursion therefore keeps working values per level. Output and other effects are
not undone, and the interpreter and compiler apply the same rule.

`अन्तरङ्गा` makes a definition file-private:

```pvm
गण + ल्युट् + सुँ नाम अन्तरङ्ग + टाप् + सुँ प्रक्रिया + सुँ असँ + लट् + तिप् ।
प्रथम + अम् द्वि + औट् च गुण + णिच् + लोट् + सिप् ॥
```

### 11.5 Domains and overloads

An अधिकार governs the following definitions, or a definition names its domain:

```pvm
गणित + सुँ इति अधिकार + सुँ ।

गणित + ङस् योजन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
...
```

Typed overloads are chosen by अन्तरतम compatibility, with `अपवाद`, `अन्तरङ्ग` and
`नित्य` affecting precedence. A `क्त`-derived name implies no memoization; every
call runs its body.

## 12. Structured values

### 12.1 मतुप् records

Each field is a copular assertion: the possessor in ṣaṣṭhī, the field and its
value in the nominative. Assertions about one possessor form one record:

```pvm
गुण + मतुप् + ङस् मूल्य + सुँ दशन् + जस् असँ + लट् + तिप् ।
गुण + मतुप् + ङस् परिमाण + सुँ पञ्चन् + जस् असँ + लट् + तिप् ।
```

(`गुणवतः मूल्यं दश अस्ति। गुणवतः परिमाणं पञ्च अस्ति।`) Read a field as the
accusative object of `ग्रह्`; genitives may nest:

```pvm
गुण + मतुप् + ङस् मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।
```

The possessor (`गुण + मतुप्`) also names the record as a value, a kośa of its
fields (§7.10.2): it can be counted, asked for a field, iterated over its field
names, and read by a field held in a name.

### 12.2 Result schemas

A schema lists its fields as the plural `क्षेत्र` of a genitive schema name:

```pvm
अवस्था + सुँ प्रयत्न-सङ्ख्या + सुँ च अनुमानपरिणाम + ङस् क्षेत्र + जस् असँ + लट् + झि ।
```

(`अवस्था प्रयत्नसङ्ख्या च अनुमानपरिणामस्य क्षेत्राणि सन्ति।`) A procedure declares
it as its result:

```pvm
अनुमान + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
परिणाम + सुँ अनुमानपरिणाम + सुँ असँ + लट् + तिप् ।
...
```

The returned record must have the schema's name and exactly its fields, in any
order, and must be produced by the call itself. A derived schema name keeps its
full identity and needs its own declaration.

### 12.3 The loop result

```pvm
परिणाम + मतुप् + ङस् अवस्था + अम् ग्रहँ + श्ना + लोट् + सिप् ।
परिणाम + मतुप् + ङस् प्रयत्न-सङ्ख्या + अम् ग्रहँ + श्ना + लोट् + सिप् ।
```
