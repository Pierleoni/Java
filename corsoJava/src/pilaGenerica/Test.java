package pilaGenerica;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PilaGenerica plg = new PilaGenerica();
		
		plg.add(1);
		plg.add("Ciao");
		plg.add(4.30);
		System.out.println(plg);
		
		plg.remove();
		System.out.println(plg);
		
		System.out.println();
		PilaGenerica2<String> plg2 = new PilaGenerica2<String>();
		
		plg2.add("Ciao");
		plg2.add("Ao");
		plg2.add("Rossi");
		System.out.println(plg2);
		plg2.remove();
		System.out.println(plg2);
		
		
	}

}
