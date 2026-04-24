package oggetti;



public class Esercizi1Stringhe {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Scanner sc = new Scanner(System.in); 
//		String s = sc.nextLine(); 
		String s = "AAAAAA9"; 
		char[] charArray = s.toCharArray();
		for (int i = 0; i < s.length();) {
			if (Character.isLetter(charArray[i])) {
				System.out.println("testo non numerico");
				break; 
			}else {
				System.out.println("testo numerico");
				break; 
			}
//			System.out.println(charArray);
		}
//		sc.close();
	}
}
