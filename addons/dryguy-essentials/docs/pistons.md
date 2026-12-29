# Tłoki Quarka

Poprawka do Quarka 3.4-418 (`pistons`). Opcja Quarka pozwala tłokom przesuwać bloki z zawartością, ale nie sprawdza wspólnego tagu Forge "tego nie przesuwać". Tłok mógł przez to rozerwać maszynę z wielu bloków albo ruszyć blok, który pamięta swoje miejsce.

Tłok nie rusza teraz bloków z tagu `dryguy_essentials:not_pushed_by_pistons`:

- wszystkiego z tagu `forge:relocation_not_supported`
- sterów z Eureki i Valkyrien Sails oraz złączy VS Hose Connectors i Create Crafts & Additions
- chat i kamieniołomów MineColonies
- bloków sieci Applied Energistics 2
- zbiorników, skarbców, taśm, stacji i wózków pociągów Create oraz ich odpowiedników z dodatków
- rur Create Hypertube
- konstrukcji z wielu bloków: PneumaticCraft, Malum, Forbidden & Arcanus, Create Diesel Generators

Zwykłe skrzynie, beczki, piece i depoty nadal da się przesuwać. Kolejny blok można dopisać do tagu datapackiem, bez zmiany moda.
