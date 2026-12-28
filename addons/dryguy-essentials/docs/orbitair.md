# Powietrze na orbicie

## Co zmienia

- We wszystkich wymiarach orbitalnych (Ziemia, Księżyc, Mars, Wenus, Merkury, Glacio) gracze i zwierzęta oddychają normalnie i nie zamarzają. Ad Astra ustawia tam -270°C, a dodatek 20°C, czyli tyle, ile jest w bańce Oxygen Distributora.
- Pochodnie, latarnie i ogniska nie gasną, trawa nie obumiera, a woda nie zamarza.
- Oxygen Distributor na orbicie nic nie robi: nie przeszukuje pomieszczenia i nie rozprowadza tlenu. W jego oknie będzie 0 bloków i ostrzeżenie, że nie rozprowadza tlenu. Można go rozebrać.

## Czego nie zmienia

- Planety, w tym Księżyc. Tam nadal potrzebny jest skafander z tlenem albo Oxygen Distributor.
- Grawitację na orbicie.
- Orbity Wenus i Merkurego są jak Nether: wylana z wiadra woda od razu paruje.
- Pochodnie i latarnie, które zgasły wcześniej, trzeba zapalić krzesiwem.

Tlenem i temperaturą steruje serwer. U gracza dodatek pilnuje, żeby dźwięki na orbicie nie były przytłumione, a wskaźnik tlenu skafandra pokazywał powietrze.

W samej Ad Astra nie da się tego ustawić. `doOxygen` wyłącza tlen i temperaturę wszędzie, a `has_oxygen` w plikach planet nie obejmuje orbity.

Działa z Ad Astra 1.12.x od 1.12.7.
