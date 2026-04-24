package oggetti;

import java.util.Scanner;

public class EsArrayn4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int somma = 0;
		int EvenSomma = 0;
		int SommaDispari = 0;
		int media = 0; 
//		Definisco l'input
		Scanner sc = new Scanner(System.in);
//		Dichiaro array di tipo int con 10 elementi
		int[] array = new int[5]; 
//		Itero sull array: 
		
		for (int i = 0; i < array.length; i++) {
			System.out.println("Inserire un numero:");
//			assegno i come indice dell'array e lo salvo come parametro da mettere in input per popolarlo dinamicamente
			array[i] = sc.nextInt(); 
		}
		
		System.out.println("Somma di tutti gli elementi");
//		Per ciascun elemento nella lista array
		for (int elem : array) {
//			sommo gli elementi
			somma = somma + elem;
			System.out.println(somma);
		}
//		System.out.println("Somma degli elementi pari e dispari:");
		for (int i = 0; i < array.length; i++) {
			if (array[i]%2 == 0) {
				EvenSomma = EvenSomma + array[i];
				System.out.println(EvenSomma);
			}else if(array[i]%2!=0) {
//				System.out.println("Somma degli elementi dispari:");
				SommaDispari = SommaDispari + array[i]; 
			}
		}
		media = somma /array.length;
		System.out.println("\nLa somma degli elementi pari:" +EvenSomma);
		System.out.println("\nLa somma delgi elementi dispari:"+SommaDispari);
		System.out.println("\nLa media degli elementi dispari:"+media);
	}

}
