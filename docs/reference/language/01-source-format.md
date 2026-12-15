<!-- Part of the PVM language reference; sections keep the numbers they have everywhere (§1–2). -->
# Source format

[Language reference](README.md) · [Error codes](../error-codes.md)

## 1. What a `.pvm` file contains

A `.pvm` file is UTF-8 text. Declinable and conjugated words are written as
segments joined by `+`:

```pvm
द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।
```

This supplies two accusative operands and commands addition.

Three principles hold throughout:

- **Morphology is meaning.** Case and verbal affixes carry executable meaning;
  a `.pvm` file is not free-form surface Sanskrit.
- **Values are typed.** Numbers, text, truth values, collections, ordinals and
  records never become equal because they render alike. Ordinals are one-based
  positions and stay distinct from cardinals.
- **Nothing is guessed.** An ending with several analyses stays a set of
  candidates until the action resolves it. An invalid or ambiguous relation is
  an error, never a choice by word order.

## 2. Basic formatting

### 2.1 Segments

Put `+` between a prakṛti and each pratyaya, with spaces around it (this also
sharpens editor diagnostics):

```pvm
दशन् + शस्
मुद्र् + णिच् + लोट् + सिप्
```

```text
दशन्
```

Write the root or its upadeśa before verbal suffixes, never an inflected verb or
a derived noun: `स्था + णिच् + लोट् + सिप्`, not `तिष्ठति + लोट् + सिप्` or
`स्थानम् + लोट् + सिप्`. Write required upasargas, sanādi affixes and vikaraṇas
explicitly; incompatible morphology is rejected, not replaced. Write an upasarga
in its upadeśa, so `आङ्`, not `आ`: `उद् + आङ् + हृ + ल्युट्` renders उदाहरणम्,
the ङ् dropping as an it (1.3.3, 1.3.9). Several upasargas may precede one root. Rendering limits
are listed in [`sandhi-modeling-gaps.md`](../../internals/sandhi-modeling-gaps.md).

### 2.2 Sentence terminators

`।` ends a sentence. `॥` ends the last sentence of a kriyā body:

```pvm
दशन् + शस् मुद्र् + णिच् + लोट् + सिप् ।

दर्शन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
सन्देश + अम् मुद्र् + णिच् + लोट् + सिप् ॥
```

```text
दशन्
```

No danda goes before `यदि`, `ततः`, `तर्हि` or `अन्यथा` when they continue the
same expression:

```pvm
यदि फल + सुँ रहस्य + टा सम + सुँ असँ + लट् + तिप् तर्हि जय + अम् मुद्र् + लोट् + सिप् ।
```

### 2.3 Comments

Lines beginning with `#` are comments, written in English by convention:

```pvm
# Print the computed result.
फल + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

### 2.4 Alternative forms

Several goals have more than one grammatical route. Choose the clearest one;
none relaxes case or agreement.

| Goal | Concise form | Explicit or reusable form |
|---|---|---|
| Use the preceding result | A prior action (`क्त्वा`/`ल्यप्`) or `ततः` | `फल` as the next action's object |
| Use an older result | `फल` qualified by `पूर्व` or an ordinal | Store it under a name |
| Print a preceding result | An objectless display after a prior action or `ततः` | `फल + अम्` written out |
| Supply procedure arguments | Positionally, in declaration order | Locative slot followed by its accusative value |
| Feed a procedure from a pipeline | The prior result fills one missing parameter | All arguments written at the call |
| Read a collection member | Genitive whole with an agreeing ordinal object | Ablative source with a locative position |
| Build a collection | `… सूची अस्ति` declaration | `सम् + ग्रहँ` action |

Both of these print the sum, one as a pipeline and one through discourse history:

```pvm
द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ततः मुद्र् + लोट् + सिप् ।

द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।
फल + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

```text
पञ्च
पञ्च
```

Each section shows the preferred form first. Older forms that remain accepted
are listed in §16.1.
