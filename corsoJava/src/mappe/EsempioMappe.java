package mappe;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

public class EsempioMappe {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		HashMap<Integer, Studente> mappa = new HashMap<Integer, Studente>();
		TreeMap<Integer, Studente> mappa = new TreeMap<Integer, Studente>(new IntegerComparator());
		System.out.println(mappa);
		
		Studente s1 = new Studente("Mario", 123, 2020);
		
		mappa.put(s1.getMatricola(), s1 );
		
//		Metodo alternativo: 
		Studente s = new Studente("Marco", 122, 2021);
		mappa.put(s.getMatricola(), s); 
		
		
		System.out.println(mappa);
		
		Set<Entry<Integer, Studente>> set = mappa.entrySet();
		for (Entry<Integer, Studente> entry : set) {
			System.out.println(entry.getKey() + ": " + entry.getValue());
			
			
		}
		System.out.println();
		
		// inserisco una chiave doppia 
		Studente s3 = new Studente ("Giulia", 123, 2022);
		
		// facciamo in modo che giulia non vengai inserita poiché ha la chiave duplicata
		if(!mappa.containsKey(s3.getMatricola())) {
			mappa.put(s3.getMatricola(), s3); 
		}; 
		mappa.putIfAbsent(s3.getMatricola(), s3); 
		
		
		
		
		Set<Entry<Integer, Studente>> set1 = mappa.entrySet(); 
		for (Entry<Integer, Studente> entry : set1) {
			System.out.println(entry.getKey() + ": " + entry.getValue());
		}

	}
	
//	TreeMap<Integer, Studente> mappa2 = new TreeMap<Integer, Studente>();
	


}
