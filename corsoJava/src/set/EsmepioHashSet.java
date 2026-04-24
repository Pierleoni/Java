package set;

import java.util.Date;
import java.util.HashSet;
import java.util.TreeSet;

import azienda.ComparatorImpSalario;
import azienda.Impiegato;

public class EsmepioHashSet {

	public static void main(String[] args) {
		
		HashSet<Impiegato> hs = new HashSet<Impiegato>();
		System.out.println(hs.size());
		hs.add(new Impiegato("Mario", 1200, new Date()));
		hs.add(new Impiegato("Marisa", 1300, new Date()));
		hs.add(new Impiegato("Carlo", 1700, new Date()));
		hs.add(new Impiegato("Miriamo", 1100, new Date()));
		hs.add(new Impiegato("Miriamo", 1100, new Date()));
//		System.out.println(hs);
		for (Impiegato impiegato : hs) {
			System.out.println(impiegato);
		}

		System.out.println();
		TreeSet<Impiegato> tSet = new TreeSet<Impiegato>(new ComparatorImpSalario());
		tSet.add(new Impiegato("Mario", 1200, new Date()));
		tSet.add(new Impiegato("Marisa", 1300, new Date()));
		tSet.add(new Impiegato("Carlo", 1700, new Date()));
		tSet.add(new Impiegato("Carla", 1700, new Date()));
		tSet.add(new Impiegato("Miriamo", 1100, new Date()));
		tSet.add(new Impiegato("Miriamo", 1100, new Date()));
		
		for (Impiegato impiegato : tSet) {
			System.out.println(impiegato);
		}
		
		
		
	}
	
	
	
}
