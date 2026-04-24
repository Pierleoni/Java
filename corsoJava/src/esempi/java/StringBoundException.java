package esempi.java;

public class StringBoundException extends Exception {

    public StringBoundException() {
        super("Errore! La lunghezza della stringa non rispetta il pattern");
    }

    public StringBoundException(String messaggio) {
        super(messaggio);
    }
}