package oggetti;

public class EsArran2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Dichiaro array di interi in forma anonima
		int[] a = {13,-2, 56,7,0};
//		dichiaro nuovo array inzializzandolo per la lunghezza di a 
//		quindi ha la stessa lunghezza di a (5 elementi) 
		int[] b = new int[a.length];
//		uso for loop: 
//		dichiaro i = 0
//		Finché i è minore della lunghezza dell'array a 
//		aggiorno i di una unità
		for (int i = 0;  i < a.length; i++) {
//			dichiaro variabile di tipo int 
//			assegno questa variabile per l'indice della linghezza di a -1; quindi parte dal penultimo elemento della lista
//			e sottraggo per i ogni volta che i si aggiorna 
//			In sintesi: 
//				a.length: vale 5
//				a.length -1: vale 4→parte con l'indicizzazione dall'ultimo elemento
//				il ciclo usando i parte da 0 e va fino a 4

//			Quindi se i = 0, a.length -1-i è l'indice 4 che nell'array a equivlae all'elemtno 0 
//			i = 0; a.length -1-i = 3, elemento di a = 7
			int last_num = a[a.length-1-i];
//			dopodiché i diventa l'indice di b in cui salvo la variabile last_num
//			Qui l'indice i parte da 0 e cresce normalemnte 
//			i = 0; b[i] = 0 
//			i = 1; b[i] = 7
			
			 b[i]= last_num; //quindi b contiene a al contrario
			 
		}
//		Per ogni i = 0 
//		Se i è minore della lunghezza di b 
//		aggiorno i di una unità
		for (int i = 0; i < b.length; i++) {
//			Stampo l'array b con l'indice di i 
//			Quindi stampo ogni elemento prensente in b 
			System.out.println(b[i]);
		}
	}

}
