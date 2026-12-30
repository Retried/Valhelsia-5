# Dynamiczne modele

Łatka do opcji ModernFix `mixin.perf.dynamic_resources`, włączonej w `config/modernfix-mixins.properties` (`dynamicmodels`). Z tą opcją gra przygotowuje model bloku lub przedmiotu dopiero wtedy, gdy trzeba go narysować, a nieużywane po kilku minutach zwalnia. W całej paczce to ok. 1,3 GB mniej pamięci w menu i w świecie (z 2,8 do 1,5 GB i z 5,0 do 3,7 GB, zmierzone w chmurze przy zasięgu 8) i krótszy start gry.

Bez łatki psuło to mody, które zmieniają wszystkie modele naraz podczas startu gry:

- **Connectedness.** Znikały łączone tekstury szkła i świecące tekstury. Mod zapominał swoje reguły zaraz po starcie. Teraz zostają w pamięci i są używane przy każdym modelu. Ekran ModernFix z ostrzeżeniem o Connectedness już się nie pokazuje.
- **AE2, ElevatorID, Twilight Forest, Aether, Alex's Mobs.** Mody szukały swoich modeli na liście, na której były tylko te już przygotowane. Przez to znikały strzałki na windach, a część maszyn AE2 traciła obracanie. Teraz każdy z nich dostaje pełną listę swoich modeli.
- **Snow! Real Magic!** Trawa, paprocie i krzaki jagód pod śniegiem nie miały ośnieżonych wersji.

Gdy opcja jest wyłączona, łatka nic nie robi.

Zakresy wersji w `mods.toml` są dokładne: ModernFix 5.28.3, Connectedness 2.0.1a i Snow! Real Magic! 6.5.4. Po dodaniu nowego moda szukaj w logu linii `is accessing Map#keySet/entrySet/values/replaceAll on the model registry`. Mod z tej linii trzeba sprawdzić i w razie potrzeby dopisać do `ModelsOfMod.MODS`.
