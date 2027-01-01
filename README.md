# Module Menu — Minecraft 1.21.11 (Fabric)

Projekt startowy moda klienckiego. Wymaga Java 21, Fabric Loader 0.18.1+ i Fabric API dla 1.21.11.

## Sterowanie
- `M` — otwiera menu.
- Każda pozycja ma rozwijaną sekcję.

## Ważne: stan tej wersji
To jest **prototyp menu i ustawień**, a nie gotowy, działający zestaw pięciu modułów. Działają: otwieranie GUI, rozwijanie sekcji, przełączniki i lokalne ustawienia menu. Logika renderowania linii trackera, NoPush, podmiany nazw, szybkiego stawiania oraz HUD-u HP/wytrzymałości zbroi wymaga jeszcze implementacji i testów w grze. Nie instaluj tego jako ukończonego moda.

## Budowanie
W katalogu projektu uruchom `gradle build` przy zainstalowanym JDK 21. Gotowy plik JAR, jeśli kompilacja przejdzie, będzie w `build/libs/`.
