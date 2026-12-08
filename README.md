# Senioren Beheerder 🛡️

[![Open Source Love](https://badges.frapsoft.com/os/v1/open-source.svg?v=103)](https://github.com/cma58/SeniorenBeheerder)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Android 6+](https://img.shields.io/badge/Android-6%2B-green.svg)](https://developer.android.com)

Een krachtige, moderne Android-applicatie ontworpen voor mantelzorgers om de veiligheid en het toestelgebruik van senioren op afstand te beheren via gewone sms-commando’s.

De Launcher en Beheerder worden als één product ontwikkeld. De resultaten en openstaande toesteltests staan in de projectdocumentatie.

---

## ⚠️ Belangrijke Informatie: Het Ecosysteem

Deze app is de **Beheerder-app** (voor de mantelzorger) en maakt deel uit van een ecosysteem. Deze app werkt **uitsluitend** in combinatie met de **Senioren Launcher** app die op het toestel van de senior geïnstalleerd moet zijn.

*   **Beheerder App** (deze repo): Voor de mantelzorger om commando's te sturen en de status te bekijken.
*   **Senioren Launcher**: De vereenvoudigde interface voor de senior die de commando's ontvangt en uitvoert.
    *   👉 **Download/Bekijk de Senioren Launcher hier:** [https://github.com/cma58/senioren-launcher.git](https://github.com/cma58/senioren-launcher.git)

---

## Functies in versie 1.0

*   **Modern Material 3 Design**: Een volledige visuele update met een professionele interface, geoptimaliseerd voor de nieuwste Android toestellen.
*   **Intelligente Setup Flow**: Gebruikers worden direct bij de eerste start begeleid bij machtigingen en configuratie.
*   **Data Persistentie**: Instellingen worden veilig lokaal opgeslagen.
*   **Live Dashboard**: Direct overzicht van batterij, netwerk en volume.
*   **Locatie Integratie**: Interactieve OpenStreetMap (OSM) weergave met directe focus.

## Beschikbare functies

- **Dashboard**: Statusoverzicht na een ontvangen antwoord van de Launcher.
- **Setup-Wizard**: Snelle configuratie van machtigingen en telefoonnummer.
- **Locatie Opvragen**: Directe weergave van de GPS-positie op de kaart (`#WAAR`).
- **Snelle Interactie**: Directe knoppen voor "Bel mij terug" en "Zoek toestel (Roepen)".
- **Afstandsbediening**:
    - Zaklamp bediening (Aan/Uit/Knipperen).
    - Tekstberichten direct op het scherm van de senior tonen.
    - Volledige status synchronisatie met één druk op de knop.

## Voorbeelden van commando’s

| Commando | Actie |
| :--- | :--- |
| `#WAAR` | Toont de actuele GPS-positie op de kaart |
| `#STATUS` | Vraagt batterij, belvolume en stil-modus op |
| `#BEL_TERUG` | Laat de senior automatisch naar u bellen |
| `LAUN_ZOEK` | Activeert een luid geluidssignaal op het toestel |
| `#LAMP AAN/UIT` | Schakelt de zaklamp op afstand aan of uit |
| `#BERICHT [tekst]` | Toont een pop-up bericht op het scherm van de senior |

## 🛠️ Gebruikte Technieken

- **Jetpack Compose**: Voor een snelle en vloeiende gebruikerservaring.
- **Material 3**: Volgens de modernste Google design-standaarden.
- **SharedPreferences**: Voor lokale instellingen.
- **Osmdroid**: OpenStreetMap-kaarten. De kaartprovider ontvangt tegelverzoeken.

## 🚀 Aan de slag

1.  **Installatie Senior**: Installeer de [Senioren Launcher](https://github.com/cma58/senioren-launcher.git) op het toestel van de senior.
2.  **Installatie Beheerder**: Installeer deze app op uw eigen toestel.
3.  **Machtigingen**: Geef de gevraagde sms-machtigingen bij de eerste start.
4.  **Configuratie**: Voer het nummer van de senior in via de wizard.

---

## Ontwikkeling en tests

De ontwikkel-APK gebruikt pakket-ID `com.example.seniorenbeheerder.debug` en kan naast de historische app worden geïnstalleerd. Bouw met Gradle-wrapper 9.4.1, JDK 21, Android SDK 36.1 en Build Tools 36.1.0.

```bash
./gradlew --continue :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
```

[Projectstatus](docs/PROJECT_STATUS.md) · [Testresultaten](docs/TEST_RESULTS.md) · [Protocol](docs/PROTOCOL_SPECIFICATION.md) · [Integratietests](docs/INTEGRATION_TESTS.md) · [Overdracht](docs/HANDOVER.md)

## ❤️ Ondersteun dit project

Senioren Beheerder is en blijft **100% gratis en open source**. Wij geloven dat veiligheid voor ouderen een recht is, geen luxe.

Vindt u de app nuttig? Overweeg dan een kleine donatie om de verdere ontwikkeling te steunen. Elke bijdrage wordt enorm gewaardeerd!

[![Donate via PayPal](https://img.shields.io/badge/Donate-PayPal-blue.svg?style=for-the-badge&logo=paypal)](https://www.paypal.com/donate/?business=amine.chtaiti@gmail.com&no_recurring=0&currency_code=EUR)

---
*Ontwikkeld met zorg voor maximale rust en veiligheid voor zowel de senior als de verzorger.*
