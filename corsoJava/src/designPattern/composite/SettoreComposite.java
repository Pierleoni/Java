package designPattern.composite;

import java.util.ArrayList;
import java.util.List;

public class SettoreComposite extends SettoreComponent {

	private List<SettoreComponent> contiene = new ArrayList<SettoreComponent>();
	

	public SettoreComposite() {}



	public SettoreComposite(int id,List<SettoreComponent> contiene) {
		super(id);
		this.contiene = contiene; 
		
	}

	public List<SettoreComponent> getContiene() {
		return contiene;
	}

	@Override
	public void add(SettoreComponent sc)throws LeafException {
		this.getContiene().add(sc); 
		System.out.println("Settore aggiunto: " + sc);
		

	}

	@Override
	public boolean removeSettore(SettoreComponent sc)throws LeafException {
		System.out.println("Settore rimosso: " + sc);
		return this.getContiene().remove(sc); 
	}



	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return  super.toString() + " contiene: " + getContiene() + "}";
	}
	
	

}
