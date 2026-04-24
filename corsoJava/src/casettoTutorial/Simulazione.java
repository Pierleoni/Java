package casettoTutorial;

public class Simulazione {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Cassetto box = new Cassetto();

		Figlio f1 = new Figlio(box,12,"Guido");
		Figlio f2 = new Figlio(box,12,"Grazia");
		Genitore mum = new Genitore(box,12,1,"madre");
		Genitore dad = new Genitore(box,12,1,"padre");
	
		mum.start();
		dad.start();
		f1.start();
		f2.start();
	}

}
