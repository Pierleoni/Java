package Liste;

import java.util.LinkedList;

public class EsempioLinkedList {

	public static void main(String[] args) {
		LinkedList<String> myList = new LinkedList<String>();
		System.out.println(myList);
		System.out.println(myList.size());
		myList.add("Rosa");
		myList.add("Margherita");
		myList.add("Orchidea");
		myList.add("Viola");
		
		for (String string : myList) {
			System.out.println(string);
		}
		System.out.println();
		myList.add(1, "Narciso");
		
		for (String string : myList) {
			System.out.println(string);
		}
		
		System.out.println();
		myList.addFirst("Tulipano");
		
		for (String string : myList) {
			System.out.println(string);
		}
		
		
		System.out.println();
		System.out.println(myList.indexOf("Rosa"));
		System.out.println(myList.indexOf("tulipano"));
		
		System.out.println();
		System.out.println("Rimosso l'ultimo elemento: " + myList.removeLast());
		System.out.println("Rimosso il primo elemento: " + myList.removeFirst());
		System.out.println();
		System.out.println("Lista aggiornata:");
		for (String string : myList) {
			System.out.println(string);
		}; 
		
		
		
		
	}

}
