package oggetti;

import java.util.Date;

public class EsercizioDate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Date inizio = new Date() ;
		Date fine = new Date(); 
		int oraInizio = inizio.getHours();
		fine.setHours(19);
		
		int minInizio = inizio.getMinutes();
	     fine.setMinutes(30);
	    
	    int ora = fine.getHours() - oraInizio ; 
	    
	    int min = fine.getMinutes()- minInizio; 
	    if (min<0) {
	    	ora -=1; 
	    	min+=60;
//	    	min = min + min;
	    };
	    
	    System.out.println("Alla fine della lezione mancano " + ora + " ore e " + min + " minuti");
	    
	    
		
		
	}

}
