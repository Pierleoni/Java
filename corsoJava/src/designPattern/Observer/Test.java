package designPattern.Observer;

public class Test {

	public static void main(String[] args) {
System.out.println("=== INIZIO ESAME ===\n");
        
        // 1. Crea il Timer (Subject) con durata di 10 secondi
        Timer timer = new Timer(10);
        
        // 2. Crea gli studenti (Observer)
        StudenteImpl s1 = new StudenteImpl("Mario", "Rossi", timer);
        StudenteImpl s2 = new StudenteImpl("Laura", "Verdi", timer);
        StudenteImpl s3 = new StudenteImpl("Giulia", "Bianchi", timer);
        
        // 3. Registra gli studenti come osservatori del Timer
        timer.attach(s1);
        timer.attach(s2);
        timer.attach(s3);
        
        System.out.println("\n=== IL TEST HA INIZIO! ===\n");
        
        // 4. Avvia il timer su un thread separato
        timer.start();
        
        // 5. Avvia ogni studente su un thread separato
        s1.start();
        s2.start();
        s3.start();
        
        // 6. Aspetta che tutti i thread terminino
        try {
            timer.join();    // Aspetta che il timer finisca
            s1.join();       // Aspetta che lo studente 1 finisca
            s2.join();       // Aspetta che lo studente 2 finisca
            s3.join();       // Aspetta che lo studente 3 finisca
        } catch (InterruptedException e) {
            System.out.println("Errore nell'attesa dei thread");
        }
        
        System.out.println("\n=== ESAME TERMINATO ===");
    }

	}


