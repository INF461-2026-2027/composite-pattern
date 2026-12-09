# composite-pattern#
INF461 — Devoir n° 1 : Patrons de Structuration

Ce dépôt contient l'implémentation Java de :
- L'exemple étudié en cours (`src/exemple_cours/`)
- La variante modifiée demandée (`src/exemple_modifie/`)

## Compilation et exécution
```bash
javac -d bin $(find src -name "*.java")
java -cp bin exemple_cours.Client
