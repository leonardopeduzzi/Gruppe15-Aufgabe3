
import java.util.LinkedList;

/**
 * Thread-basierte Steuerungseinheit, die die Produktionsabläufe der Fabrik orchestriert.
 * Sie bündelt die Bestellverwaltung und die Zuordnung der Roboter.
 *
 * Funktionen der Klasse:
 * - Hält Bestellungen bereit, die noch eingeplant werden müssen.
 * - Übergibt Produkte an die Roboter für die Bearbeitung.
 * - Beobachtet den Fortschritt der laufenden Aufträge.
 *
 * Die Endlosschleife stellt sicher, dass kontinuierlich neue Bestellungen abgearbeitet werden.
 *
 * @author Gruppe 15
 * @version 17.12.2025
 */

public class Produktions_Manager extends Thread {
    
    // Warteschlangen für Bestellungen
    private final LinkedList<Bestellung> zuVerarbeitendeBestellungen = new LinkedList<>();
    private final LinkedList<Bestellung> inProduktion = new LinkedList<>();

    // Instanz des Holzbearbeitungs_Roboters
    private final Holzbearbeitungs_Roboter holzbearbeitungsRoboter;
    private volatile boolean running = true; // Flag für sauberen Abbruch
    
    // Lager und Fabrik
    Lager meinLager;
    Fabrik meineFabrik;

    /**
     * Konstruktor der Klasse Produktions_Manager.
     */
    
    public Produktions_Manager() {
        // Initialisiere und starte den Roboter
        holzbearbeitungsRoboter = new Holzbearbeitungs_Roboter();
        holzbearbeitungsRoboter.start();
    }

    /**
     * Sobald neue Bestellungen eintreffen, sollen diese zur LinkedList zuVerarbeitendeBestellungen hinzugefügt werden.
     * 
     * @param bestellung Die Bestellung, die verarbeitet werden soll
     */
    public synchronized void fuegeZuVerarbeitendeBestellungenHinzu(Bestellung bestellung) {
        if (bestellung == null || bestellung.liefereBestellteProdukte().isEmpty()) {
            System.err.println("Produktions_Manager: Ungültige Bestellung wurde ignoriert.");
            return;
        }
        System.out.println("Produktions_Manager: Neue Bestellung hinzugefügt: Bestellnummer " + bestellung.gibBestellungsNr());
        zuVerarbeitendeBestellungen.add(bestellung);
        notify(); // Benachrichtige den Thread, dass eine neue Bestellung eingetroffen ist
    }
    
    /**
     * Sobald Produkte als "zu verarbeiten" gelabelt sind, soll die Produtkion für diese gestartet werden können.
     * Das macht diese Methode, in diesem Fall wird die Bestellung dem Holzbearbeitungs-Roboter zugeordnet.
     * 
     * @param bestellung Die Bestellung, für die produziert werden soll
     */
    private void starteProduktion(Bestellung bestellung) {
        System.out.println("Produktions_Manager: Produktion gestartet für Bestellung Nr. " + bestellung.gibBestellungsNr());
        for (Produkt produkt : bestellung.liefereBestellteProdukte()) {
            // Produktionsablauf nur mit Holzbearbeitungs_Roboter für diese Übung
            LinkedList<Roboter> ablauf = new LinkedList<>();
            ablauf.add(holzbearbeitungsRoboter);
            produkt.setzeProduktionsAblauf(ablauf);

            // Übergibt das Produkt an den Holzbearbeitungs_Roboter
            holzbearbeitungsRoboter.fuegeProduktHinzu(produkt);
        }
        inProduktion.add(bestellung);
    }
    
    /**
     * Die run-Methode wird ausgeführt, sobald der thread gestartet wird.
     * Diese prüft konstant ob neue Bestellungen hinzukommen und startet deren Produktion.
     */
    
    @Override
    public void run() {
        while (running) {
            try {
                Bestellung bestellung = null;

                synchronized (this) {
                    // Warten, falls keine neuen Bestellungen vorhanden sind
                    while (zuVerarbeitendeBestellungen.isEmpty() && running) {
                        System.out.println("Produktions_Manager: Keine neuen Bestellungen. Warte...");
                        wait();
                    }
                    if (!running) 
                        break; // Abbruchbedingung überprüfen

                    // Neue Bestellung aus der Liste holen
                    bestellung = zuVerarbeitendeBestellungen.poll();
                    // Bestellung wird ausserhalb des synchronisierten Blocks gestartet
                }

                if (bestellung != null) {
                    starteProduktion(bestellung);
                }

                // Thread eine kurze Weile schlafen lassen
                Thread.sleep(1000); // Simuliert Produktionsvorbereitung

                // Prüfe, ob Bestellungen abgeschlossen sind
                pruefeAbgeschlosseneBestellungen();

            } catch (InterruptedException ie) {
                ie.printStackTrace(); // Stacktrace für Debugging
                System.err.println("Produktions_Manager: Thread wurde unterbrochen: " + ie.getMessage());
                Thread.currentThread().interrupt(); // Beenden des Threads bei Interrupt
                break;
            }
        }
        System.out.println("Produktions_Manager: Thread wurde beendet.");
    }

    /**
     * Diese Methode prüft, ob Bestellungen im finalen Zustand - also fertiggestellt - sind und falls ja, labelt sie diese als abgeschlossen. 
     */    
    private void pruefeAbgeschlosseneBestellungen() {
        LinkedList<Bestellung> abgeschlosseneBestellungen = new LinkedList<>();
        for (Bestellung bestellung : inProduktion) {
            // Prüfe, ob alle Produkte der Bestellung fertiggestellt sind
            boolean alleProdukteFertig = bestellung.liefereBestellteProdukte().stream()
                .allMatch(produkt -> produkt.aktuelleZustand() == 3); // Zustand 3 = fertiggestellt

            if (alleProdukteFertig) {
                bestellung.setzeAlleProdukteProduziert(); // Vermerkt die Bestellung als abgeschlossen
                System.out.println("Produktions_Manager: Bestellung Nr. " + bestellung.gibBestellungsNr() + " wurde abgeschlossen.");
                abgeschlosseneBestellungen.add(bestellung);
            }
        }

        // Entferne abgeschlossene Bestellungen aus der Produktionsliste
        inProduktion.removeAll(abgeschlosseneBestellungen);
    }

    /**
     * Diese Methode stoppt den Produktions_Manager
     */
    
    public synchronized void stopManager() {
        running = false;
        notify(); // Beende Wartebedingungen
    }
    
    /**
     * Getter-Methode für das Testing
     */
    
    public synchronized int getZuVerarbeitendeBestellungenSize() {
        return zuVerarbeitendeBestellungen.size();
    }
}

