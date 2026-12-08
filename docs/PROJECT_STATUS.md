# Senioren Beheerder — projectstatus

De originele Beheerder-main staat op `9e5411a0d3b578fe9b2d75055be2bf2bcc0a1334`. De audit volgde alle oorspronkelijke commits en de neventak `claude/pin-protocol-compat` tot `4ba7a8e`. Die neventak stelt onder meer PIN-injectie, schakelcommando's, rate limiting, multipart en afleverbevestiging voor. De ecosysteemtak is opnieuw opgebouwd vanaf main met afzonderlijk gereviewde aanpassingen. [Git-geschiedenis](https://github.com/cma58/SeniorenBeheerder/commits/main)

De geschiedenis begon met de Android-app en commandolijst, gevolgd door OpenStreetMap, UI en persistentie, optionele signing en aanpassingen aan Actions en privacydocumentatie. Main eindigt met een documentatiewijziging die naar Launcher verwijst. README noemt v1.1 en een volledig werkende commandolijst. De build staat op versie 1.0, versiecode 1, minSdk 23, target 36, compileSdk 36.1. Testlabels met 1.0 volgen de buildconfiguratie. De historische gepubliceerde APK is geverifieerd met `CN=Android Debug` en certificaat-SHA-256 `118174c0ea3a2a85dbafa97451b064493b5b7d6febd13afa7220d48fc80da134`.

| Functie | Bronstatus |
| --- | --- |
| Setup | Privacybevestiging, sms-machtigingen en één ingesteld nummer in SharedPreferences. |
| Dashboard | Batterij, volume, stil-modus, netwerk, locatie en OSM-kaart. Batterij en volume zijn antwoordafhankelijk. |
| Veiligheid | Afstandscheck, SOS, terugbelactie, blokkadelijst en instellingenvergrendeling. Uitvoering ligt op de Launcher. |
| Instellingen | Bel-/mediavolume, helderheid, schakelaars, timeout, apps, meldingen, PIN, updates en herstart. UI toont deels optimistische waarden. |
| Zorgagenda | Medicatie, voorraad, agenda en wekkers verzenden. Rapportage gebruikt een gezamenlijk lijstveld. |
| Ontvangst | Android SMS_RECEIVED, interne package-scoped broadcast en Compose-observatie. Nieuwe Beheerder voegt delen per broadcast samen en filtert op geconfigureerde afzender. |
| Verzenden | Android SmsManager via mobiele sim. Ondersteuning voor multipart. Verzendstatus is een lokale aanroepstatus, zonder provider-afleverbewijs. |

Enkele Gradle-module met Kotlin, Compose Material 3, ViewModel, SharedPreferences en osmdroid 6.1.18. UI bevat vier hoofdschermen. Er is geen backend. OpenStreetMap doet netwerkverzoeken voor kaarttegels. Historisch waren de beschikbare JVM- en instrumentatietests projectsjablonen. Zie [testresultaten](TEST_RESULTS.md).

De originele repo bevatte bij audit geen expliciet LICENCE- of LICENSE-bestand naast de MIT-vermelding in de README en geen getroffen gangbaar keystorepad in de gitgeschiedenis. Bevestig licentierechten en asset-/dependency-notices vóór officiële distributie. Launcher en Beheerder behouden hun oorspronkelijke licentieomvang. [GitHub Releases](https://github.com/cma58/SeniorenBeheerder/releases)
