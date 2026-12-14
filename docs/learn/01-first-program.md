# 1. A first program

A PVM program is a list of Sanskrit sentences. Each word is written **segmented**: its stem, then `+`, then its
endings. This program adds two and three and prints the result:

```pvm
द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ततः मुद्र् + णिच् + लोट् + सिप् ।
```

```text
पञ्च
```

Read as Sanskrit it is `द्वौ त्रीन् च योजय, ततः मुद्रय`: "join two and three, then print". Word by word:

| Written | Is | Role |
|---|---|---|
| `द्वि + औट्` | two, accusative dual | what is joined (the object, कर्मन्) |
| `त्रि + शस्` | three, accusative plural | what is joined |
| `च` | "and" | joins the two objects |
| `युज् + णिच् + लोट् + सिप्` | "join!" (causative imperative of युज्) | the action |
| `ततः` | "then" | hands the result on |
| `मुद्र् + णिच् + लोट् + सिप्` | "print!" | the next action |
| `।` | the danda | ends the sentence |

Three things to notice:

- **The ending decides the role, not the position.** `द्वि + औट्` is an object because `औट्` is the accusative.
  The words may stand in another order and mean the same.
- **A numeral takes the ending of its own number:** two is dual (`औट्`), three and more plural (`शस्`).
- **`ततः` passes a result on.** Without it, each sentence starts fresh; the last result is also always `फल`.

Next: [Names and numbers](02-names-and-numbers.md). Reference: [§2 source format](../reference/language/01-source-format.md),
[§6.2 pipelines](../reference/language/05-actions-and-flow.md).
