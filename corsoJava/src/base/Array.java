package base;

import java.util.Scanner;

public class Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] array = new int[5]; 
		System.out.println(array);
		for (int i = 0; i < array.length; i++) {
			System.out.println(array[i]);
		}
//		array[2] = 111; 
		Scanner sc =  new Scanner(System.in); 
		for (int i = 0; i < array.length; i++) {
			System.out.println("Inserisci un numero intero:");
			int numero = sc.nextInt(); 
			array[i] = numero; 
	}
		for (int i = 0; i < array.length; i++) {
			System.out.println(array[i]);
		}
		
		char[] nome = {'a', 'n', 'n', 'a'};
		System.out.println(nome.length);
//		nome.length = 12;  NON COMPILA; READ-ONLY
		
		for (char c : nome) {
			System.out.print(c); //stampa ma non va accapo
			System.out.println(c);
		}

}
}
