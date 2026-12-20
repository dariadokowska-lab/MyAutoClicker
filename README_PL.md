# My AutoClicker

Prywatny projekt Android (Java), pojedyncze dotknięcie co 100 ms, zatrzymywane ręcznie.

## Budowanie APK
1. Otwórz folder `MyAutoClicker` w Android Studio (zalecana wersja z obsługą Android Gradle Plugin 8.7.3).
2. Poczekaj na synchronizację Gradle i zainstalowanie Android SDK Platform 35.
3. Wybierz **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. APK znajdziesz w `app/build/outputs/apk/debug/app-debug.apk`.

## Instalacja i użycie
1. Zainstaluj APK i otwórz My AutoClicker.
2. Naciśnij „WŁĄCZ USŁUGĘ DOSTĘPNOŚCI”, znajdź My AutoClicker na liście i włącz usługę.
3. Wróć do aplikacji docelowej. Pojawią się panel i niebieski cel.
4. Przeciągnij cel na środek przycisku, który ma być klikany.
5. Naciśnij START. Naciśnij STOP na pływającym panelu, aby zakończyć.

## Ważne
- Android wymaga jawnego włączenia usługi dostępności. Usługa wykonuje dotknięcia przez `dispatchGesture`.
- 100 ms jest żądanym odstępem harmonogramu; rzeczywista częstotliwość może być niższa zależnie od urządzenia, obciążenia i czasu obsługi gestu.
- Po zmianie orientacji ekranu lub rozmiaru okna sprawdź położenie celu ponownie.
- Niektóre aplikacje (np. gry, aplikacje z zabezpieczeniami lub ekranami chronionymi) mogą blokować nakładki albo automatyczne dotknięcia.
- Zatrzymuj automatyzację przed przejściem do innych ekranów. Używaj tylko w aplikacjach i sytuacjach, w których automatyzacja jest dozwolona.

## Budowanie APK bez instalowania Android Studio (GitHub Actions)
1. Zaloguj się do GitHub i utwórz prywatne repozytorium.
2. Wgraj do niego zawartość tego folderu.
3. Otwórz zakładkę **Actions** i wybierz **Build My AutoClicker APK**.
4. Kliknij **Run workflow** (jeśli workflow nie uruchomił się automatycznie po wgraniu plików).
5. Po zakończeniu zadania pobierz artefakt **MyAutoClicker-debug-apk**. W środku będzie `app-debug.apk`.
6. Przenieś APK na telefon, otwórz plik i zezwól na instalację z tego źródła, jeśli Android o to poprosi.

To jest debug APK do prywatnego testowania, niepodpisany kluczem publikacyjnym Google Play.
