# Rom&Tom Launcher 1.0 – source prototype

Launcher Android inspirowany klasycznym TouchWiz ICS z Galaxy Tab 2.

- Docelowe urządzenie: Samsung GT-P5100
- System docelowy: Android 7.1.2 / LineageOS 14.1
- Java, bez zależności od GApps
- Minimalny Android: API 19
- Ekran HOME, lista aplikacji, szuflada aplikacji
- Układ siatki dostosowany do orientacji poziomej i pionowej

## Budowanie
Otwórz folder w Android Studio. Projekt używa Android Gradle Plugin 3.5.4.
Zainstaluj Android SDK 28 i odpowiednie Build Tools, a następnie zbuduj moduł `app`.

## Ograniczenia prototypu
To działający punkt startowy, nie pełna kopia TouchWiz. Nie zawiera jeszcze
przeciągania ikon, trwałych wielu pulpitów, widżetów, folderów, wyboru tapety
ani edytowalnego docka. Projekt nie został skompilowany ani przetestowany
na fizycznym GT-P5100 w tym środowisku. Przetestuj APK przed ustawieniem
go jako domyślnego launchera.
