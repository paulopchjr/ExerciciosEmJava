
public class While_Do_While {

	
	public static void main(String[] args) {
		
		
		int numero = 0; // primeiro verifica a condição depois executa
		
		while (numero < 10) {
			
			numero++;
			
			System.out.println("O número é : " + numero);
			
		}
		
		
		
		
		System.out.println("-----------------------------------------------");
		
		do { // primeiro executa e depois verfica
			
			numero++;
			
			System.out.println("\n O número é : " + numero);
			
		} while (numero < 20);
		
	}
}
