package esempi.java;

public class DuplicateObjectException extends RuntimeException {

    public DuplicateObjectException() {
        super("Errore! L'oggetto è già presente");
    }

    public DuplicateObjectException(String messaggio) {
        super(messaggio);
    }
}
