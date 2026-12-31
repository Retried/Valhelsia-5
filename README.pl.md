<div align="center">

<img src="docs/images/banner.png" alt="Youngwilcy ModPack" width="100%">

[English](README.md) | **Polski**

<img src="docs/images/badge-minecraft.svg" alt="Minecraft 1.19.2">
<img src="docs/images/badge-forge.svg" alt="Forge 43.5.2">
<img src="docs/images/badge-java.svg" alt="Java 17">
<img src="docs/images/badge-mods.pl.svg" alt="Mody: 370+">

**Buduj fabryki, wznoś w powietrze statki z bloków, ucz się magii i leć w kosmos.**<br>Duża paczka modów do gry ze znajomymi, z książką questów, która prowadzi przez całość.

[Co jest w środku](#co-jest-w-środku) · [Questy](#książka-z-questami) · [Instalacja](#instalacja) · [Serwer](#serwer) · [Dokumentacja](#dokumentacja) · [Autorzy](#autorzy)

</div>

## Co jest w środku

| Dział | Mody |
|---|---|
| ⚙️ **Create i dodatki** | pociągi, działa, silniki diesla, rury do podróżowania (Hypertube), organy parowe, Dreams & Desires, Estrogen, Broken Bad |
| 🚢 **Statki i pojazdy** | Valkyrien Skies 2 z Eureką i Valkyrien Sails, pojazdy gąsienicowe z Trackwork, VS Hose Connectors, Immersive Aircraft |
| 🏭 **Technika** | Mekanism, Immersive Engineering, PneumaticCraft, Applied Energistics 2, Integrated Dynamics, CC: Tweaked |
| 🔮 **Magia** | Ars Nouveau, Botania, Iron's Spells 'n Spellbooks, Malum, Forbidden & Arcanus |
| 🧬 **Żywe maszyny** | Biomancy |
| 🌌 **Wymiary i kosmos** | Twilight Forest, Aether, Blue Skies, Deeper and Darker, planety i stacje kosmiczne z Ad Astra |
| 🏡 **Budowanie i codzienność** | MineColonies, Farmer's Delight, Supplementaries, FramedBlocks, Exposure, Effortless Building |

<table>
<tr>
<td width="50%"><img src="docs/images/airship.jpg" alt="Sterowiec z silnikiem z Eureki"><br><sub>Sterowiec z silnikiem z Eureki</sub></td>
<td width="50%"><img src="docs/images/tracks.jpg" alt="Pojazd gąsienicowy z Trackwork"><br><sub>Pojazd gąsienicowy z Trackwork</sub></td>
</tr>
<tr>
<td width="50%"><img src="docs/images/hoses.jpg" alt="Złącza do statków z VS Hose Connectors"><br><sub>Złącza do statków z VS Hose Connectors</sub></td>
<td width="50%"><img src="docs/images/organ.jpg" alt="Organy parowe z Create: Sound of Steam na latającym statku"><br><sub>Organy parowe z Create: Sound of Steam na latającym statku</sub></td>
</tr>
</table>

Paczka ma też własny mod, [Dryguy Essentials](addons/dryguy-essentials/README.md). Naprawia awarie, wycieki pamięci, znikanie przedmiotów i konflikty między modami.

## Książka z questami

<img src="docs/images/trophies.jpg" alt="Kolekcja trofeów z Youngwilcy Star w środku" align="right" width="340">

Prawie 300 questów w 16 rozdziałach tłumaczy mody krok po kroku: co to jest, do czego służy i co zrobić dalej.

- Nagrodami są przedmioty, które pomagają w następnym queście.
- Drużyna ma wspólny postęp, a każdy odbiera swoją nagrodę.
- Na ostatniej stronie czekają najtrudniejsze przedmioty z 20 modów. Za zebranie wszystkich dostaje się **Youngwilcy Star**.

Questy są po polsku.

Więcej: [jak zbudowana jest książka](docs/questbook.pl.md).

<br clear="both">

## Instalacja

Gracze dostają plik zip z gotową instancją dla [Prism Launchera](https://prismlauncher.org/).

1. W Prism wybierz **Add Instance**, potem **Import**, i wskaż plik zip.
2. Uruchom instancję. Pierwszy start pobiera całą paczkę, około 1 GB.

Grasz teraz w Valhelsię 5? Skrypt przeniesie Twoje światy i ustawienia: [przejście z Valhelsii 5](docs/migration.pl.md).

Od tej pory instancja przy każdym starcie sama pobiera kolejne wydane wersje paczki. Światy, zrzuty ekranu i ustawienia klawiszy zostają. Więcej: [automatyczne aktualizacje](docs/auto-update.pl.md).

| Pamięć dla gry | |
|---|---|
| Minimum | 6 GB |
| **Zalecane** | **8 GB** |
| Maksimum | 10 GB |

<details>
<summary>Utwórz plik zip samodzielnie</summary>

<br>

Potrzebujesz Pythona 3.11 lub nowszego. Uruchom w folderze repozytorium:

```
python3 tools/export-prism.py "Youngwilcy ModPack.zip"
```

</details>

## Serwer

Serwer instaluje się z tej samej listy modów co gra, więc wersje zawsze do siebie pasują. Skrypty dla Windows i Linuksa są w folderze [`server`](server), a serwer potrzebuje Javy 17 i około 8 GB pamięci RAM. Krok po kroku: [instrukcja serwera](server/README.pl.md).

## Dokumentacja

| Strona | O czym jest |
|---|---|
| [Lista modów](docs/mod-list.pl.md) | jak działa lista, własne buildy, uwagi o poszczególnych modach |
| [Serwer](server/README.pl.md) | instalacja, aktualizacja i przenoszenie serwera |
| [Automatyczne aktualizacje w Prism](docs/auto-update.pl.md) | co zmienia aktualizacja, a co zostaje |
| [Przejście z Valhelsii 5](docs/migration.pl.md) | przenoszenie światów, map i ustawień ze starej instancji |
| [Wydawanie wersji](docs/release.pl.md) | jak przekazać zmiany graczom i na serwer |
| [Książka z questami](docs/questbook.pl.md) | rozdziały i zasady pisania questów |
| [Nazwa i grafiki paczki](docs/pack-name.pl.md) | zasady dotyczące nazwy, zmiana nazwy, ikony i logo |

## Autorzy

Ta paczka powstała na podstawie [Valhelsia 5](https://www.curseforge.com/minecraft/modpacks/valhelsia-5), którą zrobił zespół **ValhelsiaTeam**. Zespół zgodził się na jej udostępnianie pod dwoma warunkami: podajemy autorów i nie używamy ich nazwy ani logo. ValhelsiaTeam nie tworzy tej wersji ani za nią nie odpowiada, więc pytań i zgłoszeń błędów nie kieruj do niego.

Drobne poprawki tekstur i opcjonalne stare dźwięki pochodzą z Vanilla Tweaks: https://vanillatweaks.net/

Pełna informacja dla graczy jest w [`CREDITS.txt`](CREDITS.txt), który trafia do każdej kopii paczki.
