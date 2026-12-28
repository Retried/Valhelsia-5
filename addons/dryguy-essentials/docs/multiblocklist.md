# Maszyny Immersive Engineering

Na serwerze EMI i JEI nie pokazywały budowy maszyn z Immersive Engineering i Immersive Petroleum (27 receptur). Klient dostaje kształty maszyn od serwera dopiero po tym, jak JEI zbuduje listę receptur, więc każda z nich kończyła się błędem i znikała. W grze jednoosobowej wszystko działało.

Dopóki kształt nie przyjdzie z serwera, dodatek czyta go z pliku moda. Potem gra używa danych z serwera, tak jak wcześniej.
