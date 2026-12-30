# Wydawanie wersji

[English](release.md) | **Polski**

Zmiany trafiają najpierw do `main`. Gracze i serwer biorą paczkę z gałęzi `release`, więc scalenie zmiany do `main` niczego u nich nie zmienia.

## Nowa wersja

1. Sprawdź `main` w instancji testowej: `python3 tools/export-prism.py "Test.zip" main`.
2. Zmień numer i scal tę zmianę do `main`:

   ```
   python3 tools/set-version.py 1.1
   packwiz refresh
   ```

3. Wyłącz serwer i zrób kopię folderu `world`.
4. Otwórz [porównanie `main` z `release`](https://github.com/Retried/Youngwilcy-ModPack/compare/release...main), utwórz pull request i scal go przyciskiem **Create a merge commit**. Nie wybieraj opcji „Squash”, bo następne wydanie mogłoby pokazać konflikty.
5. Po około 5 minutach uruchom na serwerze `update.bat` albo `./update.sh`, a potem włącz serwer. GitHub przez kilka minut może jeszcze podawać starą wersję.

Gracze dostaną nową wersję przy następnym starcie gry. Nie wysyłaj im nowego pliku zip. Kto miał włączoną grę, musi ją uruchomić ponownie.

Numer wersji widać w rogu menu głównego. Better Compatibility Checker porównuje go też z serwerem na liście serwerów.

## Zmiana bez przejścia przez `main`

Nie zmieniaj plików wprost na gałęzi `release`. Poprawkę scal do `main` i wydaj jak zwykle, inaczej zniknie albo da konflikt przy następnym wydaniu.
