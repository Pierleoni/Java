package oggetti;

//import java.util.Scanner;

public class EsArrayn1 {

	
	public static void main(String[] args) {
//		Dichiaro un array con tipi di dato int lungo 5 elementi 
		int[] a = {2,0,-22,45};
// Dichiaro un altro array inizializzato per la lunghezza del primo array
		int[] b = new int[a.length]; 
//		uso for loop: 
//			inzializzo variabile i = 0
//			se i è minore della lunghezza dell'array a
//			i aumenta di 1
		for (int i = 0; i < a.length; i++) {
//			i è l'indice di b che è anche l'indice di a
			b[i]= a[i];
//			stampo l'indici dell'array b
			System.out.println(b[i]);
			
		}
	}
	
}
