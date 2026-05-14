
public class Estrutura_Repeticao_Continue {

	public static void main(String[] args) {
		
		
		
		/// faz a varredura da idade ate 50
		for(int idade = 0 ; idade <= 50;  idade++) {
			
			if (idade== 18 ) { // verifica se a idade é igual a 18 anos
				
				// encontrou a idade de 18 e sai no console
				System.out.println("Encontramos a idade = " + idade);
				continue; // continua a fluxo
				
			}
			
			System.out.println("idade = " + idade);
		}
	}
}
