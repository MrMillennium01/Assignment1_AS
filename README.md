# Textanalyse - Dokumentation (UE1)

Dieses Dokument dient als Abgabe-Dokumentation und deckt alle bewertungsrelevanten Anforderungen ab.

## Projektueberblick
Die Anwendung liest eine Textdatei ein und ermöglicht eine interaktive Analyse ausgewaehlter Textzeilen.
Es können Zeilenbereiche oder Zeilen mit bestimmten Wörtern ausgewählt, der Text normalisiert und
verschiedene Statistiken ausgegeben werden.

Zentrale Klassen:
- [src/main/java/Analysis.java](src/main/java/Analysis.java) (Konsolen-UI, Programmfluss, User-Eingaben)
- [src/main/java/TextRange.java](src/main/java/TextRange.java) (Textspeicher, Filter, Statistikfunktionen)

## Programmablauf und Benutzerführung
Die Anwendung bietet ein Konsolenmenue mit mehreren Pfaden und wiederkehrendem Hauptmenü.
Nach jeder Operation kehrt das Programm zum Menü zurück und es können weitere Schritte durchgeführt werden.

Nachweis im Code:
- Start und Einlesen der Datei: [src/main/java/Analysis.java](src/main/java/Analysis.java#L38-L46)
- Interaktive Filterauswahl und erneute Schleife: [src/main/java/Analysis.java](src/main/java/Analysis.java#L13-L34)
- Ergebnisanzeige und weitere Auswahlpfade: [src/main/java/Analysis.java](src/main/java/Analysis.java#L84-L114)

**Screenshot-Platzhalter 1:** Konsolen-Screenshot vom Start (Dateiname wird abgefragt) und mindestens ein Menü-Durchlauf.

## Eingaben mit Auswirkungen auf späteren Verlauf
Mehrere User-Inputs werden gespeichert und beeinflussen den weiteren Verlauf:
- Gewählter Dateiname bestimmt den geladenen Text. Es kann gerne eine zusätzliche txt-Datei zum ordner Books hinzugefügt werden, damit auch ein anderer Text analysiert wird
- Filterparameter (Zeilenbereich oder Wort) ändern den aktuell ausgewählten Text.
- Entscheidungen im Menü bestimmen, ob Ergebnisanzeige erfolgt, ob weiter analysiert wird oder ob Filter zurückgesetzt werden.

Nachweis im Code:
- Dateiname wirkt auf das geladene Buch: [src/main/java/Analysis.java](src/main/java/Analysis.java#L38-L46)
- Zeilenbereich und Wortfilter beeinflussen die Auswahl: [src/main/java/Analysis.java](src/main/java/Analysis.java#L49-L82)

**Screenshot-Platzhalter 2:** Konsolen-Screenshot, in dem ein Filter eingegeben wird (z. B. Zeilenbereich).

**Screenshot-Platzhalter 3:** Code-Screenshot, der zeigt, wie die Eingabe den späteren Ablauf beeinflusst
(z. B. Rückgabe von `getPart(...)` oder `findLinesWithWord(...)`).

## Fachliche Anforderungen (Textanalyse)

### Ausgewaehlte Textzeilen
Der analysierte Text ist ein gewählter Teilbereich. Die Auswahl kann über Zeilenbereiche oder Wortfilter erfolgen.

Nachweis im Code:
- Zeilenbereich: [src/main/java/TextRange.java](src/main/java/TextRange.java#L68-L72)
- Wortfilter: [src/main/java/TextRange.java](src/main/java/TextRange.java#L163-L170)
- Menüauswahl der Filter: [src/main/java/Analysis.java](src/main/java/Analysis.java#L49-L82)

**Screenshot-Platzhalter 4:** Konsolen-Screenshot einer Filterauswahl und des Rücksprungs ins Menü.

### Normalisierung
Alle Wörter werden kleingeschrieben und Sonderzeichen entfernt.

Nachweis im Code:
- Normalisierung: [src/main/java/TextRange.java](src/main/java/TextRange.java#L74-L84)

### Häufigkeit eines Begriffs
Es kann gezählt werden, wie oft ein bestimmtes Wort im aktuellen Text vorkommt.

Nachweis im Code:
- Zähler: [src/main/java/TextRange.java](src/main/java/TextRange.java#L108-L118)
- UI-Option: [src/main/java/Analysis.java](src/main/java/Analysis.java#L84-L114)

### Häufigste Woerter
Die häufigsten Wörter werden aus dem aktuellen Text ermittelt und sortiert.

Nachweis im Code:
- Wortzaehler: [src/main/java/TextRange.java](src/main/java/TextRange.java#L120-L145)
- Sortierung: [src/main/java/TextRange.java](src/main/java/TextRange.java#L147-L153)
- UI-Option (Top-1 Ausgabe): [src/main/java/Analysis.java](src/main/java/Analysis.java#L84-L114)

### Häufigstes Folgewort
Es wird ermittelt, welches Wort am häufigsten auf ein anderes folgt.

Nachweis im Code:
- Bigram-Analyse: [src/main/java/TextRange.java](src/main/java/TextRange.java#L155-L188)
- UI-Option: [src/main/java/Analysis.java](src/main/java/Analysis.java#L84-L114)

## Technische Anforderungen

### Maven und externe Bibliothek
Maven wird verwendet und es ist mindestens eine externe Bibliothek eingebunden.

Nachweis in der Abhaengigkeit:
- Lombok und JUnit: [pom.xml](pom.xml#L17-L29)

**Screenshot-Platzhalter 5:** Ausschnitt aus der POM-Datei mit den Dependencies.

### Lombok zur Codegenerierung
Lombok wird für Logger und Getter verwendet.

Nachweis im Code:
- Logger: [src/main/java/Analysis.java](src/main/java/Analysis.java#L1-L6), [src/main/java/TextRange.java](src/main/java/TextRange.java#L1-L15)
- Getter: [src/main/java/TextRange.java](src/main/java/TextRange.java#L12-L21)

### Logging vs. User-Output
Direkte User-Ausgaben erfolgen über `System.out.println`, Logging über Lombok-Logger.

Nachweis im Code:
- User-Output: [src/main/java/Analysis.java](src/main/java/Analysis.java#L38-L114)
- Logging: [src/main/java/Analysis.java](src/main/java/Analysis.java#L24-L33), [src/main/java/Analysis.java](src/main/java/Analysis.java#L44-L46)

**Screenshot-Platzhalter 6:** Konsolen-Screenshot, der User-Output zeigt.

**Screenshot-Platzhalter 7:** Konsolen-Screenshot mit Logging-Ausgaben (z. B. `INFO`).

## Tests und Testabdeckung
JUnit wird für Unit-Tests verwendet. Es gibt Standard- und Grenzfälle (z. B. gültige/ungültige Zeilenabfrage,
Normalisierung, Wortzählung).

Nachweis im Code:
- Tests: [src/test/java/TestTextRange.java](src/test/java/TestTextRange.java)
- Standardfall: [src/test/java/TestTextRange.java](src/test/java/TestTextRange.java#L21-L25)
- Grenzfall: [src/test/java/TestTextRange.java](src/test/java/TestTextRange.java#L27-L31)

**Screenshot-Platzhalter 8:** IntelliJ Test Coverage Screenshot (Prozentangabe im IDE-Panel).

## Ausführung
Das Projekt ist ein Maven-Projekt. Start über die Main-Klasse:
- [src/main/java/Analysis.java](src/main/java/Analysis.java)

Optionaler Start in der IDE:
- Run-Konfiguration auf die `Analysis`-Klasse setzen.

**Screenshot-Platzhalter 9:** Konsolen-Screenshot einer Beispiel-Session mit Ergebnisanzeige.

