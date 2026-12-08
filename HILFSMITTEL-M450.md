# Hilfsmittel und Debugging

Diese Ergänzungen wurden am 08.12.2026 durch Codex auf ausdrücklichen Wunsch des Bearbeiters erstellt. Regressionstests und Fehlerkorrekturen sind KI-generiert. Sie dürfen nicht als selbst erstellte Schülerlösung ausgegeben werden; der Projektauftrag untersagt LLM-generierten Code. Die formale Verwendbarkeit ist mit der Lehrperson zu klären.

Ausgangsstand: `bug-hunt`, Commit `14de3afa0af5694481a8bc610e19e2d84d11038d`. Drei Regressionstests prüfen tatsächliches Löschen, Suche unabhängig von Gross-/Kleinschreibung sowie gültiges Release-Datum heute. Der Teststand wird vor den Korrekturen committed. Transaktionen rollen Testdaten zurück.

Ausführen mit JDK 26 im Ordner `backend`: `./mvnw -B test` (Windows: `mvnw.cmd -B test`). Ergebnisse werden unter `nachweise/` dokumentiert. Der Branch `bug-hunt` enthält die Bearbeitung; `main` bleibt der Handout-Ausgangsstand.
