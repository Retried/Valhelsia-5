# Multiblock List Fix

Mały dodatek do Immersive Engineering dla Minecraft 1.19.2 i Forge. Potrzebny tylko graczowi, serwer go nie używa.

## Co naprawia

Na serwerze EMI i JEI nie pokazywały budowy maszyn z Immersive Engineering i Immersive Petroleum (27 receptur). Klient dostaje kształty maszyn od serwera dopiero po tym, jak JEI zbuduje listę receptur, więc każda z nich kończyła się błędem i znikała. W grze jednoosobowej wszystko działało.

Dopóki kształt nie przyjdzie z serwera, dodatek czyta go z pliku moda. Potem gra używa danych z serwera, tak jak wcześniej.

Dodatek jest nieoficjalny, na licencji MIT i nie zawiera kodu Immersive Engineering.

## Budowanie

JDK 17 lub nowszy: `./build.sh`. Gotowy plik pojawi się w `build/`. Skopiuj go do `mods/`, usuń starą wersję i uruchom `packwiz refresh`.
