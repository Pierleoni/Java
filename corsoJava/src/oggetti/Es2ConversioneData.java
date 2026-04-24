package oggetti;

//import java.time.LocalDate;
import java.util.Scanner;

public class Es2ConversioneData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in); 
		System.out.println("Digita una data nel formato GG/MM/AAAA: ");
		String dateString = sc.nextLine(); 
		
		int intDay = Integer.parseInt(dateString.substring(0, 2)); 
        int intMonth = Integer.parseInt(dateString.substring(3, 5)); 
        int intYear = Integer.parseInt(dateString.substring(6, 10));
		
		System.out.println(intDay + "/" + intMonth + "/" + intYear);
		
		String strMonth = Integer.toString(intMonth); 
		
		switch (strMonth) {
	    case "1":
	        strMonth = "Gennaio"; 
	        break; 
	    case "2": 
	        strMonth = "Febbraio"; 
	        break; 
	    case "3":
	        strMonth = "Marzo"; 
	        break; 
	    case "4": 
	        strMonth = "Aprile";
	        break; 
	    case "5": 
	        strMonth = "Maggio"; 
	        break; 
	    case "6": 
	        strMonth = "Giugno"; 
	        break; 
	    case "7": 
	        strMonth = "Luglio"; 
	        break; 
	    case "8": 
	        strMonth = "Agosto"; 
	        break; 
	    case "9": 
	        strMonth = "Settembre"; 
	        break; 
	    case "10": 
	        strMonth = "Ottobre"; 
	        break; 
	    case "11": 
	        strMonth = "Novembre"; 
	        break; 
	    case "12": 
	        strMonth = "Dicembre"; 
	        break; 
	    default:
	        strMonth = "Mese non valido";
	        break;
	}
		
		System.out.println(strMonth);
		sc.close(); 
	}
}
