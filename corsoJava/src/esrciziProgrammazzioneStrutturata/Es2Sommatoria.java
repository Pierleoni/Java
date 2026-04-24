package esrciziProgrammazzioneStrutturata;

import java.util.Scanner;

public class Es2Sommatoria {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in); 
		
		System.out.println("Inserisci un numero:");
		int n = s.nextInt();
		
		System.out.println("Inserisci un numero:");
		int k = s.nextInt();
		
		if (n>0 && k>0) {
		int pow = k; 
		
		int sommatoria = k;
		
		for (int i = 1; i<n; i++) {
			pow *= k; 
			sommatoria += pow;
			
			
			
		}
		System.out.println(sommatoria);
	}else {System.err.println("Errore: i numeri devono essere positivi");}
		
		s.close();
		
	}

}

