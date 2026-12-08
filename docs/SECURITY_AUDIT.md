# Beveiligingsaudit Beheerder

## Android-grenzen en opslag

De openbare MainActivity heeft een MAIN/LAUNCHER-filter. SmsReceiver blijft geëxporteerd voor Android SMS_RECEIVED en vraagt nu `BROADCAST_SMS` van de zender. Het afschrift naar de UI is package-scoped, gebruikt een actie afgeleid van de applicationId en wordt geregistreerd met `RECEIVER_NOT_EXPORTED`. Launcher houdt voor afstandscommando's zijn afzonderlijke SMS_DELIVER-ingang achter de Android-SMS-rol. De Beheerder hoeft geen standaard sms-app te zijn.

De oorspronkelijke directe sms-paden actualiseerden de UI op binnenkomende tekst en schreven berichten en privégegevens naar Logcat. De nieuwe Beheerder filtert op het volledige ingestelde nummer, voegt delen binnen één broadcast samen en vermijdt inhoudslogs. De locatieparser beperkt de URL tot herkenbare Maps-antwoorden met geldige coördinaten. Beheerdergegevens in SharedPreferences zijn lokaal en de specifieke voorkeuren zijn uitgesloten van back-up en overdracht. Gekoppelde nummers, simgedrag en provideridentiteit zijn geen cryptografische autorisatie.

UI vraagt SEND_SMS en RECEIVE_SMS. Manifest bevat daarnaast historische rechten voor sms lezen, telefoonstatus, oude externe opslag, locatie, internet en netwerkstatus. Internet dient de kaart. Beperk overige rechten zodra oudere toestellen en kaartgedrag zijn geverifieerd. De kaartprovider ontvangt tegelverzoeken. Behandel locatie, medicatie, oproepdetails, agenda en PIN als gevoelige gegevens. Controleer ook launcher-inbox en lockscreenmeldingen.

## CI, distributie en geheimen

Historische workflow publiceert met schrijfrechten en kan bij een ontbrekend signing-secret een debug-APK publiceren als normale release. Historische signing-instellingen hadden terugvalwaarden voor sleutelparameters. De ontwikkelworkflow gebruikt leesrechten, geen signing-geheimen en uitsluitend tijdelijk testartifact. Debug gebruikt een eigen package-id en eigen debugcertificaat. Controleer productiecertificaat, sleutelrotatie en historisch releasebestand vóór een release. [Historisch CI-resultaat](https://github.com/cma58/SeniorenBeheerder/actions/runs/26190318003)

## Gezamenlijk beveiligingsontwerp

Gebruik pairing met expliciete bevestiging, geverifieerde sleutels, afzonderlijke capabilities en een intrekbaar record per mantelzorger. Onderzoek een gevestigde implementatie van TLS voor een optioneel online kanaal en gecontroleerde cryptografische libraries voor lokaal sleutelbeheer. Vereis replaycontrole, expiry, aanvraagcorrelatie en geauthenticeerd versiebeheer. Bescherm de lokale PIN en beheer herstel afzonderlijk van transportauthenticatie. V0 heeft een gecontroleerd uitfaseerpad nodig. Zie het [canonieke contract](PROTOCOL_SPECIFICATION.md) en het [bugregister](BUG_REGISTER.md).
