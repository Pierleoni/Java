package base;

public class Primitivi {

	public static void main(String[] args) {
		int a= 7; // solo dichiarativa; le variabili locali (dentro i metodi) non ha un default
		// quando si dichiara una variabile posso anche non inzializzarla ma mi devo ricordare di inizializzarla prima di usarla
		System.out.println(a);
		double x = 2.5; 
		//int b = 0.5; // da errore perchè è tipizzato come int ma inzializzato come float/double
		System.out.println(x);
		
		double y = 2; //non è un intero ma viene segnato come 2.0
		System.out.println(y);
		
		
		
		byte numero = 10; 
		System.out.println(numero);
		//byte num2 =  1000; // da errore perché 1000 non sta dentro un byte quindi in console mi chiede se volgio convertire questo bit in un int 
		//System.out.println(num2);
		byte num2 = (byte) 1000; 
		System.out.println(num2); // questo tipo di cast lo si fa quando da double lo si fa in int, ma non lo seghi in memoria 
		
		int n = 1000; 
		byte n3 = (byte) n; 
		System.out.println(n3);
		
//		tipo carattere
		char lettera = 'a'; 
		System.out.println(lettera);
		//char caratteri = 'ab'; // qui da errore perchè ci sono 2 caratteri
		//System.out.println(caratteri);
		//somma: 
		int num4 = 10; 
		//int num5 = 4; 
		double num5 = 4; 
		double div = num4/num5; // esce 2.0 perchè gli operandi sono interi
		System.out.println(div);
		// la soluzione è dichiarare uno dei due come double
//		Bisogna conoscere la scalletta di precisione 
//		se entrmabi sono int ma volgio comunque avere un risultato decimale faccio il typecast
		int num6 = 10; 
		int num7 = 4; 
		double div2 = (double) num6/num7; 
		System.out.println(div2);
		
//		switch (num7) {
//		case 5:
//			
//			break;
//
//		default:
//			break;
		etichetta: 
			for (int i = 0; i<20; i++)
			{
				for (int j = 0;j<10;j++)
				{
					if (i ==12 && j ==5)
						continue etichetta;
					System.out.println(j);
				}
				System.out.println("--"+i);
			}
		}
	} 


