# Standard library

Files that ship with PVM, under `execution/src/main/resources/pvm-stdlib/`. Import them like a project file; a
project file of the same name comes first. Both the interpreter and the compiler load them.

```pvm
गणित + ङसिँ मध्यमान + अम् आङ् + णीञ् + लोट् + सिप् ।
```

## `गणित` (`ganita.pvm`)

| Procedure | Inputs | Result |
|---|---|---|
| `द्विगुण` | a number | the number taken twice |
| `मध्यमान` | two numbers | their mean |
| `अन्तर` | two numbers | the first less the second |
| `वर्गयोग` | two numbers | the sum of their squares |

## `सूची` (`suci.pvm`)

| Procedure | Inputs | Result |
|---|---|---|
| `समसदस्य` | a list | its even members |
| `द्विगुणित` | a list | every member taken twice |
| `विविक्त` | a list | each member once, in first order |

Reference: [§13 projects and imports](language/13-projects-and-tools.md).
