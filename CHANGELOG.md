# Changelog Senioren Beheerder

## In ontwikkeling — december 2026

- Eigen ontwikkel-APK en afzonderlijke pakketnaam. De testworkflow publiceert tijdelijke Actions-artifacts.
- Inkomende sms-antwoorden worden per broadcast samengevoegd en op het ingestelde nummer gefilterd. Interne verspreiding blijft binnen het pakket. Sms-inhoud, PIN en coördinaten zijn uit debuglogs verwijderd.
- Schakelaars gebruiken AAN/UIT voor compatibiliteit met de historische Launcher. De parser begrijpt het statusvolume en het stil-icoon van Launcher.
- Lange uitgaande sms gebruikt multipart. Oudere Android-versies gebruiken de beschikbare SmsManager-API.
- Gezamenlijke protocoldocumentatie, releasevoorwaarden, regressietests en overdracht toegevoegd.
