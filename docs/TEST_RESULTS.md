# Testresultaten Beheerder

De historische ontwikkelgeschiedenis bevat een groene CI-run op `9e5411a`. Die oude workflow had een automatische releaseactie. [Historische CI](https://github.com/cma58/SeniorenBeheerder/actions/runs/26190318003)

De gezamenlijke broncontrole bevestigt 32 unieke UI-commandonamen in alle vier combinaties. Ze toont de bekende schakelafwijkingen voor de historische combinatie en een oplossing in de combinatie met de nieuwe Beheerder. Zie [revisies](CROSS_REPOSITORY_STATUS.md). Een broncontrole bevestigt de feitelijke aflevering en Android-rolkeuze niet.

Voor de debug-APK en regressies wordt de Gradle-wrapper 9.4.1 met JDK 21, SDK 36.1 en Build Tools 36.1.0 gebruikt. De fysieke Galaxy Z Fold7- en A51-tests, Android-instrumentatie, multi-SIM en protocolmigratie staan open. [Integratietests](INTEGRATION_TESTS.md)

## Gekoppelde ontwikkelbuild

Op `1166d3a` slaagden `:app:assembleDebug` en vier JVM-tests, inclusief de testsuite met alle zes canonieke Launcher-antwoordfixtures. Het debugpakket is `com.example.seniorenbeheerder.debug`, versie `1.0-dev`, met label Senioren Beheerder (test). De SHA-256 van het lokale pakket is `e7b0704ca14e678590144079b2ae14b3dc04120aa1bb49244646521e56cc7fa1`. Ondertekening en gemergede manifest zijn gecontroleerd. Beheerder heeft een MAIN/LAUNCHER-activiteit en een SMS_RECEIVED-receiver achter BROADCAST_SMS. Er is geen eigen FileProvider.

Een vroege lokale precheck combineerde door gelijktijdige wijzigingen een oude Gradle-configuratie met een nieuw manifest en gaf een ontbrekende placeholder. Die poging geldt niet als herbouw van de historische revisie. De actuele APK en tests zijn vervolgens op de vastgelegde code gebouwd. Deze lint-run vond drie fouten over de ontbrekende declaratie voor optionele telefonie, plus 26 waarschuwingen en vier hints. De featuredeclaratie is toegevoegd op `1672ba7`. De definitieve resultaten staan bij de [concept-PR](https://github.com/cma58/SeniorenBeheerder/pull/1/checks).

## Definitieve lokale hercontrole

Beheerder-code `1672ba795e3323f4b075ba3c635199bad81501ee` bouwde de debug-APK en Android-instrumentatie-APK. Vier JVM-tests met zes gedeelde antwoordvectoren slaagden. Lint is groen met 0 fouten, 26 waarschuwingen en 4 hints. De lokale test-APK is opnieuw geverifieerd met APK Signature Scheme v2. SHA-256 `8d333107e1fdc8e7f9e89d54c60e50555702d1b394e801c99214c4df7fdc7ab7`. De APK voert de testvariant met afzonderlijk pakket-ID. Uitvoering van Android-instrumentatie en sms-aflevering staat open omdat ADB geen aangesloten toestellen zag.
