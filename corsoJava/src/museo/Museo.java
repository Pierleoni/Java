package museo;

import java.util.ArrayList;

import java.util.List;

public class Museo {

	List<Opera> deposito = new ArrayList<Opera>(); 
	List<Opera> sala = new ArrayList<Opera>(); 
	

	
	
	public void carica (Opera o) {
		if(deposito.contains(o)) {
			deposito.remove(o); 
			sala.add(o); 
			o.setStato("esposta");
		}else {
			 
			o.setStato("non esposta");
		}
	}
	
	public Opera sposta(int codice) {
		for (int i = 0; i < sala.size(); i++) {
			   Opera opera = sala.get(i);
			if(opera.getId()==codice) {
				sala.remove(opera); 
				deposito.add(opera); 
				opera.setStato("non esposta ");
				return opera;
				 
			}
			
		}
		return null;  
	}
	
	public Opera cerca(int codice) {
			for (Opera opera : deposito) {
				if (opera.getId() == codice) {
					return opera; 
				}else {
					throw new ArrayIndexOutOfBoundsException(); 
				}
				
		}
			for (Opera o : sala) {
				if(o.getId() == codice) {
					return o; 
				}else {
					throw new ArrayIndexOutOfBoundsException();
				}
				
			}
			return null; 
			
	}
	

}
