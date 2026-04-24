package bankAccount;

import java.time.Instant;
import java.util.Date;

public class Movimento {
	private Instant data; 
	private Operazione operazione; 
	private double importo;
	
	public Movimento(Instant data, Operazione operazione, double importo) {
		
		this.data = data;
		this.operazione = operazione;
		this.importo = importo;
	}
	
	
	
	public Instant getData() {
		return data;
	}



	public Operazione getOperazione() {
		return operazione;
	}



	public double getImporto() {
		return importo;
	}


	
	public void setImporto(double importo) {
		if(importo>0) {
			
			this.importo = importo;
		}
		else {
			this.importo = 0; 
		}
	}



	@Override
	public String toString() {
		return "Movimento :{ data : " + data + ", operazione : " + operazione + ", importo : " + importo + "}";
	} 
	
	
	
	
	
}
