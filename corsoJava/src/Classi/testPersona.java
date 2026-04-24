package Classi;

public class testPersona {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Persona p1 = new Persona("Popa", 23, 80.40); 
//		String nomePersona = p1.nome; 
//		int etaPersona = p1.eta; 
//		double pesoPersona = p1.peso; 
//		System.out.println(nomePersona);
//		System.out.println(p1.eta);
//		System.out.println(p1.peso);
		p1.setEta(-35);
		System.out.println(p1.getEta());
//		System.out.println("{\nnome: " + nomePersona + "," + "\neta: " + etaPersona + "," + "\nPeso: " + pesoPersona + "\n}");
		p1.setEta(35); 
		System.out.println(p1.getEta());
		// richiamo il metodo setEta e gli passo come argomento 40 
		p1.setEta(40);
		// stampo in output l'eta aggiornata 
		System.out.println(p1.getEta());
		// difatti stampa i valori degli atributi anche se privati
		// e li stampa secondo la formattazione di default 
		System.out.println(p1.toString());
		p1.cresce(); 
		System.out.println(p1);
		p1.cresce(5);
		System.out.println(p1);
		p1.cresce(-5);
		System.out.println(p1);
	}; 
	

}
