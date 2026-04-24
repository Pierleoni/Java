package oggetti;

import java.util.Date;
import java.util.Scanner;

public class EsercizioDate2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in); 
		Date d = new Date(); 
		
		System.out.println("Inserisci l'ora di fine: ");
		int oraFine = sc.nextInt(); 
		System.out.println("Inserisci i minuti di fine: ");
		int minFine = sc.nextInt(); 
		int ora = oraFine - d.getHours();
		int min = minFine - d.getMinutes(); 
		if (min<0) {
	    	ora -=1; 
	    	min+=60;
//	    	min = min + min;
	    };
	    System.out.println("Alla fine della lezione mancano " + ora + " ore e " + min + " minuti");
		
		
	}

}
