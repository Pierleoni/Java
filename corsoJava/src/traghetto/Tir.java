package traghetto;

public class Tir extends Veicolo {
	private double tonnellate; 
	public Tir(String targa, int numPersone, double tonnellate) {
		super(targa, numPersone);
		this.setTonnellate(tonnellate);
		
	}
	
	

	public double getTonnellate() {
		return tonnellate;
	}



	public void setTonnellate(double tonnellate) {
		if(tonnellate >0) {
			
			this.tonnellate = tonnellate;
		}
	}



	@Override
	public double getTariffaBase() {
		// TODO Auto-generated method stub
		return 12.5;
	}

	@Override
	public int getMaxPersone() {
		// TODO Auto-generated method stub
		return 3;
	}



	@Override
	public double calcolaTariffa() {
		// TODO Auto-generated method stub
		return super.calcolaTariffa() + (tonnellate*0.5);
	}



	@Override
	public String toString() {
		return "Tir :{ tonnellate : " + getTonnellate() + ", tariffaBase : " + getTariffaBase()
				+ ", getMaxPersone() : " + getMaxPersone() + ", calcolaTariffa() : " + calcolaTariffa() + "}";
	}

	
}
