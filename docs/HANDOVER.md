# Overdracht Senioren Ecosysteem — Beheerder

Werk op `develop/ecosystem-20261208` vanaf de originele Beheerder-upstream. Launcher werkt op `develop/restart-20261208` ([PR #4](https://github.com/cma58/senioren-launcher/pull/4)). Lees [AGENTS.md](../AGENTS.md), de [projectstatus](PROJECT_STATUS.md) en de [exact geteste revisies](CROSS_REPOSITORY_STATUS.md).

De canonieke v0-commandolijst, fixtures en gezamenlijke tests leven in Launcher. Beheerder bevat de productie-antwoordparser en zijn JVM-tests. Gebruik voor lokale productie-APK-correlatie uitsluitend historische bestanden en bekende publieke certificaatvingerafdrukken. Beheerder-debug gebruikt `com.example.seniorenbeheerder.debug`; Launcher-debug `com.seniorenlauncher.debug`.

Volg de [integratieprocedure](INTEGRATION_TESTS.md). Test alle vier generatieparen op A51 en Fold7. Schakel op het seniortoestel de SMS-rol bewust om naar de Launcher die het scenario gebruikt. Gebruik een gecontroleerde test-sim en fictieve gegevens. Houd fysieke tests open tot ze echt zijn uitgevoerd. Registreer compatibiliteitsbevindingen ook in de andere repo.

Kritieke vervolgstappen zijn v1-pairing/authenticatie, migratie van gevoelige v0-opdrachten, Launcher Room-databehoud, veilige APK-updates en officiële signing. Houd beide mains en de publieke releases achter de vrijgavevoorwaarden en besluitvorming van Amine.
