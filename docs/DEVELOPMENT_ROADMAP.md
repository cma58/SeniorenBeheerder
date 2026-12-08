# Ontwikkelingsroadmap

Fase 0 start vanaf Beheerder-main `9e5411a` en de originele Launcher-ontwikkeltak. Het protocol en de wijzigingen aan één app worden als werk aan het Senioren Ecosysteem behandeld. [Overdracht](HANDOVER.md)

- **P0** — Verifieer aparte test-APK's en compatibiliteit op Fold7 en A51. Sluit uit dat onbevoegde afzenders of externe broadcasts zorggegevens aanpassen. Ontwerp samen pairing, rechten, intrekking, replaybescherming en downgradebeleid. Toets bestaande data en ondertekeningscontinuïteit.
- **P1** — Maak verzend- en afleverstatus betrouwbaar, herstel na processtop, splits losse parserregels op met regressiedekking, en controleer machtigingen en multi-SIM.
- **P2** — Maak toegankelijkheid, kaartfouten, commandogids en versie-interface consistent. Beoordeel een gedeelde Kotlin/JVM-codec voor de opvolger van het legacy-protocol.

Officiële vrijgave vereist beide groene builds, kritieke tests, werkend protocol, geteste datamigraties, afgehandelde releaseblokkerende beveiliging, fysieke toetsen en expliciet akkoord van Amine. Zie [bugregister](BUG_REGISTER.md), [protocolcontract](PROTOCOL_SPECIFICATION.md) en [testmatrix](COMPATIBILITY_MATRIX.md).
