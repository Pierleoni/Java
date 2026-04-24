package eccezioni;

//import java.io.FileNotFoundException;
//import java.io.FileReader;
//import java.io.IOException;

public class EsempioEccezioniJava {

	public static void main(String[] args) {
		try {
			//FileReader reader = new FileReader("file.txt");
			Double divisione = dividi(3,3);
			System.out.println(divisione);
			stampaTesto(null);
		} catch (ArithmeticException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}catch(NullPointerException e) {
			e.printStackTrace();
		}catch(EccezioniCustom e) {
			e.printStackTrace();
		}
		
		
	}
	public static void stampaTesto(String testo) throws EccezioniCustom{
		if (testo == null) {
			throw new EccezioniCustom();
			
		}
		System.out.println(testo);
	}
	public static Double dividi(Integer a, Integer b) throws ArithmeticException, NullPointerException{
		if(a == null) {
			throw new NullPointerException("Il divisore non può essere null");
		}
		if(b==0) {
			throw new ArithmeticException("Divisione per zero non permessa");
		}
		
		Double result = (double) a/b;
		
		return result;
	}

}
