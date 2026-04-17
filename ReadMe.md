PizzaPronto README
Projektübersicht
PizzaPronto ist eine modulare Java‑Anwendung zur Verwaltung einer Pizzeria: Menüverwaltung, Bestellabwicklung, Küchensteuerung, Lieferung sowie eine Swing‑basierte Benutzeroberfläche für Bedienung und Administration. Ziel ist ein klar strukturierter Code mit trennbarer GUI‑ und Geschäftslogik, damit neue Gerichte, Services oder Persistenzschichten leicht ergänzt werden können. Das Projekt ist bewusst leichtgewichtig gehalten und auf Java 11 ausgelegt.

Architektur und Aufbau
Die Anwendung folgt einem Schichtenprinzip: Präsentation → Domäne → Persistenz.
- Präsentation: Swing‑Views und Controller, die Benutzerinteraktionen in Geschäftsaufrufe übersetzen.
- Domäne: Value Objects (VOs) und Service‑Klassen, die Geschäftsregeln und Workflows kapseln.
- Persistenz: Serialisierung/Import/Export von Menüs und Bestellungen (z. B. JSON).
Die Trennung sorgt für einfache Tests der Geschäftslogik und unabhängige Weiterentwicklung der GUI.

Verzeichnisstruktur
Kurzüberblick der wichtigsten Ordner
- src/ – Quellcode (GUI und Domäne).
- gui/ – Swing‑Views und UI‑Controller.
- lib/ – externe Bibliotheken (JARs).
- bin/ – Kompilierte Klassen (Build‑Output).
- data/ oder resources/ – Beispiel‑Daten und Konfigurationen.
- tests/ – Unit‑
Jeder Ordner enthält klar abgegrenzte Verantwortlichkeiten, um Navigation und Wartung zu erleichtern.

Wichtige Komponenten
Zentrale Pakete und Klassen
- GUI Einstieg: GUI_Main – Initialisiert die Oberfläche und verbindet Views mit Services.
- Views: MainView, OrderPanel, MenuView – Hauptkomponenten der Benutzeroberfläche.
- Value Objects: PizzaVO, PastaVO, OrderVO, CustomerVO – repräsentieren Domänendaten.
- Services: OrderingService, KitchenService, DeliveryService – enthalten Geschäftslogik und Validierung.
- Persistenz: OrderSerializer, MenuImporter – lesen und schreiben Datenformate.
- Exceptions: Domänenspezifische Fehler wie NoOrderException oder NoCustomerException.

Datenfluss und typische Use Cases
- Menüverwaltung: GUI → MenuImporter/Service → Persistenz; Änderungen werden als VOs verarbeitet.
- Bestellaufnahme: OrderPanel erstellt OrderVO → OrderingService validiert → KitchenService verarbeitet → DeliveryService plant Auslieferung.
- Speicherung: OrderSerializer serialisiert Bestellungen in JSON oder ein Projektformat; Import/Export über MenuImporter.
Die Services sind zuständig für Validierung, Statuswechsel und Fehlerbehandlung; die GUI bleibt zustandslos gegenüber Geschäftsregeln.

