# Progetti scolastici di Informatica

Questa repository serve per raccogliere i vari progetti sviluppati durante il percorso scolastico di Informatica.

## Linguaggi e strumenti

* Java
* IntelliJ IDEA

## Convenzioni per i commit

I messaggi di commit seguono lo standard [Conventional Commits](https://www.conventionalcommits.org/):

```text
<tipo>(<ambito>): <descrizione breve>
```

* Tipi ammessi: `feat`, `fix`, `docs`, `style`, `refactor`, `perf`, `test`, `build`, `ci`, `chore`, `revert`
* La descrizione va in minuscolo, all'imperativo e senza punto finale
* La prima riga non deve superare i 72 caratteri
* L'ambito tra parentesi è opzionale (es. `feat(java): aggiungi classe Libro`)

Per attivare il template e la validazione automatica dei messaggi in locale:

```bash
git config commit.template .gitmessage.txt
git config core.hooksPath .githooks
```

## Organizzazione:



### Terza superiore - [3DS](./3DS)

La cartella contiene gli esercizi e i primi progetti sviluppati durante la terza superiore, con attività dedicate alla logica, agli array, alle classi, alle eccezioni, ai file e alla modellazione di semplici sistemi.



### Quarta superiore - [4DS](./4DS)

La cartella raccoglie i progetti della quarta superiore. In questo periodo le attività comprendono applicazioni più strutturate, gerarchie di classi, ereditarietà, astrazione e modellazione di situazioni reali.

