# Opisy płynów z Aethera

Poprawka do biblioteki Nitrogen 1.0.7, która jest w środku moda The Aether (`fluidtooltip`).

Biblioteka pobiera opis płynu z JEI przez metodę, którą JEI 11.81 zmieniło. Przy każdym wczytaniu receptur Aethera do EMI log pokazywał dziesięć razy `NoSuchMethodError`, a te płyny nie miały opisu. Łatka wywołuje nową wersję metody.

Po aktualizacji Aethera lub JEI sprawdź, czy poprawka jest nadal potrzebna.
