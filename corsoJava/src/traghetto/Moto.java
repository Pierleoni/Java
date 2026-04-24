package traghetto;

public class Moto extends Veicolo {

	public Moto(String targa, int numPersone) {
		super(targa, numPersone);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double getTariffaBase() {
		// TODO Auto-generated method stub
		return 3.5;
	}

	@Override
	public int getMaxPersone() {
		// TODO Auto-generated method stub
		return 2;
	}

	@Override
	public double calcolaTariffa() {
		// TODO Auto-generated method stub
		return super.calcolaTariffa();
	}

	@Override
	public String toString() {
		return "Moto :{ tariffaBase : " + getTariffaBase() + ", getMaxPersone() : " + getMaxPersone()
				+ ", calcolaTariffa() : " + calcolaTariffa() + "}";
	}
	
	

}
