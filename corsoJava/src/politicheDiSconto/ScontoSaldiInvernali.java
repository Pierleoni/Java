package politicheDiSconto;



public class ScontoSaldiInvernali implements Sconto {
	
//	private Carello carello; 
	

//	public ScontoSaldiInvernali(Carello carello) {
//		super();
//		this.carello = carello;
//	}


	@Override
	public double calcolaSconto() {
		// TODO Auto-generated method stub
//		double tot = carello.calcolaTotale(); 
//		double sconto = 0.15; 
//		return tot - (tot*sconto);
		double sconto = 0.15;
		return sconto; 
		

	}


//	@Override
//	public String toString() {
//		return "ScontoSaldiInvernali :{ carello : " + carello + "}";
//	}
	
	

}
