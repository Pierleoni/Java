package esercizioFiltroAutomobili;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Main {
	public static List<Automobile> filtroAutomobile(List<Automobile> automobili, Predicate<Automobile> p){
		ArrayList<Automobile> autoCircolare = new ArrayList<Automobile>() ;
		for (Automobile automobile : automobili) {
			if(p.test(automobile)) {
				autoCircolare.add(automobile); 
			}
		}
		return autoCircolare; 
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Automobile a1 = new Automobile("Fiat", "Panda", "AB123CD");
		Automobile a2 = new Automobile("Volkswagen", "Golf", "EF456GH");
		Automobile a3 = new Automobile("Toyota", "Yaris", "IJ789KL");
		Automobile a4 = new Automobile("Ford", "Focus", "MN012OP");
		Automobile a5 = new Automobile("BMW", "Serie 1", "QR345ST");
		Automobile a6  = new Automobile("Fiat", "500", "UV678WX");
		Automobile a7  = new Automobile("Fiat", "Punto", "YZ901AB");
		Automobile a8  = new Automobile("Fiat", "Tipo", "CD234EF");
		Automobile a9  = new Automobile("Fiat", "500X", "GH567IJ");
		
		ArrayList<Automobile> listaAutomobili = new ArrayList<Automobile>();
		listaAutomobili.add(a1); 
		listaAutomobili.add(a2);
		listaAutomobili.add(a3);
		listaAutomobili.add(a4);
		listaAutomobili.add(a5);
		listaAutomobili.add(a6);
		listaAutomobili.add(a7);
		listaAutomobili.add(a8); 
		listaAutomobili.add(a9); 
		
		
		List<Automobile> res = filtroAutomobile(listaAutomobili, t -> t.getMarca().equals("Fiat"));
		System.out.println(res);
		
		res = filtroAutomobile(listaAutomobili, t ->Integer.parseInt(t.getTarga().substring(2, 5))%2==0);
		System.out.println("Macchine con targhe pari"+ res);
		
		res = filtroAutomobile(listaAutomobili, t ->Integer.parseInt(t.getTarga().substring(2,5))%2!=0 );
		System.out.println(res);
		
		
		
		
	}

}
