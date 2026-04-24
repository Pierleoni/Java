package prenotazioneVoli;

public class PostiNonDispException extends RuntimeException {

	@Override
	public String getMessage() {
		// TODO Auto-generated method stub
		return "Errore! Posti non disponibili";
	}

	
}
