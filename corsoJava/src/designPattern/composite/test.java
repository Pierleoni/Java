package designPattern.composite;

import java.util.ArrayList;
import java.util.List;

public class test {

	public static void main(String[] args) throws LeafException {
		 
		
		Posto p = new Posto(1, 'C');
		Posto p2 = new Posto(2, 'A'); 
		Posto p3 = new Posto(3, 'D'); 
		
		Zona z = new Zona(2, new ArrayList<Posto>()); 
		z.addPosto(p);
		z.addPosto(p2);
		z.addPosto(p3);
		
		
		List<SettoreComponent> listaSC = new ArrayList<SettoreComponent>(); 
		SettoreComponent sc = new SettoreComposite(1, listaSC);
		sc.add(z); 
		
		System.out.println(sc.toString());
		
		
		Posto p4 = new Posto(4, 'F'); 
		Posto p5 = new Posto(6, 'T'); 
		Posto p6 = new Posto(8, 'Z'); 
		
		Zona z2 = new Zona(3, new ArrayList<Posto>()); 
		z.addPosto(p4);
		z.addPosto(p5);
		z.addPosto(p6);
		sc.add(z2);
		System.out.println(sc.toString());
		
	}

}
