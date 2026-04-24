package oggetti;


import java.util.Scanner;

public class EsArrayn3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// definisco input 
		Scanner sc = new Scanner(System.in);
		
		// definisco array lungo 10
		int[] array1 = new int[10];
		
		// inserisco solo meta numeri
		for (int i = 0; i < array1.length / 2; i++) {
			
			// in input
			System.out.print("Inserire un numero intero: ");
			array1[i] = sc.nextInt();
		}
		
		System.out.println("Array dimezzato");
		for (int elem : array1) {
			System.out.println(elem);
		}
		//System.out.println(array1);
		
		// itero per partendo dalla meta della lista
		for (int i = array1.length / 2; i < array1.length; i++) {
			// elem a index 5 = array1[5 - 5] ricordati che i sale quindi
			// prima iterazione 5 - 5 = 0
			// seconda iterazione 6 - 5 = 0
			// terza iterazione 7 - 5 = 0
			array1[i] = array1[i - array1.length / 2];
		}
		
		
		System.out.println("Array completo");
		for (int i = 0; i < array1.length; i++) {
			
			System.out.println(array1[i]);
		}
		
		
		sc.close();
		
	}

		
		
		
	}


