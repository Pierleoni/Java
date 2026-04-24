package lambda;

import java.util.ArrayList;
import java.util.List;

public class GestoreMele {

	public static void main(String[] args) {
		// creo una lista di mele
		ArrayList<Mela> cassetta = new ArrayList<Mela>();
		cassetta.add(new Mela("Verde", 100));
		cassetta.add(new Mela("Rossa", 150)); 
		cassetta.add(new Mela("Verde", 200));
		cassetta.add(new Mela("Gialla", 120)); 
		cassetta.add(new Mela("Rossa", 250));
		cassetta.add(new Mela("Gialla", 100)); 
		
		// filtro per colore verde
		
		 List<Mela> res = filtraPerColore(cassetta); 
		 System.out.println("Solo mele verdi");
		 for (Mela mela : res) {
			System.out.println(mela);
		}
		
	  
	 res = filtraPerPeso(cassetta); 
	 System.out.println("Solo mele con peso >150");
	 for (Mela mela : res) {
		System.out.println(mela);
	}
	 res = filtraMele(cassetta, mela -> mela.getPeso()==100 && mela.getColore().equals("Giallo"));
	 //res = filtraMele(cassetta, new CriterioColoreVerde()); 
	 for (Mela mela : res) {
		System.out.println(mela);
	}
	 
	}
	
	
	
	public static List<Mela> filtraPerColore(List<Mela> cassetta){
	ArrayList<Mela> listaFiltrata = new ArrayList<Mela>();
	for (Mela mela : cassetta) {
		if(mela.getColore().equals("Verde")) {
			listaFiltrata.add(mela);
		}
		}
	return listaFiltrata; 
	}



public static List<Mela> filtraPerPeso(List<Mela> cassetta){
	ArrayList<Mela> listaFiltrata = new ArrayList<Mela>();
	for (Mela mela : cassetta) {
		if(mela.getPeso()>150) {
			listaFiltrata.add(mela);
		}
		}
	return listaFiltrata; 
	}
public static List<Mela> filtraMele(List<Mela> cassetta, Criterio criterio){
	ArrayList<Mela> filtrata = new ArrayList<Mela>();
	for (Mela mela : cassetta) {
		if (criterio.test(mela)) {
			filtrata.add(mela);
		}
	}
	return filtrata; 
} 
}
