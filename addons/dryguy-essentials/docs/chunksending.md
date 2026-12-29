# Chunki po teleporcie

Poprawka do Chunk Sending 2.8 (`chunksending`).

Ten mod wysyła graczowi chunki po kilka na raz, z kolejki. Nigdy jednak nie usuwał z niej chunków, które przestały być potrzebne. Gdy gracz zmieniał wymiar, zanim kolejka się opróżniła, dostawał resztę chunków ze starego wymiaru. Po powrocie z orbity Ad Astra na Ziemię log pokazywał wtedy ponad sto razy `Error executing task on Client` z `IndexOutOfBoundsException`. Między wymiarami o tej samej wysokości błędu w logu nie było, ale gracz mógł zobaczyć obcy teren.

Teraz kolejka czyści się przy zmianie wymiaru, a pojedynczy chunk znika z niej, gdy wyjdzie z zasięgu gracza.

Po zmianie wersji Chunk Sending trzeba sprawdzić, czy kolejka nadal nazywa się `chunksToSend`.
