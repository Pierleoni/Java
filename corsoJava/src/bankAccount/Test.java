package bankAccount;

import java.time.Instant;
import java.util.Date;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Date d1 = new Date();
		Operazione prelievo = Operazione.Prelievo;
		Operazione vers = Operazione.Versamento; 
		
		Instant i = Instant.now(); 
		System.out.println(i);
		
		Movimento mov = new Movimento(i, prelievo, 220); 
		Movimento mov2 = new Movimento(i, prelievo, 300);
		Movimento mov3 = new Movimento(i, prelievo, 190);
		Movimento mov4 = new Movimento(i, prelievo, 200);
		Movimento mov5 = new Movimento(i, vers, 100);
		
		
		BankAccount bka = new BankAccount("Mario", 2345, 500.00 );
		bka.gestioneMovimento(mov);
		System.out.println(bka);
		 
		System.out.println(bka.checkBalance());
		
		bka.gestioneMovimento(mov3);
		System.out.println(bka);
		System.out.println(bka.checkBalance());
		bka.gestioneMovimento(mov5);
		System.out.println(bka);
		System.out.println(bka.checkBalance());
		
		
		SavingAccount sa = new SavingAccount("Piero", 3456, 400.00, 0.3, 4);
		System.out.println(sa);
		sa.gestioneMovimento(mov4);
		System.out.println(sa);
		System.out.println(sa.calcolaInteresse());
		
		Banca b = new Banca("Infamia SPA", 400.00000);
	
		b.open(bka);
		b.open(sa);
		//b.close(bka);
		b.trasferimento(bka, sa, 200, i);
		System.out.println(b.patrimonio());
		
		
		
		
		
	}
	
}
