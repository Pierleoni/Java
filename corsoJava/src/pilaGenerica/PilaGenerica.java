package pilaGenerica;

import java.util.LinkedList;

public class PilaGenerica {
	private LinkedList<Object> List;

	public PilaGenerica() {
		 this.List = new LinkedList<Object>();
		
	}

	public LinkedList<Object> getList() {
		return List;
	}
	
	public void add(Object element) {
		
			List.addLast(element);
			
		
	}
	
	public Object remove() {
		return List.removeLast();
	}
		

	@Override
	public String toString() {
		return "PilaGenerica :{ List : " + getList() + "}";
	}
	
	
	
	
	
	

}
